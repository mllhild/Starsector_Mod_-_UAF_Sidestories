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

        // The black site ruins: an abandoned station in a ring of heavy, long-picked-over debris (issue 25: no colony,
        // no market, no intact ships). A handful of Observers still keep watch inside.
        SectorEntityToken ruins = sys.addCustomEntity(RUINS, "Black Site Ruins", "station_side00", Factions.NEUTRAL);
        ruins.setCircularOrbitPointingDown(rift, 200f, 700f, 120f);
        ruins.setCustomDescriptionId("uafss_black_site");
        ruins.getMemoryWithoutUpdate().set("$uafss_blackSite", true);
        ruins.setDiscoverable(true);
        ruins.setSensorProfile(1500f);
        data.ruinsId = ruins.getId();
        data.add(ruins, "ruins", "Tri-Tachyon black site ruins (abandoned, Observers inside)", 0f);
        addRuinDebris(sys, rift, ruins, r, data);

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

    /** Heavy debris around the ruins and along the battle line, all of it scavenged long ago. */
    static void addRuinDebris(StarSystemAPI sys, SectorEntityToken rift, SectorEntityToken ruins, Random r, ExodusData data) {
        float[][] fields = {{450f, 0f, 0f}, {380f, 120f, 0f}, {380f, 240f, 0f}, {500f, 60f, 1300f}, {420f, 200f, 1800f}, {350f, 320f, 2300f}};
        for (float[] f : fields) {
            DebrisFieldTerrainPlugin.DebrisFieldParams p = new DebrisFieldTerrainPlugin.DebrisFieldParams(f[0], 1.2f, 10000000f, 0f);
            p.source = DebrisFieldTerrainPlugin.DebrisFieldSource.BATTLE;
            p.baseSalvageXP = 0;
            SectorEntityToken debris = Misc.addDebrisField(sys, p, r);
            ((DebrisFieldTerrainPlugin) ((CampaignTerrainAPI) debris).getPlugin()).setScavenged(true);
            debris.setDiscoverable(null);
            if (f[2] <= 0f) debris.setCircularOrbit(ruins, f[1], 150f + f[0] * 0.4f, 90f);
            else debris.setCircularOrbit(rift, f[1], f[2], 200f);
            data.add(debris, "debris", f[2] <= 0f ? "Debris cloud around the black site (picked over)" : "Crossing battle debris (picked over)", 0f);
        }
    }

    /**
     * Saves from 0.4.0 and 0.5.0: the ruins had a hidden market and the battle line had five intact wrecks.
     * Removes both and adds the debris clouds. Runs once per save.
     */
    public static void migrateRuins() {
        if (UAFSS_Util.flag("uafss_ruinsMigrated")) return;
        UAFSS_Util.setFlag("uafss_ruinsMigrated", true);
        StarSystemAPI sys = get();
        SectorEntityToken ruins = Global.getSector().getEntityById(RUINS);
        if (sys == null || ruins == null) return;
        ExodusData data = ExodusData.get();
        MarketAPI m = Global.getSector().getEconomy().getMarket(RUINS_MARKET);
        if (m != null) {
            Global.getSector().getEconomy().removeMarket(m);
            ruins.setMarket(null);
        }
        ruins.setFaction(Factions.NEUTRAL);
        for (ExodusData.Site site : new java.util.ArrayList<>(data.sites)) {
            SectorEntityToken e = site.entity();
            if (e == null || e.getContainingLocation() != sys) continue;
            if ("wreck".equals(site.kind) || "debris".equals(site.kind)) {
                sys.removeEntity(e);
                data.sites.remove(site);
            }
        }
        addRuinDebris(sys, rift(), ruins, new Random(), data);
        UAFSS_Util.log.info("UAFSS: Black Site Ruins converted to an abandoned station");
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
