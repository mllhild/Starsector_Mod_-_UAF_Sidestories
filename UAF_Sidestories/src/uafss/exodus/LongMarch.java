package uafss.exodus;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.*;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.fleet.FleetMemberAPI;
import com.fs.starfarer.api.fleet.FleetMemberType;
import com.fs.starfarer.api.impl.campaign.fleets.FleetFactoryV3;
import com.fs.starfarer.api.impl.campaign.ids.*;
import com.fs.starfarer.api.impl.campaign.procgen.NebulaEditor;
import com.fs.starfarer.api.impl.campaign.procgen.themes.BaseThemeGenerator;
import com.fs.starfarer.api.impl.campaign.procgen.themes.RemnantStationFleetManager;
import com.fs.starfarer.api.impl.campaign.procgen.themes.RemnantThemeGenerator;
import com.fs.starfarer.api.impl.campaign.rulecmd.salvage.special.ShipRecoverySpecial;
import com.fs.starfarer.api.impl.campaign.rulecmd.salvage.special.SleeperPodsSpecial;
import com.fs.starfarer.api.impl.campaign.terrain.DebrisFieldTerrainPlugin;
import com.fs.starfarer.api.impl.campaign.terrain.HyperspaceTerrainPlugin;
import com.fs.starfarer.api.impl.campaign.WarningBeaconEntityPlugin;
import com.fs.starfarer.api.util.Misc;
import com.fs.starfarer.api.util.WeightedRandomPicker;
import org.lwjgl.util.vector.Vector2f;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;
import uafss.world.LimenAbyssi;

import java.awt.Color;
import java.util.*;

/**
 * Sections 2 to 4 of the Exodus sector edits: Remnant Nexuses on every food-capable rim world along the march,
 * the trail of wrecks, crates, sealed ships, outposts and logs, the survivors' planet, the lost scout, and the
 * clear lanes Limen Abyssi to Caeli to Aoi.
 */
public final class LongMarch {
    private LongMarch() {}

    static final String[] UAF_SHIPS = {"uaf_nakiha_standard", "uaf_lovela_standard", "uaf_novayu_standard", "uaf_m_seiichi_standard",
            "uaf_akatsuzuma_support", "uaf_inazuma_standard", "uaf_miyo_juliet_standard", "uaf_sekai_s_standard", "uaf_supolev_alpha_standard",
            "uaf_osela_suv_standard", "uaf_minoria_strike"};
    static final String[] ARKS = {"uaf_junyo_delta_expanded", "uaf_miyo_juliet_standard", "uaf_tsutsumu_l_expanded"};
    static final String[] SCOUTS = {"uaf_rama_corvette_raider", "uaf_nakiha_standard", "uaf_novayu_escort"};
    static final String[] REMNANT_SHIPS = {"glimmer_Assault", "lumen_Standard", "fulgent_Assault", "scintilla_Strike", "brilliant_Standard"};
    static final String[] NAMES = {"Hanami", "Shirasagi", "Komorebi", "Tsubame", "Mizore", "Hotaru", "Ayame", "Kagerou", "Sazanami",
            "Yuugure", "Harukaze", "Kirisame", "Tsukiyo", "Hoshizora", "Akane", "Nadeshiko", "Suzuran", "Wakaba", "Kasumi", "Shiranui"};

    static class RouteSys {
        final StarSystemAPI sys;
        final float t;
        RouteSys(StarSystemAPI sys, float t) { this.sys = sys; this.t = t; }
    }

    /** Trail entities that can carry a story log, so the march's logs come out in order. */
    static class Carrier {
        final SectorEntityToken e;
        final float t;
        Carrier(SectorEntityToken e, float t) { this.e = e; this.t = t; }
    }

    private static int nameIdx = 0;

    public static void generate(StarSystemAPI riftSys, Random r) {
        ExodusData data = ExodusData.get();
        StarSystemAPI aoi = systemOf(UAFSS_Ids.UAF_NEW_AURORA);
        StarSystemAPI caeli = systemOf("uaf_favonius_station");
        if (caeli == null) caeli = systemOf("uaf_stjarna_nur");
        StarSystemAPI limen = LimenAbyssi.get();
        if (riftSys == null || aoi == null) {
            UAFSS_Util.log.error("UAFSS: rift system or Aoi missing, Long March not placed");
            return;
        }
        float riftA = Rim.angleOf(riftSys.getLocation());
        float aoiA = Rim.angleOf(aoi.getLocation());

        List<StarSystemAPI> candidates = new ArrayList<>();
        for (StarSystemAPI s : Global.getSector().getStarSystems()) {
            if (s == riftSys || s == aoi || s == caeli || s == limen) continue;
            if (s.getHyperspaceAnchor() == null) continue;
            if (s.hasTag(Tags.SYSTEM_ABYSSAL) || s.hasTag(Tags.THEME_CORE)) continue;
            candidates.add(s);
        }
        Map<StarSystemAPI, Float> rim = Rim.rimSystems(candidates);
        List<RouteSys> route = new ArrayList<>();
        for (Map.Entry<StarSystemAPI, Float> e : rim.entrySet()) {
            float t = Rim.marchT(e.getKey().getLocation(), riftA, aoiA);
            if (t < 0) continue;
            route.add(new RouteSys(e.getKey(), t));
        }
        route.sort(Comparator.comparingDouble(a -> a.t));
        UAFSS_Util.log.info("UAFSS: Long March route has " + route.size() + " rim systems (of " + rim.size() + " on the whole rim, "
                + candidates.size() + " candidates)");
        for (RouteSys rs : route) {
            UAFSS_Util.log.info(String.format("UAFSS:   route %.2f %s at (%.0f, %.0f), %.0f from the Abyss%s", rs.t, rs.sys.getName(),
                    rs.sys.getLocation().x, rs.sys.getLocation().y, rim.get(rs.sys),
                    inhabited(rs.sys) ? ", inhabited" : hasRemnantStation(rs.sys) ? ", Remnant" : foodPlanet(rs.sys) == null ? ", no habitable world" : ""));
        }

        List<Carrier> carriers = new ArrayList<>();
        List<PlanetAPI> survivorCandidates = new ArrayList<>();

        // ---- 2. Remnant Nexuses
        for (RouteSys rs : route) {
            StarSystemAPI s = rs.sys;
            if (inhabited(s) || hasRemnantStation(s)) continue;
            PlanetAPI food = foodPlanet(s);
            if (food == null) continue;
            boolean damaged = r.nextFloat() < 0.4f;
            CampaignFleetAPI station = addNexus(s, food, damaged, r);
            if (station == null) continue;
            data.nexusSystems.add(s.getId());
            data.add(station, "nexus", (damaged ? "Damaged Remnant Nexus" : "Remnant Nexus") + " over " + food.getName(), rs.t);
            if (rs.t > 0.35f && rs.t < 0.95f) survivorCandidates.add(food);

            if (r.nextFloat() < 0.55f) {
                SectorEntityToken buoy = buoy(s, damaged ? "buoyDamaged" : "buoyIntact", r);
                data.add(buoy, "buoy", "Auroran navigation buoy", rs.t);
            }
            if (r.nextFloat() < 0.35f) battleSite(s, rs.t, r, data);
        }

        // ---- survivors of a sealed ship, hiding under a Nexus
        if (!survivorCandidates.isEmpty()) {
            PlanetAPI p = survivorCandidates.get(r.nextInt(survivorCandidates.size()));
            p.getMemoryWithoutUpdate().set("$uafss_survivors", true);
            data.survivorPlanetId = p.getId();
            data.add(p, "survivors", "Crash survivors on " + p.getName(), 0.7f);
            SectorEntityToken crash = RiftSystem.wreck(p.getContainingLocation(), pick(ARKS, r), ShipRecoverySpecial.ShipCondition.WRECKED, false);
            if (crash != null) {
                crash.setCircularOrbit(p, r.nextFloat() * 360f, p.getRadius() + 200f, 40f);
                name(crash, "UAFS " + nextName() + " (sealed ship)");
            }
        }

        // ---- 3. the trail
        for (RouteSys rs : route) {
            float chance = 0.2f + 0.55f * rs.t;     // sparse near the rift, dense on the southern rim
            if (r.nextFloat() >= chance) continue;
            int count = 1 + r.nextInt(rs.t > 0.6f ? 3 : 2);
            for (int i = 0; i < count; i++) placeTrailItem(rs, r, data, carriers);
        }
        // drifting wrecks in hyperspace between route systems
        LocationAPI hyper = Global.getSector().getHyperspace();
        for (int i = 1; i < route.size(); i++) {
            RouteSys a = route.get(i - 1), b = route.get(i);
            if (r.nextFloat() >= 0.15f + 0.4f * b.t) continue;
            Vector2f mid = new Vector2f((a.sys.getLocation().x + b.sys.getLocation().x) / 2f + (r.nextFloat() - 0.5f) * 800f,
                    (a.sys.getLocation().y + b.sys.getLocation().y) / 2f + (r.nextFloat() - 0.5f) * 800f);
            SectorEntityToken w = trailWreck(hyper, pick(UAF_SHIPS, r), r.nextFloat() < 0.3f, "hyper");
            if (w == null) continue;
            w.setLocation(mid.x, mid.y);
            showInHyperspace(w);
            data.add(w, "hyperwreck", "Drifting wreck in hyperspace", (a.t + b.t) / 2f);
            carriers.add(new Carrier(w, (a.t + b.t) / 2f));
        }
        // Issue 25: no wrecks were found in hyperspace. Besides the ones between route systems (which need a route),
        // ships that ran dry drift along the whole march, between the outer systems and the Abyss.
        float span = Misc.normalizeAngle(riftA - aoiA);
        if (span < 1f) span = 360f;
        for (float t = 0.06f; t < 0.97f; t += 0.07f) {
            if (r.nextFloat() >= 0.45f + 0.45f * t) continue;
            float angle = riftA - span * t + (r.nextFloat() - 0.5f) * 3f;
            Vector2f at = Rim.pointNearRim(angle, 2500f + r.nextFloat() * 4000f);
            SectorEntityToken w = trailWreck(hyper, pick(UAF_SHIPS, r), r.nextFloat() < 0.35f, "hyper");
            if (w == null) continue;
            w.setLocation(at.x, at.y);
            showInHyperspace(w);
            data.add(w, "hyperwreck", "Drifting wreck in hyperspace, out of fuel", t);
            carriers.add(new Carrier(w, t));
        }
        // a few ships at the very edge of the Abyss
        int abyssDone = 0;
        for (int i = 0; i < route.size() && abyssDone < 4; i += Math.max(1, route.size() / 4)) {
            RouteSys rs = route.get(i);
            Vector2f edge = nearestAbyssPoint(rs.sys.getLocation());
            if (edge == null) continue;
            SectorEntityToken w = trailWreck(hyper, pick(UAF_SHIPS, r), false, "abyss");
            if (w == null) continue;
            w.setLocation(edge.x, edge.y);
            showInHyperspace(w);
            data.add(w, "abyss", "Wreck at the edge of the Abyss", rs.t);
            abyssDone++;
        }

        // ---- the scout that never came back
        placeScout(riftA, aoiA, r, data);

        // ---- story logs in order along the route
        assignStoryLogs(carriers, data);

        // ---- 4. clear lanes
        if (limen != null && caeli != null) clearLane(limen, caeli, r);
        if (caeli != null) clearLane(caeli, aoi, r);

        UAFSS_Util.log.info("UAFSS: Long March placed: " + data.nexusSystems.size() + " Nexuses, " + data.sites.size() + " sites");
    }

    // ------------------------------------------------------------ selection

    static StarSystemAPI systemOf(String entityId) {
        SectorEntityToken e = Global.getSector().getEntityById(entityId);
        return e == null ? null : e.getStarSystem();
    }

    static boolean inhabited(StarSystemAPI s) {
        for (MarketAPI m : Misc.getMarketsInLocation(s)) {
            if (m.isPlanetConditionMarketOnly() || m.isHidden()) continue;
            if (m.getFaction() == null || Factions.NEUTRAL.equals(m.getFactionId())) continue;
            return true;
        }
        return false;
    }

    static boolean hasRemnantStation(StarSystemAPI s) {
        if (s.hasTag(Tags.THEME_REMNANT)) return true;
        for (CampaignFleetAPI f : s.getFleets()) {
            if (f.isStationMode() && Factions.REMNANTS.equals(f.getFaction().getId())) return true;
        }
        return false;
    }

    static PlanetAPI foodPlanet(StarSystemAPI s) {
        for (PlanetAPI p : s.getPlanets()) {
            if (p.isStar() || p.isGasGiant() || p.getMarket() == null) continue;
            MarketAPI m = p.getMarket();
            if (!m.hasCondition(Conditions.HABITABLE)) continue;
            if (m.hasCondition(Conditions.FARMLAND_POOR) || m.hasCondition(Conditions.FARMLAND_ADEQUATE)
                    || m.hasCondition(Conditions.FARMLAND_RICH) || m.hasCondition(Conditions.FARMLAND_BOUNTIFUL)
                    || m.hasCondition(Conditions.WATER_SURFACE)) return p;
        }
        // no farmland anywhere: any habitable world will do (issue 25: rim systems were skipped for want of farmland)
        for (PlanetAPI p : s.getPlanets()) {
            if (p.isStar() || p.isGasGiant() || p.getMarket() == null) continue;
            if (p.getMarket().hasCondition(Conditions.HABITABLE)) return p;
        }
        return null;
    }

    // ------------------------------------------------------------ Nexus

    static CampaignFleetAPI addNexus(StarSystemAPI s, PlanetAPI planet, boolean damaged, Random r) {
        String type = damaged ? "remnant_station2_Damaged" : "remnant_station2_Standard";
        CampaignFleetAPI fleet = FleetFactoryV3.createEmptyFleet(Factions.REMNANTS, FleetTypes.BATTLESTATION, null);
        FleetMemberAPI member = Global.getFactory().createFleetMember(FleetMemberType.SHIP, type);
        fleet.getFleetData().addFleetMember(member);
        fleet.getMemoryWithoutUpdate().set(MemFlags.MEMORY_KEY_MAKE_AGGRESSIVE, true);
        fleet.getMemoryWithoutUpdate().set(MemFlags.MEMORY_KEY_NO_JUMP, true);
        fleet.getMemoryWithoutUpdate().set(MemFlags.MEMORY_KEY_MAKE_ALLOW_DISENGAGE, true);
        fleet.getMemoryWithoutUpdate().set("$uafss_marchNexus", true);
        fleet.addTag(Tags.NEUTRINO_HIGH);
        fleet.setStationMode(true);
        RemnantThemeGenerator.addRemnantStationInteractionConfig(fleet);
        s.addEntity(fleet);
        fleet.clearAbilities();
        fleet.addAbility(Abilities.TRANSPONDER);
        fleet.getAbility(Abilities.TRANSPONDER).activate();
        fleet.getDetectedRangeMod().modifyFlat("gen", 1000f);
        fleet.setAI(null);
        fleet.setCircularOrbitWithSpin(planet, r.nextFloat() * 360f, planet.getRadius() + 350f, 30f + r.nextFloat() * 20f, 5f, 5f);
        String coreId = damaged ? Commodities.BETA_CORE : Commodities.ALPHA_CORE;
        if (damaged) {
            fleet.getMemoryWithoutUpdate().set("$damagedStation", true);
            fleet.setName(fleet.getName() + " (Damaged)");
        }
        PersonAPI commander = Misc.getAICoreOfficerPlugin(coreId).createPerson(coreId, fleet.getFaction().getId(), r);
        fleet.setCommander(commander);
        fleet.getFlagship().setCaptain(commander);
        member.getRepairTracker().setCR(member.getRepairTracker().getMaxCR());
        int maxFleets = damaged ? 2 + r.nextInt(3) : 6 + r.nextInt(4);
        s.addScript(new RemnantStationFleetManager(fleet, 1f, 0, maxFleets, 25f, 6, damaged ? 10 : 12));
        s.addTag(Tags.THEME_INTERESTING);
        s.addTag(Tags.THEME_REMNANT);
        s.addTag(Tags.THEME_REMNANT_SECONDARY);
        s.addTag(damaged ? Tags.THEME_REMNANT_SUPPRESSED : Tags.THEME_REMNANT_RESURGENT);
        return fleet;
    }

    /** UAF and Remnant wrecks beside a jump point or an asteroid field: the UAF fought here and still moved on. */
    static void battleSite(StarSystemAPI s, float t, Random r, ExodusData data) {
        SectorEntityToken anchor = null;
        for (SectorEntityToken e : s.getJumpPoints()) { anchor = e; break; }
        for (CampaignTerrainAPI terrain : s.getTerrainCopy()) {
            if (Terrain.ASTEROID_FIELD.equals(terrain.getType()) && r.nextBoolean()) { anchor = terrain; break; }
        }
        if (anchor == null) anchor = s.getStar() != null ? s.getStar() : s.getCenter();
        DebrisFieldTerrainPlugin.DebrisFieldParams p = new DebrisFieldTerrainPlugin.DebrisFieldParams(250f, 0.8f, 10000000f, 0f);
        p.source = DebrisFieldTerrainPlugin.DebrisFieldSource.BATTLE;
        p.baseSalvageXP = 150;
        SectorEntityToken debris = Misc.addDebrisField(s, p, r);
        debris.setDiscoverable(true);
        debris.setCircularOrbit(anchor, r.nextFloat() * 360f, 250f, 60f);
        data.add(debris, "debris", "UAF and Remnant battle debris", t);
        SectorEntityToken u = trailWreck(s, pick(UAF_SHIPS, r), r.nextFloat() < 0.35f, null);
        if (u != null) u.setCircularOrbit(debris, r.nextFloat() * 360f, 150f, 40f);
        SectorEntityToken rem = RiftSystem.wreck(s, pick(REMNANT_SHIPS, r), ShipRecoverySpecial.ShipCondition.WRECKED, false);
        if (rem != null) rem.setCircularOrbit(debris, r.nextFloat() * 360f, 200f, 50f);
    }

    static SectorEntityToken buoy(StarSystemAPI s, String logId, Random r) {
        SectorEntityToken b = s.addCustomEntity(null, "Auroran Navigation Buoy", Entities.WARNING_BEACON, Factions.NEUTRAL);
        SectorEntityToken focus = s.getStar() != null ? s.getStar() : s.getCenter();
        b.setCircularOrbitPointingDown(focus, r.nextFloat() * 360f, 2500f + r.nextFloat() * 3000f, 200f);
        b.getMemoryWithoutUpdate().set("$uafss_buoy", true);
        b.getMemoryWithoutUpdate().set("$uafss_logId", logId);
        b.getMemoryWithoutUpdate().set(WarningBeaconEntityPlugin.GLOW_COLOR_KEY, new Color(255, 190, 220, 255));
        b.getMemoryWithoutUpdate().set(WarningBeaconEntityPlugin.PING_COLOR_KEY, new Color(255, 190, 220, 255));
        b.setDiscoverable(true);
        b.setSensorProfile(1500f);
        return b;
    }

    // ------------------------------------------------------------ trail

    static void placeTrailItem(RouteSys rs, Random r, ExodusData data, List<Carrier> carriers) {
        StarSystemAPI s = rs.sys;
        SectorEntityToken star = s.getStar() != null ? s.getStar() : s.getCenter();
        WeightedRandomPicker<String> kinds = new WeightedRandomPicker<>(r);
        kinds.add("engine", 3f);
        kinds.add("fuel", 3f);
        kinds.add("crate", 2f);
        if (rs.t > 0.3f) kinds.add("ark", 1.5f);
        if (hasMoonOrRock(s)) kinds.add("outpost", 1.2f);
        if (hasRemnantStation(s)) kinds.add("battle", 1.5f);
        String kind = kinds.pick();
        switch (kind) {
            case "engine": {
                SectorEntityToken w = trailWreck(s, pick(UAF_SHIPS, r), r.nextFloat() < 0.4f, "engine");
                if (w == null) return;
                float rad = star instanceof PlanetAPI ? star.getRadius() : 300f;
                w.setCircularOrbit(star, r.nextFloat() * 360f, rad + 250f + r.nextFloat() * 350f, 20f + r.nextFloat() * 20f);
                data.add(w, "wreck", "Wreck in a gravity well", rs.t);
                carriers.add(new Carrier(w, rs.t));
                break;
            }
            case "fuel": {
                SectorEntityToken w = trailWreck(s, pick(UAF_SHIPS, r), r.nextFloat() < 0.6f, r.nextBoolean() ? "fuelA" : "fuelB");
                if (w == null) return;
                SectorEntityToken focus = randomPlanet(s, r);
                if (focus == null) focus = star;
                w.setCircularOrbit(focus, r.nextFloat() * 360f, focus.getRadius() + 300f + r.nextFloat() * 400f, 50f + r.nextFloat() * 40f);
                data.add(w, "wreck", "Wreck, out of fuel", rs.t);
                carriers.add(new Carrier(w, rs.t));
                break;
            }
            case "crate": {
                SectorEntityToken c = crate(s, r);
                if (c != null) data.add(c, "crate", "Auroran crate", rs.t);
                break;
            }
            case "ark": {
                SectorEntityToken w = RiftSystem.wreck(s, pick(ARKS, r), ShipRecoverySpecial.ShipCondition.WRECKED, false);
                if (w == null) return;
                name(w, "UAFS " + nextName() + " (sealed ship)");
                Misc.setSalvageSpecial(w, new SleeperPodsSpecial.SleeperPodsSpecialData(SleeperPodsSpecial.SleeperSpecialType.CREW, 20, 60));
                w.getMemoryWithoutUpdate().set("$uafss_hasLog", true);
                w.getMemoryWithoutUpdate().set("$uafss_logId", "ark");
                w.getMemoryWithoutUpdate().set("$uafss_ark", true);
                SectorEntityToken focus = randomPlanet(s, r);
                if (focus == null) focus = star;
                w.setCircularOrbit(focus, r.nextFloat() * 360f, focus.getRadius() + 400f, 60f);
                data.add(w, "ark", "Sealed ship with cryopods", rs.t);
                break;
            }
            case "outpost": {
                SectorEntityToken focus = moonOrRock(s, r);
                if (focus == null) return;
                SectorEntityToken o = BaseThemeGenerator.addSalvageEntity(s, "station_mining", Factions.DERELICT);
                o.setName("Abandoned Auroran Outpost");
                o.setDiscoverable(true);
                o.setCircularOrbitPointingDown(focus, r.nextFloat() * 360f, focus.getRadius() + 150f, 30f);
                o.getMemoryWithoutUpdate().set("$uafss_hasLog", true);
                o.getMemoryWithoutUpdate().set("$uafss_logId", "outpost");
                data.add(o, "outpost", "Abandoned Auroran mining outpost", rs.t);
                break;
            }
            case "battle":
                battleSite(s, rs.t, r, data);
                break;
        }
    }

    static SectorEntityToken trailWreck(LocationAPI where, String variant, boolean recoverable, String logId) {
        SectorEntityToken w = RiftSystem.wreck(where, variant,
                recoverable ? ShipRecoverySpecial.ShipCondition.BATTERED : ShipRecoverySpecial.ShipCondition.WRECKED, recoverable);
        if (w == null) return null;
        name(w, "UAFS " + nextName());
        if (logId != null) {
            w.getMemoryWithoutUpdate().set("$uafss_hasLog", true);
            w.getMemoryWithoutUpdate().set("$uafss_logId", logId);
        }
        return w;
    }

    /**
     * Hyperspace wrecks with the normal wreck sensor profile (1) were practically invisible: sensor range is short in
     * hyperspace and the clouds hide everything. Give them a profile the player can pick up while passing, and clear
     * the deep clouds around them.
     */
    static void showInHyperspace(SectorEntityToken w) {
        w.setSensorProfile(2000f);
        w.setDiscoverable(true);
        w.setDiscoveryXP(150f);
        try {
            HyperspaceTerrainPlugin plugin = (HyperspaceTerrainPlugin) Misc.getHyperspaceTerrain().getPlugin();
            new NebulaEditor(plugin).clearArc(w.getLocation().x, w.getLocation().y, 0, 450f, 0, 360f);
        } catch (Throwable t) {
            UAFSS_Util.log.warn("UAFSS: could not clear hyperspace clouds around a wreck", t);
        }
    }

    static void name(SectorEntityToken wreck, String shipName) {
        if (wreck.getCustomPlugin() instanceof com.fs.starfarer.api.impl.campaign.DerelictShipEntityPlugin) {
            com.fs.starfarer.api.impl.campaign.DerelictShipEntityPlugin pl =
                    (com.fs.starfarer.api.impl.campaign.DerelictShipEntityPlugin) wreck.getCustomPlugin();
            pl.getData().ship.shipName = shipName;
            pl.getData().ship.nameAlwaysKnown = true;
        }
    }

    static String nextName() {
        String n = NAMES[nameIdx % NAMES.length];
        if (nameIdx >= NAMES.length) n += " " + (nameIdx / NAMES.length + 1);
        nameIdx++;
        return n;
    }

    static SectorEntityToken crate(StarSystemAPI s, Random r) {
        String type = "uaf_crate_base";
        try {
            if (Global.getSettings().getCustomEntitySpec(type) == null) type = Entities.SUPPLY_CACHE_SMALL;
        } catch (Throwable t) {
            type = Entities.SUPPLY_CACHE_SMALL;
        }
        SectorEntityToken c;
        if (Entities.SUPPLY_CACHE_SMALL.equals(type)) c = BaseThemeGenerator.addSalvageEntity(s, type, Factions.NEUTRAL);
        else c = s.addCustomEntity(null, null, type, Factions.NEUTRAL);
        SectorEntityToken focus = randomPlanet(s, r);
        if (focus == null) focus = s.getStar() != null ? s.getStar() : s.getCenter();
        c.setCircularOrbit(focus, r.nextFloat() * 360f, focus.getRadius() + 250f + r.nextFloat() * 500f, 40f + r.nextFloat() * 40f);
        c.setSensorProfile(1f);
        c.setDiscoverable(true);
        return c;
    }

    static boolean hasMoonOrRock(StarSystemAPI s) {
        for (PlanetAPI p : s.getPlanets()) if (!p.isStar() && !p.isGasGiant()) return true;
        return false;
    }

    static SectorEntityToken moonOrRock(StarSystemAPI s, Random r) {
        List<PlanetAPI> l = new ArrayList<>();
        for (PlanetAPI p : s.getPlanets()) if (!p.isStar() && !p.isGasGiant()) l.add(p);
        return l.isEmpty() ? null : l.get(r.nextInt(l.size()));
    }

    static SectorEntityToken randomPlanet(StarSystemAPI s, Random r) {
        List<PlanetAPI> l = new ArrayList<>();
        for (PlanetAPI p : s.getPlanets()) if (!p.isStar()) l.add(p);
        return l.isEmpty() ? null : l.get(r.nextInt(l.size()));
    }

    static Vector2f nearestAbyssPoint(Vector2f p) {
        Vector2f best = null;
        float bestD = Float.MAX_VALUE;
        for (int i = 0; i < 16; i++) {
            float a = (float) Math.toRadians(i * 22.5f);
            for (float d = 250f; d <= 8000f; d += 250f) {
                Vector2f q = new Vector2f(p.x + (float) Math.cos(a) * d, p.y + (float) Math.sin(a) * d);
                if (Rim.inAbyss(q)) {
                    if (d < bestD) {
                        bestD = d;
                        best = new Vector2f(p.x + (float) Math.cos(a) * (d + 150f), p.y + (float) Math.sin(a) * (d + 150f));
                    }
                    break;
                }
            }
        }
        return best;
    }

    static void placeScout(float riftA, float aoiA, Random r, ExodusData data) {
        StarSystemAPI best = null;
        float bestT = 0f;
        for (StarSystemAPI s : Global.getSector().getStarSystems()) {
            if (s.getHyperspaceAnchor() == null || s.hasTag(Tags.THEME_CORE) || inhabited(s)) continue;
            if (s.hasTag(Tags.SYSTEM_ABYSSAL)) continue;
            float t = Rim.marchT(s.getLocation(), riftA, aoiA);
            if (t < 0.45f || t > 0.65f) continue;
            float d = Rim.abyssDistance(s.getLocation(), 14000f);
            if (d < 7000f || d > 14000f) continue;
            if (best == null || r.nextBoolean()) { best = s; bestT = t; }
        }
        if (best == null) return;
        SectorEntityToken w = trailWreck(best, pick(SCOUTS, r), true, "scout");
        if (w == null) return;
        name(w, "UAFS Kite-3");
        SectorEntityToken focus = randomPlanet(best, r);
        if (focus == null) focus = best.getStar() != null ? best.getStar() : best.getCenter();
        w.setCircularOrbit(focus, r.nextFloat() * 360f, focus.getRadius() + 300f, 50f);
        data.add(w, "scout", "Scout Kite-3, the scout that never came back", bestT);
    }

    static void assignStoryLogs(List<Carrier> carriers, ExodusData data) {
        Set<Carrier> used = new HashSet<>();
        for (MarchLogs.Log log : MarchLogs.ALL.values()) {
            if (log.t < 0) continue;
            Carrier best = null;
            for (Carrier c : carriers) {
                if (used.contains(c)) continue;
                if (best == null || Math.abs(c.t - log.t) < Math.abs(best.t - log.t)) best = c;
            }
            if (best == null) break;
            used.add(best);
            best.e.getMemoryWithoutUpdate().set("$uafss_hasLog", true);
            best.e.getMemoryWithoutUpdate().set("$uafss_logId", log.id);
            data.logsPlaced++;
            for (ExodusData.Site s : data.sites) {
                if (best.e.getId().equals(s.entityId)) s.label += " (log: " + log.title + ")";
            }
        }
    }

    // ------------------------------------------------------------ lanes

    /** A narrow clear lane between two systems with cloud banks on both sides, so finding it took luck. */
    static void clearLane(StarSystemAPI a, StarSystemAPI b, Random r) {
        HyperspaceTerrainPlugin plugin = (HyperspaceTerrainPlugin) Misc.getHyperspaceTerrain().getPlugin();
        NebulaEditor editor = new NebulaEditor(plugin);
        Vector2f from = a.getLocation(), to = b.getLocation();
        float len = Misc.getDistance(from, to);
        if (len < 1f) return;
        float dx = (to.x - from.x) / len, dy = (to.y - from.y) / len;
        float nx = -dy, ny = dx;
        float half = 300f;
        float skipA = a.getMaxRadiusInHyperspace() + 400f, skipB = b.getMaxRadiusInHyperspace() + 400f;
        // cloud banks first, so the lane cut through them stays clear
        for (float d = skipA; d < len - skipB; d += 150f) {
            float cx = from.x + dx * d, cy = from.y + dy * d;
            for (float o = half + 150f; o < half + 1100f; o += 150f) {
                if (r.nextFloat() < 0.8f) editor.setTileAt(cx + nx * o, cy + ny * o, 0);
                if (r.nextFloat() < 0.8f) editor.setTileAt(cx - nx * o, cy - ny * o, 0);
            }
        }
        for (float d = 0; d <= len; d += 150f) {
            editor.clearArc(from.x + dx * d, from.y + dy * d, 0, half, 0, 360f);
        }
    }

    static String pick(String[] a, Random r) {
        for (int i = 0; i < 6; i++) {
            String v = a[r.nextInt(a.length)];
            if (variantExists(v)) return v;
        }
        for (String v : a) if (variantExists(v)) return v;
        return a[0];
    }

    static boolean variantExists(String id) {
        try {
            return Global.getSettings().getVariant(id) != null;
        } catch (Throwable t) {
            return false;
        }
    }
}
