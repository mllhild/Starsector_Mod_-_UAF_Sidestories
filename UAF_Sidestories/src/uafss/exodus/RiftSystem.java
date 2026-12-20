package uafss.exodus;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.*;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.fleet.FleetMemberAPI;
import com.fs.starfarer.api.impl.campaign.DerelictShipEntityPlugin;
import com.fs.starfarer.api.impl.campaign.WarningBeaconEntityPlugin;
import com.fs.starfarer.api.impl.campaign.fleets.FleetFactoryV3;
import com.fs.starfarer.api.impl.campaign.fleets.FleetParamsV3;
import com.fs.starfarer.api.impl.campaign.ids.*;
import com.fs.starfarer.api.impl.campaign.procgen.NebulaEditor;
import com.fs.starfarer.api.impl.campaign.procgen.themes.BaseThemeGenerator;
import com.fs.starfarer.api.impl.campaign.rulecmd.salvage.special.ShipRecoverySpecial;
import com.fs.starfarer.api.impl.campaign.terrain.DebrisFieldTerrainPlugin;
import com.fs.starfarer.api.impl.campaign.terrain.HyperspaceTerrainPlugin;
import com.fs.starfarer.api.util.Misc;
import org.lwjgl.util.vector.Vector2f;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;

import java.awt.Color;
import java.util.Random;

/**
 * The system where the UAF came into the Sector (Exodus sector edits, section 1): the damaged rift, the Automata
 * guard that keeps it from collapsing, the ruins of the Tri-Tachyon black site with the Observers' hidden market,
 * the picked-over battle debris, the Crossing memorial and a warning buoy in hyperspace.
 */
public final class RiftSystem {
    private RiftSystem() {}

    public static final String SYSTEM_NAME = "Columba";
    public static final String STAR = "uafss_columba_star";
    public static final String RIFT = "uafss_rift";
    public static final String RUINS = "uafss_black_site";
    public static final String RUINS_MARKET = "uafss_black_site_market";
    public static final String MEMORIAL = "uafss_crossing_memorial";
    public static final String BEACON = "uafss_rift_beacon";
    public static final String AUTOMATA = "uaf_automata";
    /** North-east, on the northern rim (design: the march goes east along the northern rim first). */
    public static final float RIFT_ANGLE = 62f;

    public static StarSystemAPI get() {
        ExodusData d = ExodusData.get();
        if (d.riftSystemId == null) return null;
        for (StarSystemAPI s : Global.getSector().getStarSystems()) {
            if (d.riftSystemId.equals(s.getId())) return s;
        }
        return null;
    }

    public static SectorEntityToken rift() {
        return Global.getSector().getEntityById(RIFT);
    }

    public static StarSystemAPI generate(Random r) {
        if (get() != null) return get();
        ExodusData data = ExodusData.get();

        Vector2f loc = findSpot(r);
        StarSystemAPI sys = Global.getSector().createStarSystem(SYSTEM_NAME);
        sys.getLocation().set(loc.x, loc.y);
        sys.setBackgroundTextureFilename("graphics/backgrounds/background5.jpg");
        sys.getMemoryWithoutUpdate().set("$uafss_riftSystem", true);
        sys.addTag(Tags.THEME_INTERESTING);
        sys.addTag(Tags.THEME_SPECIAL);
        data.riftSystemId = sys.getId();

        PlanetAPI star = sys.initStar(STAR, StarTypes.WHITE_DWARF, 300f, 200f);
        sys.setLightColor(new Color(200, 215, 255));

        PlanetAPI rock = sys.addPlanet("uafss_columba_1", star, SYSTEM_NAME + " I", "barren", 120f, 90f, 1800f, 70f);
        rock.getMarket().addCondition(Conditions.NO_ATMOSPHERE);
        rock.getMarket().addCondition(Conditions.ORE_SPARSE);
        PlanetAPI ice = sys.addPlanet("uafss_columba_2", star, SYSTEM_NAME + " II", "frozen", 300f, 140f, 6200f, 300f);
        ice.getMarket().addCondition(Conditions.VERY_COLD);
        ice.getMarket().addCondition(Conditions.VOLATILES_TRACE);

        sys.autogenerateHyperspaceJumpPoints(true, true);

        // The rift: a small black-hole-like tear, added after the jump points so it gets no gravity well of its own.
        float riftOrbit = 3800f, riftAngle = 40f, riftPeriod = 9999f;
        PlanetAPI rift = sys.addPlanet(RIFT, star, "The Rift", StarTypes.BLACK_HOLE, riftAngle, 55f, riftOrbit, riftPeriod);
        com.fs.starfarer.api.impl.campaign.terrain.StarCoronaTerrainPlugin corona = Misc.getCoronaFor(rift);
        if (corona != null && corona.getEntity() != null) sys.removeEntity(corona.getEntity());
        rift.setCustomDescriptionId("uafss_rift");
        rift.getMemoryWithoutUpdate().set("$uafss_rift", true);
        data.riftId = rift.getId();
        data.add(rift, "rift", "The Rift", 0f);

        // The Automata guard.
        spawnGuard(sys, rift);

        // The black site ruins with the Observers' hidden market.
        SectorEntityToken ruins = sys.addCustomEntity(RUINS, "Black Site Ruins", "station_side00", AUTOMATA);
        ruins.setCircularOrbitPointingDown(rift, 200f, 700f, 120f);
        ruins.setCustomDescriptionId("uafss_black_site");
        ruins.getMemoryWithoutUpdate().set("$uafss_blackSite", true);
        ruins.setDiscoverable(true);
        ruins.setSensorProfile(1500f);
        createObserverMarket(ruins);
        data.ruinsId = ruins.getId();
        data.add(ruins, "ruins", "Tri-Tachyon black site ruins (Observers)", 0f);

        // Picked-over debris of the battle with the TT garrison.
        for (int i = 0; i < 2; i++) {
            DebrisFieldTerrainPlugin.DebrisFieldParams p = new DebrisFieldTerrainPlugin.DebrisFieldParams(350f, 0.6f, 10000000f, 0f);
            p.source = DebrisFieldTerrainPlugin.DebrisFieldSource.BATTLE;
            p.baseSalvageXP = 50;
            SectorEntityToken debris = Misc.addDebrisField(sys, p, r);
            ((DebrisFieldTerrainPlugin) ((CampaignTerrainAPI) debris).getPlugin()).setScavenged(true);
            debris.setDiscoverable(null);
            debris.setCircularOrbit(rift, 60f + i * 150f, 1300f + i * 500f, 200f);
            data.add(debris, "debris", "Crossing battle debris (already picked over)", 0f);
        }
        String[] wrecks = {"aurora_Assault", "medusa_Attack", "uaf_lillaru_standard", "uaf_nakiha_standard", "omen_PD"};
        for (int i = 0; i < wrecks.length; i++) {
            SectorEntityToken w = wreck(sys, wrecks[i], ShipRecoverySpecial.ShipCondition.WRECKED, false);
            if (w == null) continue;
            w.setCircularOrbit(rift, i * 72f, 1000f + r.nextFloat() * 1200f, 150f + r.nextFloat() * 100f);
            data.add(w, "wreck", "Crossing battle wreck", 0f);
        }

        // The Crossing memorial.
        SectorEntityToken memorial = sys.addCustomEntity(MEMORIAL, "Crossing Memorial", Entities.WARNING_BEACON, Factions.NEUTRAL);
        memorial.setCircularOrbitPointingDown(rift, 320f, 450f, 90f);
        memorial.getMemoryWithoutUpdate().set("$uafss_memorial", true);
        memorial.getMemoryWithoutUpdate().set(WarningBeaconEntityPlugin.GLOW_COLOR_KEY, new Color(255, 210, 230, 255));
        memorial.getMemoryWithoutUpdate().set(WarningBeaconEntityPlugin.PING_COLOR_KEY, new Color(255, 210, 230, 255));
        data.add(memorial, "memorial", "Crossing Memorial", 0f);

        // Automata warning buoy just outside the system in hyperspace.
        LocationAPI hyper = Global.getSector().getHyperspace();
        SectorEntityToken beacon = hyper.addCustomEntity(BEACON, "Automata Warning Buoy", Entities.WARNING_BEACON, AUTOMATA);
        Vector2f bl = Misc.getPointAtRadius(sys.getLocation(), sys.getMaxRadiusInHyperspace() + 600f, r);
        beacon.setCircularOrbitPointingDown(sys.getHyperspaceAnchor(), Misc.getAngleInDegrees(sys.getLocation(), bl),
                sys.getMaxRadiusInHyperspace() + 600f, 100f);
        beacon.getMemoryWithoutUpdate().set("$uafss_riftBeacon", true);
        beacon.getMemoryWithoutUpdate().set(WarningBeaconEntityPlugin.GLOW_COLOR_KEY, new Color(120, 220, 255, 255));
        beacon.getMemoryWithoutUpdate().set(WarningBeaconEntityPlugin.PING_COLOR_KEY, new Color(120, 220, 255, 255));
        data.add(beacon, "beacon", "Automata warning buoy", 0f);

        // Clear the hyperspace clouds around the system, like other generated systems.
        HyperspaceTerrainPlugin plugin = (HyperspaceTerrainPlugin) Misc.getHyperspaceTerrain().getPlugin();
        NebulaEditor editor = new NebulaEditor(plugin);
        float minRadius = plugin.getTileSize() * 2f;
        float radius = sys.getMaxRadiusInHyperspace();
        editor.clearArc(sys.getLocation().x, sys.getLocation().y, 0, radius + minRadius, 0, 360f);
        editor.clearArc(sys.getLocation().x, sys.getLocation().y, 0, radius + minRadius, 0, 360f, 0.25f);

        UAFSS_Util.log.info("UAFSS: rift system created at " + loc);
        return sys;
    }

    /** A free spot near the north-eastern rim, at least 1,800 units from any other system. */
    private static Vector2f findSpot(Random r) {
        Vector2f best = null;
        for (int tries = 0; tries < 60; tries++) {
            float angle = RIFT_ANGLE + (r.nextFloat() - 0.5f) * 16f;
            float margin = 1800f + r.nextFloat() * 1600f;
            Vector2f p = Rim.pointNearRim(angle, margin);
            boolean free = true;
            for (StarSystemAPI s : Global.getSector().getStarSystems()) {
                if (Misc.getDistance(s.getLocation(), p) < 1800f) { free = false; break; }
            }
            if (free) return p;
            if (best == null) best = p;
        }
        return best;
    }

    private static void createObserverMarket(SectorEntityToken ruins) {
        MarketAPI market = Global.getFactory().createMarket(RUINS_MARKET, "Black Site Ruins", 3);
        market.setFactionId(AUTOMATA);
        market.setPrimaryEntity(ruins);
        market.setHidden(true);
        market.setSurveyLevel(MarketAPI.SurveyLevel.FULL);
        market.setPlanetConditionMarketOnly(false);
        market.addCondition(Conditions.POPULATION_3);
        market.addCondition(Conditions.FREE_PORT);
        market.addIndustry(Industries.POPULATION);
        market.addIndustry(Industries.SPACEPORT);
        market.addSubmarket(Submarkets.SUBMARKET_OPEN);
        market.addSubmarket(Submarkets.SUBMARKET_BLACK);
        market.addSubmarket(Submarkets.SUBMARKET_STORAGE);
        market.getTariff().modifyFlat("default_tariff", 0.1f);
        ruins.setMarket(market);
        Global.getSector().getEconomy().addMarket(market, true);
    }

    // ------------------------------------------------------------ guard

    public static CampaignFleetAPI findGuard() {
        StarSystemAPI sys = get();
        if (sys == null) return null;
        for (CampaignFleetAPI f : sys.getFleets()) {
            if (f.getMemoryWithoutUpdate().getBoolean("$uafss_riftGuard") && f.isAlive()) return f;
        }
        return null;
    }

    public static CampaignFleetAPI spawnGuard(StarSystemAPI sys, SectorEntityToken rift) {
        if (sys == null || rift == null) return null;
        String faction = Global.getSector().getFaction(AUTOMATA) != null ? AUTOMATA : UAFSS_Ids.UAF;
        FleetParamsV3 params = new FleetParamsV3(null, sys.getLocation(), faction, 1.5f, FleetTypes.PATROL_LARGE,
                160f, 0f, 0f, 0f, 0f, 0f, 0f);
        params.ignoreMarketFleetSizeMult = true;
        params.officerNumberMult = 1.5f;
        params.random = new Random();
        CampaignFleetAPI fleet = FleetFactoryV3.createFleet(params);
        if (fleet == null || fleet.isEmpty()) return null;
        fleet.setName("Rift Watch");
        fleet.setNoFactionInName(false);
        fleet.getMemoryWithoutUpdate().set("$uafss_riftGuard", true);
        fleet.getMemoryWithoutUpdate().set(MemFlags.MEMORY_KEY_PATROL_FLEET, true);
        fleet.getMemoryWithoutUpdate().set(MemFlags.MEMORY_KEY_NO_JUMP, true);
        fleet.getMemoryWithoutUpdate().set(MemFlags.FLEET_IGNORES_OTHER_FLEETS, true);
        for (FleetMemberAPI m : fleet.getFleetData().getMembersListCopy()) {
            m.getRepairTracker().setCR(m.getRepairTracker().getMaxCR());
        }
        sys.addEntity(fleet);
        fleet.setLocation(rift.getLocation().x + 300f, rift.getLocation().y);
        fleet.addAssignment(FleetAssignment.ORBIT_PASSIVE, rift, 1000000f, "watching the rift");
        return fleet;
    }

    // ------------------------------------------------------------ helpers

    /** A derelict ship. Recoverable ones get the normal recovery special; wrecked ones are scrap only. */
    public static SectorEntityToken wreck(LocationAPI where, String variantId, ShipRecoverySpecial.ShipCondition cond, boolean recoverable) {
        if (!LongMarch.variantExists(variantId)) return null;
        DerelictShipEntityPlugin.DerelictShipData params = new DerelictShipEntityPlugin.DerelictShipData(
                new ShipRecoverySpecial.PerShipData(variantId, cond, 0f), false);
        params.durationDays = 999999f;
        SectorEntityToken ship = BaseThemeGenerator.addSalvageEntity(where, Entities.WRECK, Factions.NEUTRAL, params);
        ship.setDiscoverable(true);
        if (recoverable) {
            com.fs.starfarer.api.impl.campaign.procgen.themes.SalvageSpecialAssigner.ShipRecoverySpecialCreator creator =
                    new com.fs.starfarer.api.impl.campaign.procgen.themes.SalvageSpecialAssigner.ShipRecoverySpecialCreator(null, 0, 0, false, null, null);
            Misc.setSalvageSpecial(ship, creator.createSpecial(ship, null));
        }
        return ship;
    }
}
