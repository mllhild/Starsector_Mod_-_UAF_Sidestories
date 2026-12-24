package uafss.inari;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.*;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.campaign.PersonImportance;
import com.fs.starfarer.api.fleet.FleetMemberAPI;
import com.fs.starfarer.api.fleet.FleetMemberType;
import com.fs.starfarer.api.impl.campaign.ids.*;
import com.fs.starfarer.api.impl.campaign.intel.MessageIntel;
import com.fs.starfarer.api.util.Misc;
import com.fs.starfarer.api.util.WeightedRandomPicker;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;
import uafss.people.UAFSS_People;
import uafss.quests.InariQuestIntel;
import uafss.quests.InariQuestIntel.Kind;
import uafss.world.HemFayette;

import java.util.*;

/**
 * Inari's state machine. Rules.csv holds the dialogue; this class holds the mechanics behind it.
 *
 * Global memory (read by rules as $global.[key]):
 *   uafss_inari_state   unmet, bar1, downtrodden, second_chance, second_chance_job, contact, ruined, vanished,
 *                       stockade, stranded, breakdown, governor, prisoner, captive, admin, officer, partner,
 *                       crew, dead, gone
 *   uafss_inari_imp     VERY_LOW, LOW, MEDIUM, HIGH (mirrors her PersonImportance)
 *   uafss_inari_qp      quest points (successful contact jobs since the last chain started)
 *   uafss_inari_conn    Connections, 0 and up (see Connections): job size, job slots, raiders, upgrade chains
 *   uafss_inari_aboard  she travels as a passenger on the player's flagship (escorted negotiations)
 *   uafss_inari_chain   0 none, 1, 2, 3 (active upgrade chain)
 *   uafss_inari_ending  name of the ending reached, if any
 *   uafss_q_[questId]   active, done, complete, failed
 */
public final class InariStory {
    private InariStory() {}

    // ------------------------------------------------------------------ state

    public static String state() {
        return UAFSS_Util.getStr("uafss_inari_state", "unmet");
    }

    public static boolean stateIs(String... states) {
        String s = state();
        for (String x : states) if (x.equals(s)) return true;
        return false;
    }

    public static void setState(String s) {
        String old = state();
        UAFSS_Util.setStr("uafss_inari_state", s);
        UAFSS_Util.log.info("UAFSS: Inari state " + old + " -> " + s);
        updatePortrait();
        InariManager.refreshPlacement();
    }

    public static PersonImportance importance() {
        PersonAPI p = UAFSS_Util.inari();
        return p == null ? PersonImportance.VERY_LOW : p.getImportance();
    }

    public static void setImportance(PersonImportance imp, TextPanelAPI text) {
        PersonAPI p = UAFSS_Util.inari();
        if (p == null) return;
        PersonImportance old = p.getImportance();
        p.setImportance(imp);
        UAFSS_Util.setStr("uafss_inari_imp", imp.name());
        if (old != imp) {
            // Nia notices importance changes (missing quests 1.12)
            UAFSS_Util.setStr("uafss_nia_impChange", imp.ordinal() > old.ordinal() ? "up" : "down");
            if (text != null) {
                text.setFontSmallInsignia();
                text.addPara("Inari LaFayette's importance as a contact is now %s.", Misc.getHighlightColor(), imp.getDisplayName());
                text.setFontInsignia();
            }
        }
    }

    public static int qp() {
        return UAFSS_Util.getInt("uafss_inari_qp");
    }

    // ------------------------------------------------------------------ portrait and placement

    public static void updatePortrait() {
        PersonAPI p = UAFSS_Util.inari();
        if (p == null) return;
        String s = state();
        String key;
        switch (s) {
            case "downtrodden": case "second_chance": case "second_chance_job": key = "inari_sad_drunk"; break;
            case "ruined": case "vanished": case "stockade": case "stranded":
                key = UAFSS_Util.getInt("uafss_inari_glimpse") >= 3 ? "inari_ruined" : "inari_sad_drunk"; break;
            case "breakdown": key = "inari_sad_drunk"; break;
            case "prisoner": case "captive": key = "inari_prisoner"; break;
            case "officer": case "admin": case "governor": key = "inari_officer"; break;
            case "partner": key = "inari_yours"; break;
            case "crew": key = "inari_sad_drunk"; break;
            default:
                key = importance() == PersonImportance.VERY_LOW ? "inari_sad_drunk"
                        : importance().ordinal() >= PersonImportance.MEDIUM.ordinal() ? "inari_feisty" : "inari_normal";
        }
        p.setPortraitSprite(UAFSS_People.P + key + ".png");
    }

    /** True if Inari can be found in this market's bar right now. */
    public static boolean isInBarAt(MarketAPI market) {
        if (market == null) return false;
        if (!stateIs("unmet", "bar1", "second_chance", "second_chance_job", "contact", "ruined", "breakdown")) return false;
        if (Negotiations.aboard()) return false;
        if (stateIs("unmet") && UAFSS_Util.flag("uafss_inari_offerCD")) return false;
        if (stateIs("ruined") && UAFSS_Util.flag("uafss_inari_glimpseCD")) return false;
        String here = UAFSS_Util.getStr("uafss_inari_market", null);
        return market.getId().equals(here);
    }

    public static MarketAPI currentMarket() {
        String id = UAFSS_Util.getStr("uafss_inari_market", null);
        return id == null ? null : Global.getSector().getEconomy().getMarket(id);
    }

    public static void moveTo(MarketAPI market) {
        if (market == null) return;
        UAFSS_Util.setStr("uafss_inari_market", market.getId());
        UAFSS_People.placeAt(UAFSS_Ids.INARI, market, false);
        InariContactIntel c = InariContactIntel.get();
        if (c != null) c.moveTo(market);
    }

    /** Her base: she lives on New Aurora at the start of her story and as a contact. */
    public static MarketAPI home() {
        return UAFSS_Util.newAurora();
    }

    /** UAF markets with a bar, weighted toward New Aurora and Vermilion (file 04). Used once her life falls apart. */
    public static MarketAPI pickBar(MarketAPI exclude) {
        WeightedRandomPicker<MarketAPI> picker = new WeightedRandomPicker<>();
        for (MarketAPI m : Global.getSector().getEconomy().getMarketsCopy()) {
            if (!UAFSS_Ids.UAF.equals(m.getFactionId())) continue;
            if (m.isHidden() || m.getSize() < 3 || m == exclude) continue;
            if (m.getId().equals(UAFSS_Ids.HEM_FAYETTE_MARKET)) continue;
            if (Misc.getStorageCargo(m) == null && m.getSubmarket(Submarkets.SUBMARKET_OPEN) == null) continue;
            float w = 1f;
            if (m == UAFSS_Util.newAurora()) w = 4f;
            if (m == UAFSS_Util.findMarket(UAFSS_Ids.UAF_VERMILION_MARKET)) w = 3f;
            if (m.getStarSystem() != null && UAFSS_Util.newAurora() != null
                    && m.getStarSystem() == UAFSS_Util.newAurora().getStarSystem()) w += 1f;
            picker.add(m, w);
        }
        MarketAPI m = picker.pick();
        if (m == null) m = UAFSS_Util.newAurora();
        return m;
    }

    // ------------------------------------------------------------------ endings

    public static void ending(String name, String newState, String message, TextPanelAPI text) {
        UAFSS_Util.setStr("uafss_inari_ending", name);
        UAFSS_Util.stamp("ending");
        InariContactIntel.end(true);
        for (InariQuestIntel q : InariQuestIntel.active()) {
            if (!q.questId.startsWith("lore_") && !q.questId.startsWith("hf_")) q.endQuiet();
        }
        setState(newState);
        news("Inari LaFayette: \"" + name + "\"", message != null ? message : "Inari LaFayette's story has ended.");
        if (text != null) {
            text.setFontSmallInsignia();
            text.addPara("Inari LaFayette's story ended: \"%s\".", Misc.getHighlightColor(), name);
            text.setFontInsignia();
        }
    }

    /** Story news: a notification that also stays in the intel screen's Story tab until deleted. */
    public static void news(String title, String line) {
        news(title, line, null);
    }

    public static void news(String title, String line, SectorEntityToken where) {
        uafss.intel.StoryLogIntel.add(title, line, where);
    }

    // ------------------------------------------------------------------ quest factory

    public static InariQuestIntel startQuest(String id, String variant, InteractionDialogAPI dialog) {
        TextPanelAPI text = dialog == null ? null : dialog.getTextPanel();
        MarketAPI here = dialog != null && dialog.getInteractionTarget() != null ? dialog.getInteractionTarget().getMarket() : null;
        InariQuestIntel q = null;
        switch (id) {
            case "bar1":
                if ("smuggle".equals(variant)) {
                    q = deliver("bar1", "Inari's Delicate Shipment", pickFreePort(here), true, 45, 45000, 1f);
                    q.description = "Inari's \"delicate little shipment\" has to slip past a few overly curious inspectors.";
                } else {
                    q = deliver("bar1", "Inari's Surplus Manifest", pickUafMarket(here, true), false, 45, 32000, 1f);
                    q.description = "A surplus manifest stuck in customs limbo. \"Completely legitimate, terribly profitable.\"";
                }
                q.data.put("variant", variant);
                q.returnText = "Return to Inari LaFayette to collect your pay.";
                break;
            case "second_chance":
                q = deliver("second_chance", "Inari's Last Ledger", pickFreePort(here), true, 35, 12000, 0.7f);
                q.description = "A desperate, low-margin smuggling run to plug a hole in Inari's ledgers.";
                break;
            case "job":
                q = JobBoard.accept(variant, here);
                break;
            case "nego": {
                MarketAPI t = Negotiations.pickTarget(here);
                if (t == null) return null;
                boolean trade = Negotiations.isTradeContract(t);
                q = Negotiations.createNego(t, trade, Negotiations.reward(trade));
                break;
            }
            case "1A":
                q = deliver("1A", "No Customs, No Questions", pickFreePort(here), true, 45, 70000, 1.5f);
                q.commodityId = Commodities.HAND_WEAPONS;
                q.quantity = 60;
                q.weaponId = null;
                q.weaponQty = 0;
                q.objectiveText = "Deliver " + q.cargoLabel() + " to " + q.destMarket().getName() + " with your transponder off";
                q.description = "Misrouted UAF surplus arms for an off-grid buyer. Keep the navy in the dark.";
                break;
            case "1B": {
                MarketAPI pirate = pickPirateMarket(here);
                if ("raid".equals(variant)) {
                    q = new InariQuestIntel("1B", "Red Ledger Bargain");
                    q.kind = Kind.DESTROY;
                    q.durationDays = 60;
                    q.rewardCredits = 90000;
                    q.description = "Pirates intercepted a shipment from one of Inari's gray-market contacts. Take it back.";
                    SectorEntityToken lair = pirate != null ? pirate.getPrimaryEntity() : UAFSS_Util.newAurora().getPrimaryEntity();
                    q.objectiveText = "Defeat the pirate fleet holding Inari's cargo near " + where(lair);
                    CampaignFleetAPI f = spawnNear(lair, Factions.PIRATES, FleetTypes.TRADE_SMUGGLER, "Red Ledger Hijackers", 70, 20, "1B");
                    q.addTarget(f);
                    q.data.put("areaEntity", lair);
                } else {
                    q = new InariQuestIntel("1B", "Red Ledger Bargain");
                    q.kind = Kind.VISIT;
                    q.durationDays = 60;
                    q.rewardCredits = 0; // net profit is paid by Inari at the report
                    q.destMarketId = pirate != null ? pirate.getId() : null;
                    q.description = "Buy high-margin illicit goods at a pirate market for Inari. Bring 60,000 credits for the broker.";
                    q.objectiveText = "Buy the goods from Yue Shan at " + (pirate != null ? pirate.getName() : "a pirate market");
                    if (pirate != null) UAFSS_People.placeAt(UAFSS_Ids.PIRATE_BROKER, pirate, true);
                }
                q.data.put("variant", variant);
                break;
            }
            case "1C": {
                q = new InariQuestIntel("1C", "The Runner Who Vanished");
                q.kind = Kind.DESTROY;
                q.durationDays = 75;
                q.rewardCredits = 80000;
                q.description = "Brant Okonkwo, a freelancer Inari hired, bolted with a shipment. Find his fleet and settle accounts.";
                MarketAPI hide = pickFreePort(here);
                q.objectiveText = "Find Brant Okonkwo's fleet near " + where(hide != null ? hide.getPrimaryEntity() : UAFSS_Util.newAurora().getPrimaryEntity())
                        + " and recover the cargo";
                CampaignFleetAPI f = spawnNear(hide != null ? hide.getPrimaryEntity() : UAFSS_Util.newAurora().getPrimaryEntity(),
                        Factions.INDEPENDENT, FleetTypes.TRADE_SMUGGLER, "Okonkwo's Runners", 35, 25, "1C");
                f.getMemoryWithoutUpdate().set("$uafss_thief", true);
                f.setCommander(UAFSS_Util.person(UAFSS_Ids.COURIER_THIEF));
                f.getFlagship().setCaptain(UAFSS_Util.person(UAFSS_Ids.COURIER_THIEF));
                q.addTarget(f);
                q.data.put("areaEntity", hide != null ? hide.getPrimaryEntity() : null);
                break;
            }
            case "2A": {
                MarketAPI garrison = UAFSS_Util.findMarket(UAFSS_Ids.UAF_NUR_MARKET);
                if (garrison == null || garrison == here) garrison = pickUafMarket(here, false);
                q = new InariQuestIntel("2A", "Quiet Requisition");
                q.kind = Kind.PROCURE;
                q.destMarketId = garrison.getId();
                q.commodityId = Commodities.HAND_WEAPONS;
                q.quantity = 80;
                q.commodity2Id = Commodities.SUPPLIES;
                q.quantity2 = 300;
                q.durationDays = 60;
                q.rewardCredits = 110000;
                q.description = "Sympathetic quartermasters still need munitions and provisions, delivered without drawing heat from High Command.";
                q.objectiveText = "Deliver 80 heavy armaments and 300 supplies to Commander Rhee at " + garrison.getName();
                UAFSS_People.placeAt(UAFSS_Ids.QUARTERMASTER, garrison, true);
                break;
            }
            case "2B": {
                q = new InariQuestIntel("2B", "Contracted Deniability");
                q.kind = Kind.DESTROY;
                q.durationDays = 60;
                q.rewardCredits = 120000;
                q.description = "Someone in the rival cliques hired Auroran mercenaries to harass Inari's couriers.";
                MarketAPI nur = UAFSS_Util.findMarket(UAFSS_Ids.UAF_NUR_MARKET);
                SectorEntityToken near = nur != null ? nur.getPrimaryEntity() : UAFSS_Util.newAurora().getPrimaryEntity();
                q.objectiveText = "Defeat the mercenary fleet harassing Inari's couriers near " + where(near);
                CampaignFleetAPI f = spawnNear(near, Factions.MERCENARY, FleetTypes.MERC_PRIVATEER, "Kestrel's Contract Wing", 110, 0, "2B");
                f.setCommander(UAFSS_Util.person(UAFSS_Ids.MERC_CAPTAIN));
                q.addTarget(f);
                q.data.put("areaEntity", near);
                break;
            }
            case "2C": {
                MarketAPI dest = UAFSS_Util.findMarket(UAFSS_Ids.UAF_NDY_MARKET);
                if (dest == null || dest == here) dest = pickUafMarket(here, false);
                q = deliver("2C", "Ledger of Rivals", dest, false, 45, 220000, 2f);
                q.description = "A priority delivery to cement Inari's standing with mid-tier commanders. Her enemies have tipped off mercenaries.";
                q.data.put("ambush", true);
                break;
            }
            case "convoy": {
                q = new InariQuestIntel("convoy", "The Jac-Kal Convoy");
                q.kind = Kind.DESTROY;
                q.durationDays = 60;
                q.rewardCredits = 60000;
                q.description = "The recovered logs point to a Jac-Kal smuggling convoy loaded with heavy weapons and drugs.";
                MarketAPI from = pickFreePort(here);
                SectorEntityToken at = from != null ? from.getPrimaryEntity() : UAFSS_Util.newAurora().getPrimaryEntity();
                q.objectiveText = "Intercept and destroy the rivals' smuggling convoy near " + where(at);
                CampaignFleetAPI f = spawnNear(at, Factions.INDEPENDENT, FleetTypes.TRADE_SMUGGLER, "Jac-Kal Convoy", 60, 60, "convoy");
                q.data.put("areaEntity", at);
                f.getCargo().addCommodity(Commodities.HAND_WEAPONS, 120);
                f.getCargo().addCommodity(Commodities.DRUGS, 120);
                q.addTarget(f);
                break;
            }
            case "strike": {
                q = new InariQuestIntel("strike", "The Entiaris Strike");
                q.kind = Kind.STORY;
                q.durationDays = 150;
                q.returnToGiver = true;
                MarketAPI ent = UAFSS_Util.entiaris();
                q.destMarketId = ent != null ? ent.getId() : null;
                if (UAFSS_Util.isNex()) {
                    q.description = "Inari convinced the Admiralty to strike Entiaris. She wants you to lead the invasion.";
                    q.objectiveText = "Invade Entiaris and hand it to the UAF";
                } else {
                    q.description = "Inari convinced the Admiralty to strike Entiaris. Break the defences; the UAF follows up.";
                    q.objectiveText = "Destroy Entiaris' orbital station, then raid the spaceport";
                }
                q.returnText = "Entiaris is in UAF hands. Report to Inari.";
                break;
            }
            case "gov_trade": {
                MarketAPI ent = UAFSS_Util.entiaris();
                String com = pickShortage(ent);
                q = new InariQuestIntel("gov_trade", "Entiaris Relief Convoy");
                q.kind = Kind.PROCURE;
                q.destMarketId = ent.getId();
                q.commodityId = com;
                q.quantity = 150;
                q.durationDays = 60;
                q.rewardCredits = 70000;
                q.returnToGiver = false;
                q.description = "Entiaris is short of " + Global.getSettings().getCommoditySpec(com).getLowerCaseName() + ".";
                q.objectiveText = "Deliver 150 " + Global.getSettings().getCommoditySpec(com).getLowerCaseName() + " to Entiaris";
                break;
            }
            case "gov_bounty": {
                q = new InariQuestIntel("gov_bounty", "Remnants of the Entiaris Garrison");
                q.kind = Kind.DESTROY;
                q.durationDays = 60;
                q.rewardCredits = 90000;
                q.returnToGiver = false;
                q.description = "Pirates who escaped Entiaris are raiding its shipping lanes.";
                SectorEntityToken near = UAFSS_Util.entiaris().getPrimaryEntity();
                StarSystemAPI sys = near.getStarSystem();
                if (sys != null && !sys.getJumpPoints().isEmpty()) near = sys.getJumpPoints().get(sys.getJumpPoints().size() - 1);
                q.objectiveText = "Destroy the pirate fleet that escaped Entiaris, last seen near " + where(near);
                CampaignFleetAPI f = spawnNear(near, Factions.PIRATES, FleetTypes.PATROL_MEDIUM, "Entiaris Holdouts", 90, 0, "gov_bounty");
                q.addTarget(f);
                q.data.put("areaEntity", near);
                break;
            }
            case "marines": {
                MarketAPI ent = UAFSS_Util.entiaris();
                q = new InariQuestIntel("marines", "Holding Entiaris");
                q.kind = Kind.PROCURE;
                q.destMarketId = ent.getId();
                q.commodityId = Commodities.MARINES;
                q.quantity = 500;
                q.commodity2Id = Commodities.HAND_WEAPONS;
                q.quantity2 = 500;
                q.durationDays = 120;
                q.rewardCredits = 150000;
                q.returnToGiver = false;
                q.description = "Inari needs a garrison she can trust to keep Entiaris from going the way it went the first time.";
                q.objectiveText = "Deliver 500 marines and 500 heavy armaments to Entiaris";
                break;
            }
            case "lore_ledger": {
                MarketAPI nur = UAFSS_Util.findMarket(UAFSS_Ids.UAF_NUR_MARKET);
                if (nur == null) nur = pickUafMarket(null, true);
                q = new InariQuestIntel("lore_ledger", "Ghosts of the Ledger");
                q.kind = Kind.VISIT;
                q.destMarketId = nur.getId();
                q.durationDays = 0;
                q.canAbandon = false;
                q.description = "The audit that ruined House LaFayette was falsified. A retired auditor drinks away his pension somewhere on " + nur.getName() + ".";
                q.objectiveText = "Find the retired auditor in the bar at " + nur.getName();
                q.returnText = "Bring the original manifests to Inari.";
                break;
            }
            case "lore_sabotage": {
                q = new InariQuestIntel("lore_sabotage", "Sanctions & Sabotage");
                q.kind = Kind.DESTROY;
                q.durationDays = 0;
                q.canAbandon = false;
                q.description = "Mercenaries hired by the Jac-Kals blockade the supply runs to Hem Fayette. A courier carries their payment orders.";
                q.objectiveText = "Break the interdiction fleets at Aoi's jump-points and stop the courier";
                SectorEntityToken hf = HemFayette.get();
                SectorEntityToken anchor = hf != null ? hf : UAFSS_Util.newAurora().getPrimaryEntity();
                StarSystemAPI sys = anchor.getStarSystem();
                SectorEntityToken a = anchor, b = anchor;
                if (sys != null && sys.getJumpPoints().size() > 0) a = sys.getJumpPoints().get(0);
                if (sys != null && sys.getJumpPoints().size() > 1) b = sys.getJumpPoints().get(1);
                q.addTarget(spawnNear(a, Factions.MERCENARY, FleetTypes.MERC_BOUNTY_HUNTER, "Jac-Kal Interdiction Wing", 100, 0, "lore_sabotage"));
                q.addTarget(spawnNear(b, Factions.MERCENARY, FleetTypes.MERC_BOUNTY_HUNTER, "Jac-Kal Interdiction Wing", 100, 0, "lore_sabotage"));
                CampaignFleetAPI courier = spawnNear(anchor, Factions.INDEPENDENT, FleetTypes.TRADE_SMALL, "Jac-Kal Courier", 15, 10, "lore_sabotage");
                courier.getMemoryWithoutUpdate().set("$uafss_courier", true);
                q.addTarget(courier);
                q.data.put("areaEntity", anchor);
                q.returnText = "Bring the payment orders to Inari.";
                break;
            }
            default:
                UAFSS_Util.log.warn("UAFSS: unknown quest " + id);
                return null;
        }
        if (q == null) return null;
        q.start(text);
        if (q.kind == Kind.DELIVER && !q.awaitingPickup()) q.giveCargo(text, here);
        return q;
    }

    /**
     * A delivery job with ordinary cargo. Freight is cheap bulk (food, ore, metals, domestic goods or crates of
     * low-grade weapons) sized to the player's holds; smuggling is valuable contraband (organs, AI cores,
     * heavy armaments, drugs, Domain-grade parts, Semibreve launchers). scale grows the amounts with the job.
     */
    static InariQuestIntel deliver(String id, String title, MarketAPI dest, boolean smuggle, float days, int reward, float scale) {
        InariQuestIntel q = new InariQuestIntel(id, title);
        q.kind = Kind.DELIVER;
        if (dest == null) dest = UAFSS_Util.newAurora();
        q.destMarketId = dest.getId();
        if (smuggle) pickContraband(q, scale);
        else pickFreight(q, scale);
        q.needsTransponderOff = smuggle;
        q.durationDays = days;
        q.rewardCredits = reward;
        q.objectiveText = "Deliver " + q.cargoLabel() + " to " + dest.getName() + (smuggle ? " with your transponder off" : "");
        return q;
    }

    static final String[] FREIGHT = {Commodities.FOOD, Commodities.ORGANICS, Commodities.ORE, Commodities.METALS, Commodities.DOMESTIC_GOODS};
    static final String[] FREIGHT_WEAPONS = {"lightmg", "lightac", "lightmortar", "mininglaser", "vulcan"};

    /** Freight that only a well-connected broker gets: worth more per unit. */
    static final String[] FREIGHT_VALUABLE = {Commodities.HEAVY_MACHINERY, Commodities.SUPPLIES, Commodities.LUXURY_GOODS, Commodities.RARE_METALS};

    static void pickFreight(InariQuestIntel q, float scale) {
        Random r = new Random();
        float room = Math.max(150f, UAFSS_Util.cargoCapacity() * 0.7f);
        if (Connections.get() >= Connections.CHAIN2 && r.nextFloat() < 0.4f) {
            q.commodityId = FREIGHT_VALUABLE[r.nextInt(FREIGHT_VALUABLE.length)];
            q.quantity = (int) Math.max(80, Math.min(room, 120 * scale)) / 10 * 10;
            return;
        }
        if (r.nextFloat() < 0.3f) {
            String w = FREIGHT_WEAPONS[r.nextInt(FREIGHT_WEAPONS.length)];
            if (Global.getSettings().getWeaponSpec(w) != null) {
                q.weaponId = w;
                q.weaponQty = Math.max(20, Math.min(120, (int) (40 * scale) / 5 * 5));
                return;
            }
        }
        q.commodityId = FREIGHT[r.nextInt(FREIGHT.length)];
        q.quantity = (int) Math.max(150, Math.min(room, 300 * scale)) / 10 * 10;
    }

    static void pickContraband(InariQuestIntel q, float scale) {
        WeightedRandomPicker<String> pick = new WeightedRandomPicker<>();
        pick.add(Commodities.ORGANS, 2f);
        pick.add(Commodities.DRUGS, 2f);
        pick.add(Commodities.HAND_WEAPONS, 2f);
        float rich = 1f + Connections.get() / 35f;             // more Connections, more valuable contraband
        pick.add(Commodities.GAMMA_CORE, rich);
        pick.add(UAFSS_Ids.C_DOMAIN_PARTS, rich);
        if (Global.getSettings().getWeaponSpec(UAFSS_Ids.W_SEMIBREVE) != null) pick.add(UAFSS_Ids.W_SEMIBREVE, rich);
        String c = pick.pick();
        if (UAFSS_Ids.W_SEMIBREVE.equals(c)) {
            q.weaponId = c;
            q.weaponQty = Math.max(2, Math.round(3 * scale));
        } else if (Commodities.GAMMA_CORE.equals(c)) {
            q.commodityId = c;
            q.quantity = Math.max(2, Math.round(3 * scale));
        } else if (UAFSS_Ids.C_DOMAIN_PARTS.equals(c)) {
            q.commodityId = c;
            q.quantity = Math.max(5, Math.round(10 * scale));
        } else {
            q.commodityId = c;
            q.quantity = Math.max(20, Math.round(40 * scale) / 5 * 5);
        }
        q.suspicion = 0.15f + 0.05f * scale;
    }

    /** "the Nur spaceport in the Aoi star system" style location for objective texts. */
    public static String where(SectorEntityToken e) {
        if (e == null) return "an unknown location";
        return e.getName() + " in the " + e.getContainingLocation().getNameWithLowercaseType();
    }

    public static CampaignFleetAPI spawnNear(SectorEntityToken near, String faction, String type, String name,
                                             float combat, float freighters, String questId) {
        MarketAPI src = near.getMarket();
        CampaignFleetAPI f = UAFSS_Util.makeFleet(faction, type, name, combat, freighters, src, 1f);
        if (f == null) {
            f = Global.getFactory().createEmptyFleet(faction, name, true);
            f.getFleetData().addFleetMember(Global.getFactory().createFleetMember(FleetMemberType.SHIP, "buffalo_d_Standard"));
        }
        LocationAPI loc = near.getContainingLocation();
        loc.addEntity(f);
        Vector2fHelper.placeNear(f, near, 600f);
        UAFSS_Util.makeHostileQuestFleet(f, "uafss_" + questId);
        f.getMemoryWithoutUpdate().set(MemFlags.MEMORY_KEY_PATROL_ALLOW_TOFF, true);
        // A point that circles the anchor; the fleet follows it, so it visibly patrols instead of parking.
        float dist = near.getRadius() + 700f;
        SectorEntityToken beat = loc.createToken(near.getLocation().x, near.getLocation().y + dist);
        beat.setCircularOrbit(near, (float) Math.random() * 360f, dist, 12f);
        f.addAssignment(FleetAssignment.ORBIT_AGGRESSIVE, beat, 1000000f, "patrolling");
        return f;
    }

    public static MarketAPI pickUafMarket(MarketAPI exclude, boolean preferOtherSystem) {
        WeightedRandomPicker<MarketAPI> picker = new WeightedRandomPicker<>();
        for (MarketAPI m : Global.getSector().getEconomy().getMarketsCopy()) {
            if (!UAFSS_Ids.UAF.equals(m.getFactionId()) || m.isHidden() || m == exclude) continue;
            if (m.getSize() < 3) continue;
            float w = 1f;
            if (preferOtherSystem && exclude != null && m.getContainingLocation() != exclude.getContainingLocation()) w = 3f;
            picker.add(m, w);
        }
        MarketAPI m = picker.pick();
        return m != null ? m : UAFSS_Util.newAurora();
    }

    /** Free ports and pirate or independent markets near Aoi (smuggling destinations). */
    public static MarketAPI pickFreePort(MarketAPI exclude) {
        MarketAPI na = UAFSS_Util.newAurora();
        List<MarketAPI> list = new ArrayList<>();
        for (MarketAPI m : Global.getSector().getEconomy().getMarketsCopy()) {
            if (m.isHidden() || m == exclude || UAFSS_Ids.UAF.equals(m.getFactionId()) || m.isPlayerOwned()) continue;
            boolean ok = m.isFreePort() || Factions.PIRATES.equals(m.getFactionId()) || Factions.INDEPENDENT.equals(m.getFactionId());
            if (!ok) continue;
            list.add(m);
        }
        if (list.isEmpty()) return pickUafMarket(exclude, true);
        if (na != null) {
            final MarketAPI ref = na;
            list.sort((a, b) -> Float.compare(Misc.getDistanceLY(a.getLocationInHyperspace(), ref.getLocationInHyperspace()),
                    Misc.getDistanceLY(b.getLocationInHyperspace(), ref.getLocationInHyperspace())));
        }
        WeightedRandomPicker<MarketAPI> picker = new WeightedRandomPicker<>();
        for (int i = 0; i < Math.min(4, list.size()); i++) picker.add(list.get(i));
        return picker.pick();
    }

    public static MarketAPI pickPirateMarket(MarketAPI exclude) {
        MarketAPI ent = UAFSS_Util.entiaris();
        if (ent != null && Factions.PIRATES.equals(ent.getFactionId()) && ent != exclude) return ent;
        MarketAPI na = UAFSS_Util.newAurora();
        MarketAPI best = null;
        float bestDist = Float.MAX_VALUE;
        for (MarketAPI m : Global.getSector().getEconomy().getMarketsCopy()) {
            if (m.isHidden() || m == exclude || !Factions.PIRATES.equals(m.getFactionId())) continue;
            float d = na == null ? 0 : Misc.getDistanceLY(m.getLocationInHyperspace(), na.getLocationInHyperspace());
            if (d < bestDist) { bestDist = d; best = m; }
        }
        return best != null ? best : pickFreePort(exclude);
    }

    static String pickShortage(MarketAPI m) {
        String[] options = {Commodities.FOOD, Commodities.SUPPLIES, Commodities.HEAVY_MACHINERY, Commodities.DOMESTIC_GOODS, Commodities.METALS};
        String best = Commodities.FOOD;
        float worst = -1;
        for (String c : options) {
            if (m == null || m.getCommodityData(c) == null) continue;
            float deficit = m.getCommodityData(c).getDeficitQuantity();
            if (deficit > worst) { worst = deficit; best = c; }
        }
        return best;
    }

    // ------------------------------------------------------------------ quest hooks

    public static void onObjectiveDone(InariQuestIntel q, TextPanelAPI text) {
        if ("strike".equals(q.questId)) {
            onEntiarisTakenByUaf(text);
        }
        if ("nego".equals(q.questId) && "favor".equals(String.valueOf(q.data.get("stage")))) {
            Negotiations.onFavorDone(q);
        }
    }

    /** Her normal jobs run under the ids job, job2 ... job5 (more Connections, more at once). */
    public static boolean isJob(InariQuestIntel q) {
        return q != null && q.questId.startsWith("job");
    }

    public static int openJobs() {
        int n = 0;
        for (InariQuestIntel q : InariQuestIntel.active()) if (isJob(q)) n++;
        return n;
    }

    public static String freeJobId() {
        for (String id : new String[]{"job", "job2", "job3", "job4", "job5"}) if (InariQuestIntel.get(id) == null) return id;
        return "job";
    }

    public static void onTargetDestroyed(InariQuestIntel q, CampaignFleetAPI fleet) {
        CargoAPI cargo = Global.getSector().getPlayerFleet().getCargo();
        switch (q.questId) {
            case "1B": {
                // Inari's intercepted shipment, recovered from the hijackers' holds; she takes it at the report.
                cargo.addCommodity(Commodities.LUXURY_GOODS, 60);
                cargo.addCommodity(Commodities.DRUGS, 40);
                Map<String, Integer> back = new HashMap<>();
                back.put(Commodities.LUXURY_GOODS, 60);
                back.put(Commodities.DRUGS, 40);
                q.data.put("returnCargo", back);
                news("Red Ledger Bargain", "Your salvage teams recover Inari's shipment from the hijackers' holds: 60 luxury goods and 40 recreational drugs. Bring them to her.");
                break;
            }
            case "2B":
                UAFSS_Util.setFlag("uafss_hasRivalLogs", true);
                news("Contracted Deniability", "Your salvage teams pull the mercenaries' manifest logs from the wreckage. They name who paid.");
                break;
            case "1C":
                if (!q.objectiveDone) {
                    FleetMemberAPI m = Global.getFactory().createFleetMember(FleetMemberType.SHIP, "buffalo_Standard");
                    m.setShipName("Okonkwo's Freighter");
                    Global.getSector().getPlayerFleet().getFleetData().addFleetMember(m);
                    news("The Runner Who Vanished", "You take Okonkwo's freighter, with Inari's cargo still in its hold.");
                }
                break;
            case "lore_sabotage":
                if (fleet.getMemoryWithoutUpdate().getBoolean("$uafss_courier")) {
                    UAFSS_Util.setFlag("uafss_hasPaymentOrders", true);
                    news("Sanctions & Sabotage", "The courier's datacore holds payment orders signed by the Jac-Kals.");
                }
                break;
        }
    }

    public static void onQuestCompleted(InariQuestIntel q, TextPanelAPI text) {
        if (isJob(q)) {
            UAFSS_Util.addInt("uafss_inari_qp", 1);
            UAFSS_Util.addInt("uafss_inari_jobsDone", 1);
            Connections.add(1, "job done", text);
            return;
        }
        switch (q.questId) {
            case "nego":
                Negotiations.onCompleted(q, text);
                break;
            case "envoy":
                Negotiations.disembark();
                break;
            case "gov_trade":
            case "gov_bounty":
                addGovernance(text);
                calmEntiaris(1, text);
                break;
            case "marines":
                calmEntiaris(2, text);
                PersonAPI p = UAFSS_Util.inari();
                if (p != null) p.getStats().setSkillLevel(UAFSS_Ids.SKILL_STEADY, 1);
                UAFSS_Util.setFlag("uafss_inari_marinesDone", true);
                if (text != null) UAFSS_Util.info(text, "Inari gains the administrator skill Steady Hand: +1 stability on the colony she governs.");
                break;
        }
    }

    public static void onQuestFailed(InariQuestIntel q, TextPanelAPI text) {
        if (isJob(q)) {
            UAFSS_Util.adjustPersonRel(UAFSS_Util.inari(), -5, text);
            return;
        }
        switch (q.questId) {
            case "nego":
                UAFSS_Util.adjustPersonRel(UAFSS_Util.inari(), -3, text);
                break;
            case "envoy":
                Negotiations.disembark();
                UAFSS_Util.adjustPersonRel(UAFSS_Util.inari(), -5, text);
                news("Inari LaFayette", "The trip with Inari fell through. She found her own way home to New Aurora.");
                break;
            case "bar1":
                enterSpiralCooldown();
                break;
            case "second_chance":
                setState("ruined");
                UAFSS_Util.setInt("uafss_inari_glimpse", 0);
                moveTo(pickBar(null));
                break;
            case "1A":
                chain1Failed("stockade");
                break;
            case "1B":
            case "1C":
                chain1Failed("stranded");
                break;
            case "2A":
            case "2B":
            case "2C":
                chain2Failed(text);
                break;
            case "strike":
                boolean fought = UAFSS_Util.flag("uafss_strike_fought");
                UAFSS_Util.setInt("uafss_inari_chain", 0);
                UAFSS_Util.setFlag("uafss_strike_cd", 90f);
                UAFSS_Util.adjustFactionRep(UAFSS_Ids.UAF, -10, text);
                UAFSS_Util.adjustPersonRel(UAFSS_Util.inari(), fought ? 10 : -10, text);
                UAFSS_Util.setStr("uafss_strike_result", fought ? "lost" : "nofight");
                break;
            case "convoy":
                break;
        }
    }

    // ------------------------------------------------------------------ transitions

    public static void enterSpiralCooldown() {
        UAFSS_Util.addInt("uafss_inari_failBar1", 1);
        UAFSS_Util.stamp("spiral");
        UAFSS_Util.setInt("uafss_spiral_days", 30 + new Random().nextInt(31));
        setState("downtrodden");
    }

    public static void becomeContact(PersonImportance imp, MarketAPI market, TextPanelAPI text) {
        setState("contact");
        setImportance(imp, text);
        if (market == null) market = currentMarket();
        if (market == null) market = UAFSS_Util.newAurora();
        moveTo(market);
        InariContactIntel.ensure(market, text);
        UAFSS_Util.setFlag("uafss_nia_sawContact", false);
        updatePortrait();
    }

    public static void startChain(int chain, TextPanelAPI text) {
        UAFSS_Util.setInt("uafss_inari_chain", chain);
        UAFSS_Util.setInt("uafss_inari_qp", 0);
    }

    static void chain1Failed(String where) {
        UAFSS_Util.setInt("uafss_inari_chain", 0);
        InariContactIntel.end(false);
        MarketAPI loc = "stockade".equals(where) ? UAFSS_Util.newAurora() : UAFSS_Util.entiaris();
        if (loc == null) loc = UAFSS_Util.newAurora();
        UAFSS_Util.setStr("uafss_inari_failLoc", loc.getId());
        UAFSS_Util.stamp("chain1fail");
        UAFSS_Util.setInt("uafss_chain1fail_days", 45 + new Random().nextInt(16));
        setState(where);
        news("Inari LaFayette", "stockade".equals(where)
                ? "Inari was caught with unmanifested contraband, stripped of rank and locked in a UAF stockade."
                : "Inari's transport and funds were impounded on Entiaris. She is stranded there, penniless.");
    }

    static void chain2Failed(TextPanelAPI text) {
        UAFSS_Util.setInt("uafss_inari_chain", 0);
        int fails = UAFSS_Util.addInt("uafss_inari_failChain2", 1);
        if (fails >= 2) {
            setState("breakdown");
            setImportance(PersonImportance.VERY_LOW, text);
        } else {
            setImportance(PersonImportance.VERY_LOW, text);
            UAFSS_Util.setFlag("uafss_inari_chain1Done", false);
            UAFSS_Util.setFlag("uafss_inari_chain2Locked", true);
            UAFSS_Util.setFlag("uafss_inari_chain2FailScene", true);
        }
    }

    // ------------------------------------------------------------------ Entiaris

    public static void onEntiarisTakenByUaf(TextPanelAPI text) {
        UAFSS_Util.setFlag("uafss_entiaris_uaf", true);
        if (stateIs("contact") && importance() == PersonImportance.MEDIUM) {
            UAFSS_Util.setFlag("uafss_inari_appointmentPending", true);
        } else if (stateIs("officer")) {
            UAFSS_Util.setFlag("uafss_inari_officerEntiarisTalk", true);
            news("Entiaris", "Entiaris is back in UAF hands. Inari asks for a word in the wardroom.");
        }
    }

    /** "Report to Entiaris immediately; bring your own ledger." */
    public static void appointGovernor(TextPanelAPI text) {
        MarketAPI ent = UAFSS_Util.entiaris();
        PersonAPI inari = UAFSS_Util.inari();
        if (ent == null || inari == null) return;
        UAFSS_Util.setFlag("uafss_inari_appointmentPending", false);
        setState("governor");
        setImportance(PersonImportance.HIGH, text);
        UAFSS_Util.setFlag("uafss_inari_governedEntiaris", true);
        UAFSS_Util.stamp("governor");
        inari.getStats().setSkillLevel(UAFSS_Ids.SKILL_LOGISTICS, 1);
        inari.setPostId(Ranks.POST_ADMINISTRATOR);
        ent.setAdmin(inari);
        moveTo(ent);
        UAFSS_People.placeAt(UAFSS_Ids.INARI, ent, true);
        if (!ent.hasCondition(UAFSS_Ids.COND_GOVERNANCE)) ent.addCondition(UAFSS_Ids.COND_GOVERNANCE);
        ent.reapplyConditions();
    }

    public static void addGovernance(TextPanelAPI text) {
        int stab = Math.min(2, UAFSS_Util.getInt("uafss_ent_stab") + 1);
        int acc = Math.min(20, UAFSS_Util.getInt("uafss_ent_access") + 5);
        UAFSS_Util.setInt("uafss_ent_stab", stab);
        UAFSS_Util.setInt("uafss_ent_access", acc);
        MarketAPI ent = UAFSS_Util.entiaris();
        if (ent != null) ent.reapplyConditions();
        if (text != null) UAFSS_Util.info(text, "Entiaris: stability bonus now +" + stab + ", accessibility bonus now +" + acc + "% (caps +2 and +20%).");
        UAFSS_Util.adjustPersonRel(UAFSS_Util.inari(), 3, text);
    }

    /** Every governing mission takes unrest off Entiaris: recent unrest, and Nexerelin's rebellion if one runs. */
    public static void calmEntiaris(int points, TextPanelAPI text) {
        MarketAPI ent = UAFSS_Util.entiaris();
        if (ent == null) return;
        UAFSS_Util.setFlag("uafss_ent_playerHelped", true);
        com.fs.starfarer.api.impl.campaign.econ.RecentUnrest ru = com.fs.starfarer.api.impl.campaign.econ.RecentUnrest.get(ent, false);
        if (ru != null && ru.getPenalty() > 0) {
            int before = ru.getPenalty();
            ru.counter(points, "Inari LaFayette's governance");
            if (text != null) UAFSS_Util.info(text, "Entiaris: recent unrest " + before + " -> " + ru.getPenalty() + ".");
        }
        if (UAFSS_Util.isNex() && ent.hasCondition(UAFSS_Ids.COND_NEX_REBELLION)) {
            try {
                if (uafss.nex.NexBridge.strengthenGovernment(ent, points) && text != null) {
                    UAFSS_Util.info(text, "Entiaris: the government's hold against the rebellion grows.");
                }
            } catch (Throwable t) {
                UAFSS_Util.log.warn("UAFSS: could not weaken the Entiaris rebellion", t);
            }
        }
        ent.reapplyConditions();
    }

    /** No recent unrest and no rebellion on Entiaris. */
    public static boolean entiarisCalm() {
        MarketAPI ent = UAFSS_Util.entiaris();
        if (ent == null) return false;
        return com.fs.starfarer.api.impl.campaign.econ.RecentUnrest.getPenalty(ent) <= 0 && !ent.hasCondition(UAFSS_Ids.COND_NEX_REBELLION);
    }

    /** After her stabilisation talk: the governance bonus and the governing missions end. */
    public static void entiarisStabilized(TextPanelAPI text) {
        UAFSS_Util.setFlag("uafss_ent_stabilized", true);
        UAFSS_Util.setFlag("uafss_ent_stablePending", false);
        MarketAPI ent = UAFSS_Util.entiaris();
        if (ent != null) {
            ent.removeCondition(UAFSS_Ids.COND_GOVERNANCE);
            ent.reapplyConditions();
        }
        for (InariQuestIntel q : InariQuestIntel.active()) {
            if (q.questId.startsWith("gov_") || "marines".equals(q.questId)) q.endQuiet();
        }
        if (text != null) UAFSS_Util.info(text, "Entiaris is stable. Inari's Governance and her governing missions end.");
    }

    /** Called by InariManager when Entiaris changes owner. */
    public static void onEntiarisOwnerChanged(String oldOwner, String newOwner) {
        PersonAPI inari = UAFSS_Util.inari();
        if (inari == null) return;
        MarketAPI ent = UAFSS_Util.entiaris();
        UAFSS_Util.log.info("UAFSS: Entiaris " + oldOwner + " -> " + newOwner + ", Inari " + state());
        // The transfer may already have replaced her as administrator, so her last known colony counts too.
        MarketAPI runs = adminMarket();
        boolean adminThere = ent != null && (ent.getAdmin() == inari || (runs == null && currentMarket() == ent));

        if (UAFSS_Ids.UAF.equals(newOwner)) {
            InariQuestIntel strike = InariQuestIntel.get("strike");
            if (strike != null && InariQuestIntel.ACTIVE.equals(strike.status)) {
                strike.objectiveComplete(null);
            } else if (stateIs("captive") || (stateIs("prisoner") && "uaf".equals(UAFSS_Util.getStr("uafss_prisonerOf", "")))) {
                appointGovernor(null);
                news("Entiaris retaken", "The UAF retook Entiaris. Inari was found in the cells and reinstated as governor.");
            } else if (stateIs("prisoner")) {
                rescuePrisoner(null);
                news("Entiaris retaken", "The UAF retook Entiaris and found Inari in the cells. She is free, and back in your service as an administrator.");
            } else {
                onEntiarisTakenByUaf(null);
            }
            return;
        }

        if (Factions.PLAYER.equals(newOwner) || (ent != null && ent.isPlayerOwned())) {
            if (stateIs("governor")) {
                boolean hostile = Global.getSector().getPlayerFaction().isHostileTo(UAFSS_Ids.UAF);
                if (!hostile) {
                    // Path A: bought (Nexerelin purchase or a peaceful transfer)
                    UAFSS_Util.setFlag("uafss_inari_owner", true);
                    becomePlayerAdmin(true, null);
                    ent.setAdmin(inari);
                    news("Entiaris", "Entiaris changed hands. Its governor, Inari LaFayette, now answers to you: \"Owner.\"");
                } else {
                    setState("captive");
                    removeAdminFrom(ent);
                    UAFSS_People.placeAt(UAFSS_Ids.INARI, ent, false);
                    news("Entiaris", "The command bunker fell. Former governor Inari LaFayette is in your custody on Entiaris.");
                }
            } else if (stateIs("prisoner") && "player".equals(UAFSS_Util.getStr("uafss_prisonerOf", ""))) {
                becomePlayerAdmin(true, null);
                ent.setAdmin(inari);
                news("Entiaris retaken", "Inari was found in the cells and is back at her desk on Entiaris.");
            } else if (stateIs("prisoner")) {
                rescuePrisoner(null);
                news("Entiaris", "Your people opened the cells on Entiaris and found its former governor. Inari LaFayette is free and on her way home to New Aurora.");
            }
            return;
        }

        // pirates or anyone else
        if (stateIs("governor") || stateIs("captive") || (stateIs("admin") && adminThere)) {
            UAFSS_Util.setStr("uafss_prisonerOf", stateIs("admin") ? "player" : "uaf");
            UAFSS_Util.removeFromPlayerService(inari);
            removeAdminFrom(ent);
            InariContactIntel.end(true);
            setState("prisoner");
            UAFSS_People.placeAt(UAFSS_Ids.INARI, ent, false);
            news("Former governor of Entiaris taken prisoner",
                    "Entiaris fell. Inari LaFayette is held in the colony prison.");
        }
    }

    static void removeAdminFrom(MarketAPI m) {
        if (m != null && m.getAdmin() == UAFSS_Util.inari()) {
            if (m.isPlayerOwned()) m.setAdmin(Global.getSector().getPlayerPerson());
            else m.setAdmin(null);
        }
    }

    public static void rescuePrisoner(TextPanelAPI text) {
        String of = UAFSS_Util.getStr("uafss_prisonerOf", "uaf");
        if ("player".equals(of)) {
            becomePlayerAdmin(true, text);
        } else {
            becomeContact(PersonImportance.MEDIUM, UAFSS_Util.newAurora(), text);
            PersonAPI p = UAFSS_Util.inari();
            if (p != null) p.setPostId(Ranks.POST_OFFICER);
        }
    }

    // ------------------------------------------------------------------ recruitment

    public static void becomePlayerAdmin(boolean steady, TextPanelAPI text) {
        PersonAPI p = UAFSS_Util.inari();
        if (p == null) return;
        MarketAPI ent = UAFSS_Util.entiaris();
        if (stateIs("governor") && ent != null && ent.getAdmin() == p && !ent.isPlayerOwned()) ent.setAdmin(null);
        if (ent != null) ent.removeCondition(UAFSS_Ids.COND_GOVERNANCE);
        UAFSS_Util.removeFromPlayerService(p);
        p.getStats().setSkillLevel(UAFSS_Ids.SKILL_LOGISTICS, 1);
        if (steady || UAFSS_Util.flag("uafss_inari_governedEntiaris")) p.getStats().setSkillLevel(UAFSS_Ids.SKILL_STEADY, 1);
        UAFSS_Util.addAdmin(p, text);
        UAFSS_Util.setFlag("uafss_inari_noMissions", false);
        setState("admin");
        syncAdminContact();
    }

    /** The player colony Inari administers, or null while she waits in the administrator pool. */
    public static MarketAPI adminMarket() {
        PersonAPI p = UAFSS_Util.inari();
        if (p == null) return null;
        for (MarketAPI m : Misc.getPlayerMarkets(false)) if (m.getAdmin() == p) return m;
        return null;
    }

    public static boolean isPlayerAdmin() {
        PersonAPI p = UAFSS_Util.inari();
        if (p == null) return false;
        for (com.fs.starfarer.api.characters.AdminData a : Global.getSector().getCharacterData().getAdmins()) {
            if (a.getPerson() == p) return true;
        }
        return false;
    }

    /** As an administrator she stays a contact, at the colony she runs (or where she last was). */
    public static void syncAdminContact() {
        if (!stateIs("admin")) return;
        MarketAPI m = adminMarket();
        if (m == null) m = currentMarket();
        if (m == null) m = UAFSS_Util.newAurora();
        if (m == null) return;
        UAFSS_Util.setStr("uafss_inari_market", m.getId());
        InariContactIntel c = InariContactIntel.get();
        if (c == null) InariContactIntel.ensure(m, null);
        else c.moveTo(m);
    }

    /** Relationship lost when the player dismisses her from any post (issue 25). */
    public static final int DISMISS_PENALTY = -50;

    /**
     * The player dismissed her as administrator: she sulks off to Nia at Vermilion. She stays a contact of
     * medium importance there, offers no more missions, and thinks a lot less of the player (-50).
     */
    public static void dismissedAsAdmin() {
        dismissed("admin", "Dismissed as your administrator, Inari packed her two cases and left for Vermilion, to cry on Nia's shoulder.");
    }

    /** The player dismissed her as officer or partner (she is no longer on the officer roster). */
    public static void dismissedAsOfficer(String role) {
        dismissed(role, "partner".equals(role)
                ? "You sent Inari away. She took the first shuttle to Vermilion, and Nia has stopped answering your calls about her."
                : "Dismissed from your fleet, Inari took the first shuttle to Vermilion, to cry on Nia's shoulder.");
    }

    static void dismissed(String role, String newsLine) {
        PersonAPI p = UAFSS_Util.inari();
        if (p == null) return;
        MarketAPI verm = UAFSS_Util.findMarket(UAFSS_Ids.UAF_VERMILION_MARKET);
        if (verm == null) verm = UAFSS_Util.newAurora();
        UAFSS_Util.removeFromPlayerService(p);
        if (p.getFaction() == null || Factions.PLAYER.equals(p.getFaction().getId())) p.setFaction(UAFSS_Ids.UAF);
        UAFSS_Util.setFlag("uafss_inari_noMissions", true);
        UAFSS_Util.setFlag("uafss_inari_dismissedScene", true);
        UAFSS_Util.setFlag("uafss_inari_dismissed", true);
        UAFSS_Util.setStr("uafss_inari_dismissedRole", role);
        UAFSS_Util.addInt("uafss_inari_timesDismissed", 1);
        UAFSS_Util.setFlag("uafss_nia_dismissed", true);
        UAFSS_Util.setFlag("uafss_inari_owner", false);
        UAFSS_Util.setFlag("uafss_inari_noSalary", false);
        p.setPostId(Ranks.POST_OFFICER);
        UAFSS_Util.adjustPersonRel(p, DISMISS_PENALTY, null);
        becomeContact(PersonImportance.MEDIUM, verm, null);
        com.fs.starfarer.api.impl.campaign.missions.hub.BaseMissionHub.set(p, null);
        news("Inari LaFayette", newsLine + " (Relationship " + DISMISS_PENALTY + ".)", verm.getPrimaryEntity());
    }

    /** She agreed to come back after a dismissal. */
    public static void rehired(String role, TextPanelAPI text) {
        UAFSS_Util.setFlag("uafss_inari_dismissed", false);
        UAFSS_Util.setFlag("uafss_inari_noMissions", false);
        if ("admin".equals(role)) becomePlayerAdmin(UAFSS_Util.flag("uafss_inari_governedEntiaris"), text);
        else becomeOfficer("officer", text);
    }

    public static void becomeOfficer(String kind, TextPanelAPI text) {
        PersonAPI p = UAFSS_Util.inari();
        if (p == null) return;
        InariContactIntel.end(true);
        UAFSS_People.removeFromMarket(UAFSS_Ids.INARI);
        p.getStats().setLevel(Math.max(1, p.getStats().getLevel()));
        p.setPersonality(Personalities.STEADY);
        if ("partner".equals(kind)) {
            p.getStats().setSkillLevel(UAFSS_Ids.SKILL_SULTRY_FOX, 1);
            UAFSS_Util.setFlag("uafss_inari_noSalary", true);
        }
        UAFSS_Util.addOfficer(p, text);
        setState(kind);
    }

    public static void becomeCrew(TextPanelAPI text) {
        InariContactIntel.end(true);
        UAFSS_People.removeFromMarket(UAFSS_Ids.INARI);
        UAFSS_Util.addCrew(1, text);
        UAFSS_Util.setFlag("uafss_inari_isCrew", true);
        setState("crew");
    }

    // ------------------------------------------------------------------ captive choices (file 09 B)

    public static void releaseOnEntiaris(TextPanelAPI text) {
        ending("Fox between feral dogs", "dead",
                "Released on Entiaris, Inari did not get far. The local pirates remembered who had governed them.", text);
    }

    public static void releaseToNewAurora(TextPanelAPI text) {
        if (UAFSS_Util.flag("uafss_inari_everContact")) {
            UAFSS_Util.stamp("execution");
            UAFSS_Util.setInt("uafss_execution_days", 14 + new Random().nextInt(8));
            setState("gone");
            UAFSS_Util.setStr("uafss_inari_pendingEnding", "Defeated Fox");
        } else {
            ending("Defeated Fox", "gone", "Inari vanished into an obscure post deep in the UAF bureaucracy.", text);
        }
        UAFSS_People.removeFromMarket(UAFSS_Ids.INARI);
    }

    public static void releaseIndependent(TextPanelAPI text) {
        ending("Independent Fox", "gone",
                "A frigate with an independent crew burns for Vermilion. With Nia's help, Inari starts a life outside the UAF.", text);
        UAFSS_People.removeFromMarket(UAFSS_Ids.INARI);
    }

    public static void ransom(TextPanelAPI text) {
        Global.getSector().getPlayerFleet().getCargo().getCredits().add(300000);
        if (text != null) com.fs.starfarer.api.impl.campaign.rulecmd.AddRemoveCommodity.addCreditsGainText(300000, text);
        UAFSS_Util.stamp("execution");
        UAFSS_Util.setInt("uafss_execution_days", 14 + new Random().nextInt(8));
        UAFSS_Util.setStr("uafss_inari_pendingEnding", "Defeated Fox");
        setState("gone");
        UAFSS_People.removeFromMarket(UAFSS_Ids.INARI);
    }

    public static void mantle(TextPanelAPI text) {
        Global.getSector().getPlayerFleet().getCargo().addCommodity(UAFSS_Ids.C_MANTLE, 1);
        if (text != null) com.fs.starfarer.api.impl.campaign.rulecmd.AddRemoveCommodity.addCommodityGainText(UAFSS_Ids.C_MANTLE, 1, text);
        UAFSS_People.removeFromMarket(UAFSS_Ids.INARI);
        UAFSS_Util.setStr("uafss_inari_ending", "Fox Pelt Mantle");
        setState("dead");
    }

    /** 4A and 4B: permanent hostility, vengeance fleets, all UAF contacts lost. */
    public static void mantleConsequences(boolean toQueen, TextPanelAPI text) {
        Global.getSector().getPlayerFleet().getCargo().removeCommodity(UAFSS_Ids.C_MANTLE, 1);
        UAFSS_Util.setFlag("uafss_uafPermaHostile", true);
        Global.getSector().getPlayerFaction().setRelationship(UAFSS_Ids.UAF, -1f);
        for (com.fs.starfarer.api.campaign.comm.IntelInfoPlugin p :
                Global.getSector().getIntelManager().getIntel(com.fs.starfarer.api.impl.campaign.intel.contacts.ContactIntel.class)) {
            com.fs.starfarer.api.impl.campaign.intel.contacts.ContactIntel c = (com.fs.starfarer.api.impl.campaign.intel.contacts.ContactIntel) p;
            if (c.getPerson() != null && c.getPerson().getFaction() != null && UAFSS_Ids.UAF.equals(c.getPerson().getFaction().getId())) {
                c.loseContact(null);
            }
        }
        UAFSS_Util.stamp("vengeance");
        UAFSS_Util.setFlag("uafss_vengeancePending", true);
        if (toQueen) {
            UAFSS_Util.setFlag("uafss_queenAttackPending", true);
        } else {
            Global.getSector().getCharacterData().getMemoryWithoutUpdate().set("$kantaProtection", true);
            Global.getSector().getCharacterData().getMemoryWithoutUpdate().set("$everHadKantaProtection", true);
            if (text != null) UAFSS_Util.info(text, "You now have Kanta's protection.");
        }
        ending("Fox Pelt Mantle", "dead", toQueen
                ? "The mantle reached the Permaisuri. The Royal Guard is coming for you, and the UAF will never forgive this."
                : "Kanta accepted the tribute. The UAF will never forgive this.", text);
    }

    public static void sellShuttleValueReward(TextPanelAPI text) {
        FleetMemberAPI m = UAFSS_Util.findShuttle();
        int value = 0;
        if (m != null) {
            value = (int) (m.getBaseValue() * 0.5f);
            Global.getSector().getPlayerFleet().getFleetData().removeFleetMember(m);
            if (text != null) com.fs.starfarer.api.impl.campaign.rulecmd.AddRemoveCommodity.addFleetMemberLossText(m, text);
        }
        if (value > 0) {
            Global.getSector().getPlayerFleet().getCargo().getCredits().add(value);
            if (text != null) com.fs.starfarer.api.impl.campaign.rulecmd.AddRemoveCommodity.addCreditsGainText(value, text);
        }
    }

    /** Small helper because Vector2f math clutters the factory. */
    static final class Vector2fHelper {
        static void placeNear(SectorEntityToken fleet, SectorEntityToken near, float dist) {
            org.lwjgl.util.vector.Vector2f p = Misc.getPointAtRadius(near.getLocation(), near.getRadius() + dist);
            fleet.setLocation(p.x, p.y);
        }
    }
}
