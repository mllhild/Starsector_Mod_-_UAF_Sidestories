package uafss.inari;

import com.fs.starfarer.api.EveryFrameScript;
import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.*;
import com.fs.starfarer.api.campaign.econ.Industry;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.campaign.listeners.ColonyPlayerHostileActListener;
import com.fs.starfarer.api.campaign.listeners.EconomyTickListener;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.impl.campaign.ids.Factions;
import com.fs.starfarer.api.impl.campaign.ids.Submarkets;
import com.fs.starfarer.api.impl.campaign.ids.FleetTypes;
import com.fs.starfarer.api.impl.campaign.population.CoreImmigrationPluginImpl;
import com.fs.starfarer.api.impl.campaign.rulecmd.salvage.MarketCMD;
import com.fs.starfarer.api.util.IntervalUtil;
import com.fs.starfarer.api.util.Misc;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;
import uafss.quests.InariQuestIntel;
import uafss.world.HemFayette;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Runs once a day: Inari's whereabouts, story timers (cooldowns, delayed news and endings), Entiaris ownership,
 * debt collectors and the vengeance fleets of the Fox Pelt Mantle ending.
 */
public class InariManager implements EveryFrameScript {

    private final IntervalUtil daily = new IntervalUtil(0.9f, 1.1f);
    private final List<CampaignFleetAPI> vengeance = new ArrayList<>();

    public static InariManager get() {
        for (EveryFrameScript s : Global.getSector().getScripts()) {
            if (s instanceof InariManager) return (InariManager) s;
        }
        return null;
    }

    public static void ensure() {
        if (get() == null) Global.getSector().addScript(new InariManager());
    }

    @Override public boolean isDone() { return false; }
    @Override public boolean runWhilePaused() { return false; }

    @Override
    public void advance(float amount) {
        float days = Global.getSector().getClock().convertToDays(amount);
        daily.advance(days);
        if (!daily.intervalElapsed()) return;
        try {
            tick();
        } catch (Throwable t) {
            UAFSS_Util.log.error("UAFSS: daily tick failed", t);
        }
    }

    private void tick() {
        String s = InariStory.state();
        Random r = new Random();

        // ---------------- timers
        if ("downtrodden".equals(s) && UAFSS_Util.daysSince("spiral") >= UAFSS_Util.getInt("uafss_spiral_days")) {
            InariStory.setState("second_chance");
            InariStory.moveTo(InariStory.home());
        }
        if (("stockade".equals(s) || "stranded".equals(s))
                && UAFSS_Util.daysSince("chain1fail") >= UAFSS_Util.getInt("uafss_chain1fail_days")) {
            UAFSS_Util.setInt("uafss_inari_glimpse", 3);
            MarketAPI loc = Global.getSector().getEconomy().getMarket(UAFSS_Util.getStr("uafss_inari_failLoc", ""));
            if (loc == null) loc = UAFSS_Util.newAurora();
            UAFSS_Util.setFlag("uafss_inari_pinned", true);
            InariStory.setState("ruined");
            InariStory.moveTo(loc);
        }
        if ("vanished".equals(s)) {
            if (UAFSS_Util.daysSince("vanished") >= 60 && !UAFSS_Util.flag("uafss_nia_missingReady")) {
                UAFSS_Util.setFlag("uafss_nia_missingReady", true);
            }
            if (UAFSS_Util.daysSince("vanished") >= 365) {
                UAFSS_Util.setFlag("uafss_fox177013_news", true);
                InariStory.ending("Fox 177013", "dead",
                        "A UAF bar display: a former noblewoman of a fallen, indebted house was found dead of an overdose in a slum station bathroom.",
                        null);
            }
        }
        if ("gone".equals(s) && UAFSS_Util.hasStamp("execution")
                && UAFSS_Util.daysSince("execution") >= UAFSS_Util.getInt("uafss_execution_days")) {
            UAFSS_Util.clearStamp("execution");
            String name = UAFSS_Util.getStr("uafss_inari_pendingEnding", "Defeated Fox");
            InariStory.ending(name, "dead",
                    "New Aurora: the former governor of Entiaris was executed for high treason, convicted of selling the colony to a spacer captain.",
                    null);
        }

        // ---------------- administrator: stays a contact where she governs; dismissed, she leaves for Vermilion
        if ("admin".equals(s)) {
            if (!InariStory.isPlayerAdmin()) InariStory.dismissedAsAdmin();
            else {
                InariStory.syncAdminContact();
                // her administrator skill scales with Connections: re-apply when they changed
                int conn = Connections.get();
                if (conn != UAFSS_Util.getInt("uafss_inari_connApplied")) {
                    UAFSS_Util.setInt("uafss_inari_connApplied", conn);
                    MarketAPI am = InariStory.adminMarket();
                    if (am != null) am.reapplyConditions();
                }
            }
        }
        // ---------------- officer or partner: dismissed from the roster in the fleet screen (issue 25)
        if (("officer".equals(s) || "partner".equals(s)) && Global.getSector().getPlayerFleet() != null
                && UAFSS_Util.inari() != null
                && Global.getSector().getPlayerFleet().getFleetData().getOfficerData(UAFSS_Util.inari()) == null) {
            InariStory.dismissedAsOfficer(s);
            s = InariStory.state();
        }

        // ---------------- the LaFayette mansion: follow-up visit request 20 days after the purchase
        if (UAFSS_Util.flag("uafss_mansion_bought") && !UAFSS_Util.flag("uafss_mansion_followupReady")
                && !UAFSS_Util.flag("uafss_mansion_followupDone") && UAFSS_Util.daysSince("mansionBought") >= 20) {
            UAFSS_Util.setFlag("uafss_mansion_followupReady", true);
            if ("officer".equals(s) || "partner".equals(s)) {
                fleetconv.FleetConversations.requestAttention();
                Global.getSector().getCampaignUI().addMessage("Inari asked for a word (intel screen, Fleet tab, Officers).", Misc.getHighlightColor());
            }
        }

        // ---------------- governor: Entiaris calmed down (no recent unrest, no rebellion)
        if ("governor".equals(s) && !UAFSS_Util.flag("uafss_ent_stabilized") && !UAFSS_Util.flag("uafss_ent_stablePending")
                && UAFSS_Util.daysSince("governor") >= 30 && InariStory.entiarisCalm()) {
            UAFSS_Util.setFlag("uafss_ent_stablePending", true);
            InariStory.news("Entiaris", "Entiaris has gone quiet: no unrest, no rebellion. Governor LaFayette would like a word.",
                    UAFSS_Util.entiaris() != null ? UAFSS_Util.entiaris().getPrimaryEntity() : null);
        }

        // ---------------- whereabouts
        refreshPlacement();
        // At the start of her story she is always on New Aurora; only the ruined Inari drifts from bar to bar.
        if (("ruined".equals(s) && !UAFSS_Util.flag("uafss_inari_pinned"))
                && (UAFSS_Util.daysSince("moved") < 0 || UAFSS_Util.daysSince("moved") > 25 + r.nextInt(15))) {
            MarketAPI here = InariStory.currentMarket();
            MarketAPI player = Global.getSector().getCampaignUI().getCurrentInteractionDialog() != null
                    ? Global.getSector().getCampaignUI().getCurrentInteractionDialog().getInteractionTarget().getMarket() : null;
            if (player == null || player != here) {
                InariStory.moveTo(InariStory.pickBar(here));
                UAFSS_Util.stamp("moved");
            }
        }

        // ---------------- Entiaris
        MarketAPI ent = UAFSS_Util.entiaris();
        if (ent != null) {
            String last = UAFSS_Util.getStr("uafss_entiaris_owner", null);
            String now = ent.getFactionId();
            if (last == null) {
                UAFSS_Util.setStr("uafss_entiaris_owner", now);
            } else if (!last.equals(now)) {
                UAFSS_Util.setStr("uafss_entiaris_owner", now);
                InariStory.onEntiarisOwnerChanged(last, now);
            }
            InariQuestIntel strike = InariQuestIntel.get("strike");
            if (strike != null && InariQuestIntel.ACTIVE.equals(strike.status) && !UAFSS_Util.isNex()) {
                Industry station = Misc.getStationIndustry(ent);
                boolean stationDown = station == null || station.isDisrupted() || UAFSS_Util.flag("uafss_strike_stationDown");
                if (stationDown) UAFSS_Util.setFlag("uafss_strike_stationDown", true);
                if (stationDown && UAFSS_Util.flag("uafss_strike_raided") && !UAFSS_Ids.UAF.equals(ent.getFactionId())) {
                    UAFSS_Util.transferMarket(ent, UAFSS_Ids.UAF);
                    InariStory.news("Entiaris", "With its station broken and its spaceport raided, Entiaris surrenders to the UAF task force that follows you in.");
                }
            }
            if ("governor".equals(s) && ent.getAdmin() != UAFSS_Util.inari() && UAFSS_Ids.UAF.equals(ent.getFactionId())) {
                ent.setAdmin(UAFSS_Util.inari());
            }
        }

        // ---------------- 2C ambush
        InariQuestIntel q2c = InariQuestIntel.get("2C");
        CampaignFleetAPI pf = Global.getSector().getPlayerFleet();
        if (q2c != null && InariQuestIntel.ACTIVE.equals(q2c.status) && !Boolean.TRUE.equals(q2c.data.get("ambushed"))
                && pf != null && pf.getStarSystem() != null && q2c.destMarket() != null
                && pf.getContainingLocation() == q2c.destMarket().getContainingLocation()) {
            q2c.data.put("ambushed", true);
            SectorEntityToken jp = pf.getStarSystem().getJumpPoints().isEmpty() ? q2c.destEntity() : pf.getStarSystem().getJumpPoints().get(0);
            CampaignFleetAPI f = InariStory.spawnNear(jp, Factions.MERCENARY, FleetTypes.MERC_PRIVATEER, "Hired Ambushers", 90, 0, "2C");
            f.clearAssignments();
            f.addAssignment(FleetAssignment.INTERCEPT, pf, 20f, "intercepting your convoy");
            f.addAssignment(FleetAssignment.GO_TO_LOCATION_AND_DESPAWN, jp, 100f);
            InariStory.news("Ledger of Rivals", "A mercenary fleet drops out of the jump-point, burning straight for your convoy.");
        }

        // ---------------- raiders after her deliveries (more Connections, more often and stronger)
        for (InariQuestIntel q : InariQuestIntel.active()) {
            if (!InariStory.isJob(q) || !InariQuestIntel.ACTIVE.equals(q.status) || q.awaitingPickup()) continue;
            Object fp = q.data.get("raidFP");
            if (!(fp instanceof Float) || Boolean.TRUE.equals(q.data.get("raided"))) continue;
            if (pf == null || pf.getStarSystem() == null || q.destMarket() == null
                    || pf.getContainingLocation() != q.destMarket().getContainingLocation()) continue;
            q.data.put("raided", true);
            SectorEntityToken jp = pf.getStarSystem().getJumpPoints().isEmpty() ? q.destEntity() : pf.getStarSystem().getJumpPoints().get(0);
            boolean big = (Float) fp >= 90f;
            CampaignFleetAPI f = InariStory.spawnNear(jp, Factions.PIRATES, big ? FleetTypes.PATROL_MEDIUM : FleetTypes.PATROL_SMALL,
                    "Convoy Raiders", (Float) fp, 0, "raid_" + q.questId);
            f.clearAssignments();
            f.addAssignment(FleetAssignment.INTERCEPT, pf, 20f, "going after Inari's cargo");
            f.addAssignment(FleetAssignment.GO_TO_LOCATION_AND_DESPAWN, jp, 100f);
            InariStory.news(q.title, "Word of Inari's cargo got around. A raider fleet is closing in on you near " + InariStory.where(jp) + ".", jp);
        }

        // ---------------- the LaFayette mansion on New Aurora is demolished in cycle 212
        if (!UAFSS_Util.flag("uafss_mansion_bought") && !UAFSS_Util.flag("uafss_mansion_gone")
                && Global.getSector().getClock().getCycle() >= Connections.MANSION_DEMOLITION_CYCLE) {
            UAFSS_Util.setFlag("uafss_mansion_gone", true);
            InariStory.news("New Aurora", "The old LaFayette mansion on New Aurora was demolished to make room for a shipyard clique's offices.",
                    UAFSS_Util.newAurora() != null ? UAFSS_Util.newAurora().getPrimaryEntity() : null);
        }

        // ---------------- shuttle found out (missing choice 2.4)
        if (UAFSS_Util.flag("uafss_inari_shuttleHidden") && UAFSS_Util.getInt("uafss_inari_jobsDone") >= 3
                && !UAFSS_Util.flag("uafss_inari_shuttleConfrontDone")) {
            UAFSS_Util.setFlag("uafss_inari_shuttleConfront", true);
        }

        // ---------------- debt collectors (Hem Fayette route B)
        if (UAFSS_Util.flag("uafss_hf_debt") && pf != null && pf.getStarSystem() != null && !pf.isInHyperspaceTransition()) {
            if (UAFSS_Util.daysSince("debtFleet") < 0 || UAFSS_Util.daysSince("debtFleet") > 30 + r.nextInt(15)) {
                UAFSS_Util.stamp("debtFleet");
                SectorEntityToken jp = pf.getStarSystem().getJumpPoints().isEmpty() ? pf : pf.getStarSystem().getJumpPoints().get(0);
                CampaignFleetAPI f = InariStory.spawnNear(jp, Factions.MERCENARY, FleetTypes.MERC_BOUNTY_HUNTER,
                        "LaFayette Creditors' Collectors", 80 + 10 * UAFSS_Util.getInt("uafss_hf_debtKills"), 0, "debt");
                f.clearAssignments();
                f.addAssignment(FleetAssignment.INTERCEPT, pf, 30f, "collecting a debt");
                f.addAssignment(FleetAssignment.GO_TO_LOCATION_AND_DESPAWN, jp, 100f);
                f.addEventListener(new DebtFleetListener());
                f.getMemoryWithoutUpdate().set("$uafss_debtCollector", true);
                f.setCommander(UAFSS_Util.person(UAFSS_Ids.CREDITOR_ENVOY));
                InariStory.news("House LaFayette's creditors", "Collectors hired by House LaFayette's old creditors are hunting you.");
            }
        }

        // ---------------- vengeance fleets (Fox Pelt Mantle)
        if (UAFSS_Util.flag("uafss_uafPermaHostile")) {
            if (Global.getSector().getPlayerFaction().getRelationship(UAFSS_Ids.UAF) > -1f) {
                Global.getSector().getPlayerFaction().setRelationship(UAFSS_Ids.UAF, -1f);
            }
        }
        if (UAFSS_Util.flag("uafss_vengeancePending") && UAFSS_Util.daysSince("vengeance") >= 7) {
            UAFSS_Util.setFlag("uafss_vengeancePending", false);
            launchVengeance();
        }
        checkVengeanceArrivals();
    }

    /** Puts Inari where her state says she is. */
    public static void refreshPlacement() {
        String s = InariStory.state();
        MarketAPI current = InariStory.currentMarket();
        switch (s) {
            case "governor": case "prisoner": case "captive": {
                MarketAPI ent = UAFSS_Util.entiaris();
                if (ent != null && current != ent) InariStory.moveTo(ent);
                break;
            }
            case "unmet": case "second_chance": case "contact": case "bar1": case "second_chance_job": case "downtrodden":
                if (current == null) InariStory.moveTo(InariStory.home());
                break;
            case "ruined": case "breakdown":
                if (current == null) InariStory.moveTo(InariStory.pickBar(null));
                break;
            default:
                break;
        }
    }

    private void launchVengeance() {
        MarketAPI na = UAFSS_Util.newAurora();
        if (na == null) return;
        for (MarketAPI m : Misc.getPlayerMarkets(false)) {
            CampaignFleetAPI f = UAFSS_Util.makeFleet(UAFSS_Ids.UAF, FleetTypes.TASK_FORCE, "Royal Vengeance Fleet", 200, 0, na, 1f);
            if (f == null) continue;
            m.getContainingLocation().addEntity(f);
            SectorEntityToken from = m.getStarSystem() != null && !m.getStarSystem().getJumpPoints().isEmpty()
                    ? m.getStarSystem().getJumpPoints().get(0) : m.getPrimaryEntity();
            f.setLocation(from.getLocation().x, from.getLocation().y);
            f.getMemoryWithoutUpdate().set(com.fs.starfarer.api.impl.campaign.ids.MemFlags.MEMORY_KEY_MAKE_HOSTILE, true);
            f.getMemoryWithoutUpdate().set(com.fs.starfarer.api.impl.campaign.ids.MemFlags.MEMORY_KEY_MAKE_AGGRESSIVE, true);
            f.getMemoryWithoutUpdate().set("$uafss_vengeanceTarget", m.getId());
            f.addAssignment(FleetAssignment.ATTACK_LOCATION, m.getPrimaryEntity(), 60f, "bombarding " + m.getName());
            f.addAssignment(FleetAssignment.GO_TO_LOCATION_AND_DESPAWN, from, 100f);
            vengeance.add(f);
        }
        if (UAFSS_Util.flag("uafss_queenAttackPending")) {
            UAFSS_Util.setFlag("uafss_queenAttackPending", false);
            spawnQueenFleet();
        }
        InariStory.news("United Aurora Federation", "UAF vengeance fleets are on their way to every one of your colonies.");
    }

    private void spawnQueenFleet() {
        CampaignFleetAPI pf = Global.getSector().getPlayerFleet();
        MarketAPI na = UAFSS_Util.newAurora();
        if (pf == null || na == null) return;
        CampaignFleetAPI f = UAFSS_Util.makeFleet(UAFSS_Ids.UAF, FleetTypes.TASK_FORCE, "Royal Guard", 250, 0, na, 1f);
        if (f == null) return;
        String variant = null;
        for (String v : Global.getSettings().getAllVariantIds()) {
            if (v.startsWith(UAFSS_Ids.UAF_QUEEN_FLAGSHIP_VARIANT)) { variant = v; break; }
        }
        PersonAPI queen = UAFSS_Util.person(UAFSS_Ids.UAF_QUEEN);
        if (variant != null) {
            com.fs.starfarer.api.fleet.FleetMemberAPI flag = f.getFleetData().addFleetMember(variant);
            if (flag != null) {
                f.getFleetData().setFlagship(flag);
                if (queen != null) {
                    // she fights as a level 1 captain (missing choice 2.12)
                    flag.setCaptain(queen);
                    f.setCommander(queen);
                }
            }
        }
        f.getFleetData().sort();
        LocationAPI loc = pf.getContainingLocation();
        loc.addEntity(f);
        SectorEntityToken from = pf.getStarSystem() != null && !pf.getStarSystem().getJumpPoints().isEmpty()
                ? pf.getStarSystem().getJumpPoints().get(0) : pf;
        f.setLocation(from.getLocation().x + 300, from.getLocation().y + 300);
        UAFSS_Util.makeHostileQuestFleet(f, "uafss_queen");
        f.addAssignment(FleetAssignment.INTERCEPT, pf, 60f, "hunting you");
        f.addAssignment(FleetAssignment.GO_TO_LOCATION_AND_DESPAWN, na.getPrimaryEntity(), 200f);
    }

    private void checkVengeanceArrivals() {
        for (CampaignFleetAPI f : new ArrayList<>(vengeance)) {
            if (f == null || !f.isAlive()) { vengeance.remove(f); continue; }
            String id = f.getMemoryWithoutUpdate().getString("$uafss_vengeanceTarget");
            MarketAPI m = id == null ? null : Global.getSector().getEconomy().getMarket(id);
            if (m == null || !m.isPlayerOwned()) { vengeance.remove(f); continue; }
            if (f.getContainingLocation() == m.getContainingLocation()
                    && Misc.getDistance(f.getLocation(), m.getPrimaryEntity().getLocation()) < 400f
                    && f.getFleetPoints() > 60) {
                // saturation bombardment
                if (m.getSize() <= 3) {
                    com.fs.starfarer.api.impl.campaign.intel.deciv.DecivTracker.decivilize(m, false, true);
                } else {
                    CoreImmigrationPluginImpl.reduceMarketSize(m);
                }
                InariStory.news("Saturation bombardment", "A UAF vengeance fleet saturation-bombarded " + m.getName() + ".");
                vengeance.remove(f);
                f.clearAssignments();
                f.addAssignment(FleetAssignment.GO_TO_LOCATION_AND_DESPAWN, m.getPrimaryEntity(), 30f);
            }
        }
    }

    // ------------------------------------------------------------------ listeners (transient, re-added on load)

    public static class DebtFleetListener implements com.fs.starfarer.api.campaign.listeners.FleetEventListener {
        @Override
        public void reportFleetDespawnedToListener(CampaignFleetAPI fleet, CampaignEventListener.FleetDespawnReason reason, Object param) {
            if (reason != CampaignEventListener.FleetDespawnReason.DESTROYED_BY_BATTLE) return;
            int kills = UAFSS_Util.addInt("uafss_hf_debtKills", 1);
            if (kills >= 3 && UAFSS_Util.flag("uafss_hf_debt")) {
                UAFSS_Util.setFlag("uafss_hf_debt", false);
                UAFSS_Util.setFlag("uafss_hf_debtWrittenOff", true);
                InariStory.news("House LaFayette's creditors", "After losing three collection fleets, the creditors write the LaFayette debt off.");
            }
        }

        @Override
        public void reportBattleOccurred(CampaignFleetAPI fleet, CampaignFleetAPI primaryWinner, BattleAPI battle) {}
    }

    public static class Listener extends BaseCampaignEventListener implements ColonyPlayerHostileActListener, EconomyTickListener {
        public Listener() { super(false); }

        /** The brass nameplate is a keepsake: anything but storage hands it straight back. */
        @Override
        public void reportPlayerMarketTransaction(com.fs.starfarer.api.campaign.PlayerMarketTransaction t) {
            if (t == null || t.getSubmarket() == null || t.getSold() == null) return;
            if (Submarkets.SUBMARKET_STORAGE.equals(t.getSubmarket().getSpecId())) return;
            float n = t.getSold().getCommodityQuantity(UAFSS_Ids.C_NAMEPLATE);
            if (n <= 0) return;
            t.getSubmarket().getCargo().removeCommodity(UAFSS_Ids.C_NAMEPLATE, n);
            Global.getSector().getPlayerFleet().getCargo().addCommodity(UAFSS_Ids.C_NAMEPLATE, n);
            Global.getSector().getCampaignUI().addMessage("The merchant pushes the brass nameplate back across the counter. Nobody here will buy a LaFayette crest.",
                    Misc.getHighlightColor());
        }

        @Override
        public void reportPlayerOpenedMarket(MarketAPI market) {
            if ("returned".equals(UAFSS_Util.getStr("uafss_inari_shuttle", "")) && InariStory.isInBarAt(market)) {
                Global.getSector().getCampaignUI().addMessage("The UAFS Wisteria sits in a private berth, freshly painted. Inari must be in the bar.",
                        Misc.getHighlightColor());
            }
        }

        @Override
        public void reportBattleOccurred(CampaignFleetAPI primaryWinner, BattleAPI battle) {
            if (!battle.isPlayerInvolved()) return;
            InariQuestIntel strike = InariQuestIntel.get("strike");
            MarketAPI ent = UAFSS_Util.entiaris();
            if (strike == null || ent == null) return;
            if (Global.getSector().getPlayerFleet().getContainingLocation() != ent.getContainingLocation()) return;
            for (CampaignFleetAPI f : battle.getNonPlayerSideSnapshot()) {
                if (Factions.PIRATES.equals(f.getFaction().getId()) || ent.getFactionId().equals(f.getFaction().getId())) {
                    UAFSS_Util.setFlag("uafss_strike_fought", true);
                    if (f.isStationMode() && battle.isOnPlayerSide(primaryWinner)) {
                        UAFSS_Util.setFlag("uafss_strike_stationDown", true);
                    }
                }
            }
        }

        private void raided(MarketAPI market) {
            if (market == UAFSS_Util.entiaris() && InariQuestIntel.get("strike") != null) {
                UAFSS_Util.setFlag("uafss_strike_raided", true);
                UAFSS_Util.setFlag("uafss_strike_fought", true);
            }
        }

        @Override
        public void reportRaidForValuablesFinishedBeforeCargoShown(InteractionDialogAPI dialog, MarketAPI market, MarketCMD.TempData actionData, CargoAPI cargo) { raided(market); }
        @Override
        public void reportRaidToDisruptFinished(InteractionDialogAPI dialog, MarketAPI market, MarketCMD.TempData actionData, Industry industry) { raided(market); }
        @Override
        public void reportTacticalBombardmentFinished(InteractionDialogAPI dialog, MarketAPI market, MarketCMD.TempData actionData) { raided(market); }
        @Override
        public void reportSaturationBombardmentFinished(InteractionDialogAPI dialog, MarketAPI market, MarketCMD.TempData actionData) { raided(market); }

        @Override
        public void reportEconomyTick(int iterIndex) {}

        @Override
        public void reportEconomyMonthEnd() {
            PersonAPI inari = UAFSS_Util.inari();
            if (inari == null) return;
            int refund = 0;
            String reason = null;
            if ("partner".equals(InariStory.state())) {
                refund = (int) Misc.getOfficerSalary(inari, false);
                reason = "Inari waives her officer's pay";
            } else if ("admin".equals(InariStory.state())) {
                MarketAPI hf = HemFayette.get() != null ? HemFayette.get().getMarket() : null;
                if (hf != null && hf.getAdmin() == inari) {
                    refund = (int) (Misc.getAdminSalary(inari) * 0.5f);
                    reason = "Inari takes half pay while she runs Hem Fayette";
                }
            }
            if (refund > 0) {
                Global.getSector().getPlayerFleet().getCargo().getCredits().add(refund);
                Global.getSector().getCampaignUI().addMessage(reason + ": " + Misc.getDGSCredits(refund) + " returned.",
                        Misc.getPositiveHighlightColor());
            }
        }
    }
}
