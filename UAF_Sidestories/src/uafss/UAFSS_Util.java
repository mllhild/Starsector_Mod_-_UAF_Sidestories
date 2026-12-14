package uafss;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.*;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.campaign.rules.MemoryAPI;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.fleet.FleetMemberAPI;
import com.fs.starfarer.api.fleet.FleetMemberType;
import com.fs.starfarer.api.impl.campaign.CoreReputationPlugin;
import com.fs.starfarer.api.impl.campaign.DerelictShipEntityPlugin;
import com.fs.starfarer.api.impl.campaign.fleets.FleetFactoryV3;
import com.fs.starfarer.api.impl.campaign.fleets.FleetParamsV3;
import com.fs.starfarer.api.impl.campaign.ids.*;
import com.fs.starfarer.api.impl.campaign.procgen.themes.BaseThemeGenerator;
import com.fs.starfarer.api.impl.campaign.procgen.themes.SalvageSpecialAssigner;
import com.fs.starfarer.api.impl.campaign.rulecmd.salvage.special.ShipRecoverySpecial;
import com.fs.starfarer.api.util.Misc;
import org.apache.log4j.Logger;
import org.lwjgl.util.vector.Vector2f;

import java.awt.Color;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/** Small helpers shared by every part of the mod. */
public final class UAFSS_Util {
    private UAFSS_Util() {}

    public static final Logger log = Global.getLogger(UAFSS_Util.class);

    // ------------------------------------------------------------------ memory

    public static MemoryAPI mem() {
        return Global.getSector().getMemoryWithoutUpdate();
    }

    private static String k(String key) {
        return key.startsWith("$") ? key : "$" + key;
    }

    public static String getStr(String key, String def) {
        Object o = mem().get(k(key));
        return o == null ? def : o.toString();
    }

    public static void setStr(String key, String value) {
        mem().set(k(key), value);
    }

    public static int getInt(String key) {
        Object o = mem().get(k(key));
        if (o instanceof Number) return ((Number) o).intValue();
        if (o instanceof String) {
            try { return (int) Float.parseFloat((String) o); } catch (NumberFormatException e) { return 0; }
        }
        return 0;
    }

    public static void setInt(String key, int value) {
        mem().set(k(key), value);
    }

    public static int addInt(String key, int delta) {
        int v = getInt(key) + delta;
        setInt(key, v);
        return v;
    }

    public static boolean flag(String key) {
        return mem().getBoolean(k(key));
    }

    public static void setFlag(String key, boolean value) {
        if (value) mem().set(k(key), true);
        else mem().unset(k(key));
    }

    public static void setFlag(String key, float days) {
        mem().set(k(key), true, days);
    }

    /** Stores the current timestamp under $uafss_t_[name]. */
    public static void stamp(String name) {
        mem().set("$uafss_t_" + name, Global.getSector().getClock().getTimestamp());
    }

    public static boolean hasStamp(String name) {
        return mem().contains("$uafss_t_" + name);
    }

    public static void clearStamp(String name) {
        mem().unset("$uafss_t_" + name);
    }

    /** Days since stamp(name), or -1 if never stamped. */
    public static float daysSince(String name) {
        Object o = mem().get("$uafss_t_" + name);
        if (!(o instanceof Long)) return -1;
        return Global.getSector().getClock().getElapsedDaysSince((Long) o);
    }

    // ------------------------------------------------------------------ lookups

    public static MarketAPI findMarket(String... keys) {
        if (keys == null) return null;
        for (String key : keys) {
            if (key == null) continue;
            MarketAPI m = Global.getSector().getEconomy().getMarket(key);
            if (m != null) return m;
            SectorEntityToken e = Global.getSector().getEntityById(key);
            if (e != null && e.getMarket() != null && !e.getMarket().isPlanetConditionMarketOnly()) return e.getMarket();
        }
        return null;
    }

    public static MarketAPI entiaris() {
        return findMarket(UAFSS_Ids.UAF_ENTIARIS_MARKET);
    }

    public static MarketAPI newAurora() {
        return findMarket(UAFSS_Ids.UAF_NEW_AURORA_MARKET);
    }

    public static PersonAPI person(String id) {
        if (Global.getSector().getImportantPeople().getData(id) == null) return null;
        return Global.getSector().getImportantPeople().getPerson(id);
    }

    public static PersonAPI inari() {
        return person(UAFSS_Ids.INARI);
    }

    public static boolean isNex() {
        return Global.getSettings().getModManager().isModEnabled("nexerelin");
    }

    public static boolean hasUafCommission() {
        return UAFSS_Ids.UAF.equals(Misc.getCommissionFactionId());
    }

    public static String commissionFaction() {
        return Misc.getCommissionFactionId();
    }

    public static String sprite(String key) {
        return Global.getSettings().getSpriteName(UAFSS_Ids.GFX, key);
    }

    // ------------------------------------------------------------------ reputation

    /**
     * Adjusts the player's relationship with a person by delta points (-100..100 scale).
     * Inari's gains are reduced by 30% after the salvage claim (design: repPenalty).
     */
    public static void adjustPersonRel(PersonAPI person, float points, TextPanelAPI text) {
        if (person == null || points == 0) return;
        if (UAFSS_Ids.INARI.equals(person.getId()) && points > 0 && flag("uafss_inari_repPenalty")) {
            points *= 0.7f;
        }
        CoreReputationPlugin.CustomRepImpact impact = new CoreReputationPlugin.CustomRepImpact();
        impact.delta = points / 100f;
        Global.getSector().adjustPlayerReputation(
                new CoreReputationPlugin.RepActionEnvelope(CoreReputationPlugin.RepActions.CUSTOM, impact, null, text, true),
                person);
    }

    public static void adjustFactionRep(String factionId, float points, TextPanelAPI text) {
        if (Global.getSector().getFaction(factionId) == null || points == 0) return;
        CoreReputationPlugin.CustomRepImpact impact = new CoreReputationPlugin.CustomRepImpact();
        impact.delta = points / 100f;
        Global.getSector().adjustPlayerReputation(
                new CoreReputationPlugin.RepActionEnvelope(CoreReputationPlugin.RepActions.CUSTOM, impact, null, text, true),
                factionId);
    }

    public static float rel(PersonAPI person) {
        if (person == null) return 0;
        return person.getRelToPlayer().getRel() * 100f;
    }

    public static float factionRel(String factionId) {
        if (Global.getSector().getFaction(factionId) == null) return 0;
        return Global.getSector().getPlayerFaction().getRelationship(factionId) * 100f;
    }

    // ------------------------------------------------------------------ fleet checks

    public static CampaignFleetAPI pf() {
        return Global.getSector().getPlayerFleet();
    }

    public static boolean playerHasShuttle() {
        return findShuttle() != null;
    }

    public static FleetMemberAPI findShuttle() {
        if (pf() == null) return null;
        for (FleetMemberAPI m : pf().getFleetData().getMembersListCopy()) {
            if (m.getHullSpec() == null) continue;
            String base = m.getHullSpec().getBaseHullId();
            if ((UAFSS_Ids.UAF_SHUTTLE_HULL.equals(base) || UAFSS_Ids.UAF_SHUTTLE_HULL.equals(m.getHullId()))
                    && UAFSS_Ids.UAF_SHUTTLE_NAME.equals(m.getShipName())) {
                return m;
            }
        }
        return null;
    }

    public static boolean fleetHasCivilianCargo() {
        if (pf() == null) return false;
        for (FleetMemberAPI m : pf().getFleetData().getMembersListCopy()) {
            if (m.isMothballed()) continue;
            if (m.getHullSpec().getHints().contains(com.fs.starfarer.api.combat.ShipHullSpecAPI.ShipTypeHints.FREIGHTER)
                    || (m.isCivilian() && m.getCargoCapacity() >= 100)) {
                return true;
            }
        }
        return false;
    }

    public static float playerFleetPoints() {
        return pf() == null ? 0 : pf().getFleetPoints();
    }

    /** "Small, fast fleet" for smuggling offers. */
    public static boolean fleetIsSmall() {
        if (pf() == null) return false;
        return pf().getFleetData().getNumMembers() <= 6 && pf().getFleetPoints() <= 60;
    }

    /** A fleet that can take on a bounty. */
    public static boolean fleetIsCombatCapable() {
        if (pf() == null) return false;
        float combat = 0;
        for (FleetMemberAPI m : pf().getFleetData().getMembersListCopy()) {
            if (!m.isCivilian() && !m.isMothballed()) combat += m.getFleetPointCost();
        }
        return combat >= 40;
    }

    public static float cargoCapacity() {
        return pf() == null ? 0 : pf().getCargo().getMaxCapacity();
    }

    public static boolean playerHasFreeColony() {
        for (MarketAPI m : Misc.getPlayerMarkets(false)) {
            if (m.getAdmin() == null || m.getAdmin().isPlayer() || m.getAdmin().isDefault()) return true;
        }
        return false;
    }

    // ------------------------------------------------------------------ recruitment helpers

    public static void addOfficer(PersonAPI person, TextPanelAPI text) {
        if (pf() == null || person == null) return;
        person.setFaction(Factions.PLAYER);
        person.setPostId(Ranks.POST_OFFICER);
        pf().getFleetData().addOfficer(person);
        if (text != null) {
            text.setFontSmallInsignia();
            text.addPara(person.getNameString() + " joined your fleet as an officer.", Misc.getPositiveHighlightColor());
            text.setFontInsignia();
        }
    }

    public static void addAdmin(PersonAPI person, TextPanelAPI text) {
        if (person == null) return;
        person.setFaction(Factions.PLAYER);
        person.setPostId(Ranks.POST_ADMINISTRATOR);
        if (Global.getSector().getCharacterData().getAdmins() != null) {
            for (com.fs.starfarer.api.characters.AdminData a : Global.getSector().getCharacterData().getAdmins()) {
                if (a.getPerson() == person) return;
            }
        }
        Global.getSector().getCharacterData().addAdmin(person);
        if (text != null) {
            text.setFontSmallInsignia();
            text.addPara(person.getNameString() + " is now available as a colony administrator.", Misc.getPositiveHighlightColor());
            text.setFontInsignia();
        }
    }

    public static void removeFromPlayerService(PersonAPI person) {
        if (person == null) return;
        if (pf() != null) {
            if (pf().getFleetData().getOfficerData(person) != null) {
                for (FleetMemberAPI m : pf().getFleetData().getMembersListCopy()) {
                    if (m.getCaptain() == person) m.setCaptain(null);
                }
                pf().getFleetData().removeOfficer(person);
            }
        }
        Global.getSector().getCharacterData().removeAdmin(person);
        for (MarketAPI m : Global.getSector().getEconomy().getMarketsCopy()) {
            if (m.getAdmin() == person) {
                if (m.isPlayerOwned()) m.setAdmin(Global.getSector().getPlayerPerson());
                else m.setAdmin(null);
            }
        }
    }

    public static void addCrew(int count, TextPanelAPI text) {
        if (pf() == null) return;
        pf().getCargo().addCrew(count);
        if (text != null) com.fs.starfarer.api.impl.campaign.rulecmd.AddRemoveCommodity.addCommodityGainText(Commodities.CREW, count, text);
    }

    // ------------------------------------------------------------------ world helpers

    /** Drops a recoverable derelict of the given variant next to an entity. */
    public static SectorEntityToken spawnDerelict(SectorEntityToken near, String variantId, String shipName) {
        DerelictShipEntityPlugin.DerelictShipData params = new DerelictShipEntityPlugin.DerelictShipData(
                new ShipRecoverySpecial.PerShipData(variantId, ShipRecoverySpecial.ShipCondition.GOOD, 0f), false);
        params.ship.shipName = shipName;
        params.ship.nameAlwaysKnown = true;
        params.durationDays = 999999f;
        SectorEntityToken ship = BaseThemeGenerator.addSalvageEntity(near.getContainingLocation(), Entities.WRECK, Factions.NEUTRAL, params);
        ship.setDiscoverable(true);
        ship.setCircularOrbit(near, (float) Math.random() * 360f, near.getRadius() + 120f, 60f);
        SalvageSpecialAssigner.ShipRecoverySpecialCreator creator =
                new SalvageSpecialAssigner.ShipRecoverySpecialCreator(null, 0, 0, false, null, null);
        Misc.setSalvageSpecial(ship, creator.createSpecial(ship, null));
        return ship;
    }

    public static SectorEntityToken spawnCargoPods(SectorEntityToken near, CargoAPI cargo) {
        Vector2f loc = Misc.getPointAtRadius(near.getLocation(), near.getRadius() + 150f);
        CustomCampaignEntityAPI pods = Misc.addCargoPods(near.getContainingLocation(), loc);
        pods.getCargo().addAll(cargo);
        pods.setCircularOrbit(near, Misc.getAngleInDegrees(near.getLocation(), loc), near.getRadius() + 150f, 80f);
        // keep them around: the station is a junkyard now
        pods.getMemoryWithoutUpdate().set("$stabilized", true);
        com.fs.starfarer.api.impl.campaign.CargoPodsEntityPlugin plugin =
                (com.fs.starfarer.api.impl.campaign.CargoPodsEntityPlugin) pods.getCustomPlugin();
        if (plugin != null) plugin.setExtraDays(999999f);
        return pods;
    }

    /** Creates a fleet with a fixed set of params; caller places it. */
    public static CampaignFleetAPI makeFleet(String factionId, String fleetType, String name, float combatPts, float freighterPts,
                                             MarketAPI source, float qualityOverride) {
        Vector2f hyper = source != null ? source.getLocationInHyperspace() : new Vector2f();
        FleetParamsV3 params = new FleetParamsV3(source, hyper, factionId, qualityOverride, fleetType,
                combatPts, freighterPts, 0f, 0f, 0f, 0f, 0f);
        params.ignoreMarketFleetSizeMult = true;
        params.maxShipSize = 4;
        CampaignFleetAPI fleet = FleetFactoryV3.createFleet(params);
        if (fleet == null) return null;
        if (name != null) fleet.setName(name);
        fleet.setNoFactionInName(true);
        return fleet;
    }

    public static void makeHostileQuestFleet(CampaignFleetAPI fleet, String reason) {
        MemoryAPI m = fleet.getMemoryWithoutUpdate();
        m.set(MemFlags.MEMORY_KEY_MAKE_HOSTILE, true);
        m.set(MemFlags.MEMORY_KEY_MAKE_AGGRESSIVE, true);
        m.set(MemFlags.MEMORY_KEY_NO_REP_IMPACT, true);
        m.set(MemFlags.MEMORY_KEY_LOW_REP_IMPACT, true);
        m.set(MemFlags.FLEET_IGNORES_OTHER_FLEETS, true);
        m.set(MemFlags.MEMORY_KEY_MISSION_IMPORTANT, true);
        Misc.makeImportant(fleet, reason);
    }

    // ------------------------------------------------------------------ market ownership

    /**
     * Hands a market to another faction. Uses Nexerelin's SectorManager.transferMarket when Nexerelin is
     * enabled, otherwise a minimal vanilla transfer.
     */
    public static void transferMarket(MarketAPI market, String newFactionId) {
        if (market == null) return;
        String old = market.getFactionId();
        if (isNex()) {
            try {
                Class<?> sm = Global.getSettings().getScriptClassLoader().loadClass("exerelin.campaign.SectorManager");
                for (Method method : sm.getMethods()) {
                    if (!method.getName().equals("transferMarket")) continue;
                    Class<?>[] p = method.getParameterTypes();
                    if (p.length == 7) {
                        method.invoke(null, market, Global.getSector().getFaction(newFactionId),
                                Global.getSector().getFaction(old), false, false, new ArrayList<String>(), 0f);
                        return;
                    }
                }
            } catch (Throwable t) {
                log.warn("UAFSS: Nexerelin transferMarket failed, falling back to vanilla transfer", t);
            }
        }
        market.setFactionId(newFactionId);
        if (market.getPrimaryEntity() != null) market.getPrimaryEntity().setFaction(newFactionId);
        for (SectorEntityToken e : market.getConnectedEntities()) e.setFaction(newFactionId);
        for (PersonAPI p : market.getPeopleCopy()) {
            if (p.getFaction() != null && old.equals(p.getFaction().getId())) p.setFaction(newFactionId);
        }
        market.setPlayerOwned(Factions.PLAYER.equals(newFactionId));
        if (market.getAdmin() != null && !market.getAdmin().isPlayer()
                && market.getAdmin().getFaction() != null && !newFactionId.equals(market.getAdmin().getFaction().getId())) {
            market.setAdmin(null);
        }
        market.reapplyConditions();
        market.reapplyIndustries();
    }

    // ------------------------------------------------------------------ text

    public static void para(TextPanelAPI text, String s, Color hl, String... highlights) {
        if (text == null) return;
        if (hl == null || highlights == null || highlights.length == 0) text.addPara(s);
        else text.addPara(s, hl, highlights);
    }

    public static void info(TextPanelAPI text, String s) {
        if (text == null) return;
        text.setFontSmallInsignia();
        text.addPara(s, Misc.getGrayColor());
        text.setFontInsignia();
    }

    public static List<String> list(String... s) {
        List<String> l = new ArrayList<>();
        for (String x : s) l.add(x);
        return l;
    }

    public static FleetMemberAPI makeShuttleMember() {
        FleetMemberAPI m = Global.getFactory().createFleetMember(FleetMemberType.SHIP, UAFSS_Ids.UAF_SHUTTLE_VARIANT);
        m.setShipName(UAFSS_Ids.UAF_SHUTTLE_NAME);
        m.getRepairTracker().setCR(0.5f);
        return m;
    }
}
