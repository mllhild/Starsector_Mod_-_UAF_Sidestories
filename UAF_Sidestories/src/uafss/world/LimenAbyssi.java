package uafss.world;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.*;
import com.fs.starfarer.api.impl.campaign.ids.*;
import com.fs.starfarer.api.impl.campaign.procgen.NebulaEditor;
import com.fs.starfarer.api.impl.campaign.procgen.PlanetConditionGenerator;
import com.fs.starfarer.api.impl.campaign.procgen.StarAge;
import com.fs.starfarer.api.impl.campaign.terrain.AsteroidFieldTerrainPlugin;
import com.fs.starfarer.api.impl.campaign.terrain.HyperspaceTerrainPlugin;
import com.fs.starfarer.api.util.Misc;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;

/**
 * Limen Abyssi (file 11): an empty UAF claim south west of Aoi. A brown dwarf, one airless rock and a gas giant
 * with asteroid fields at L4 and L5. Zero stable points until the Asteroid Field Cleanup project adds two.
 */
public final class LimenAbyssi {
    private LimenAbyssi() {}

    public static final String STAR = "uafss_limen_abyssi_star";
    public static final String ROCK = "uafss_limen_abyssi_rock";
    public static final String GIANT = "uafss_limen_abyssi_giant";

    public static StarSystemAPI get() {
        for (StarSystemAPI s : Global.getSector().getStarSystems()) {
            if (s.getMemoryWithoutUpdate().getBoolean("$uafss_limenAbyssi")) return s;
        }
        return null;
    }

    public static void generate() {
        if (get() != null) return;
        SectorEntityToken newAurora = Global.getSector().getEntityById(UAFSS_Ids.UAF_NEW_AURORA);
        if (newAurora == null || newAurora.getStarSystem() == null) {
            UAFSS_Util.log.error("UAFSS: Aoi not found, Limen Abyssi not created");
            return;
        }
        StarSystemAPI aoi = newAurora.getStarSystem();

        StarSystemAPI sys = Global.getSector().createStarSystem("Limen Abyssi");
        sys.getMemoryWithoutUpdate().set("$uafss_limenAbyssi", true);
        sys.getLocation().set(aoi.getLocation().x - 800f, aoi.getLocation().y - 3200f);
        sys.setBackgroundTextureFilename("graphics/backgrounds/background4.jpg");

        PlanetAPI star = sys.initStar(STAR, StarTypes.BROWN_DWARF, 350f, 150f);
        sys.setLightColor(new java.awt.Color(255, 190, 170));

        PlanetAPI rock = sys.addPlanet(ROCK, star, "Limen Abyssi I", "barren", 30f, 110f, 1900f, 90f);
        rock.getMarket().addCondition(Conditions.NO_ATMOSPHERE);
        rock.getMarket().addCondition(Conditions.VERY_COLD);
        rock.getMarket().addCondition(Conditions.LOW_GRAVITY);
        rock.getMarket().addCondition(Conditions.ORE_SPARSE);
        rock.getMarket().addCondition(Conditions.RARE_ORE_SPARSE);
        rock.getMarket().addCondition(Conditions.DARK);

        float giantOrbit = 4200f, giantPeriod = 260f, giantAngle = 200f;
        PlanetAPI giant = sys.addPlanet(GIANT, star, "Limen Abyssi II", "gas_giant", giantAngle, 330f, giantOrbit, giantPeriod);
        PlanetConditionGenerator.generateConditionsForPlanet(giant, StarAge.OLD);

        addTrojanField(sys, star, giantAngle + 60f, giantOrbit, giantPeriod, "L4 Field");
        addTrojanField(sys, star, giantAngle - 60f, giantOrbit, giantPeriod, "L5 Field");

        sys.autogenerateHyperspaceJumpPoints(true, true);
        sys.getMemoryWithoutUpdate().set(MemFlags.CLAIMING_FACTION, UAFSS_Ids.UAF);

        HyperspaceTerrainPlugin plugin = (HyperspaceTerrainPlugin) Misc.getHyperspaceTerrain().getPlugin();
        NebulaEditor editor = new NebulaEditor(plugin);
        float minRadius = plugin.getTileSize() * 2f;
        float radius = sys.getMaxRadiusInHyperspace();
        editor.clearArc(sys.getLocation().x, sys.getLocation().y, 0, radius + minRadius, 0, 360f);
        editor.clearArc(sys.getLocation().x, sys.getLocation().y, 0, radius + minRadius, 0, 360f, 0.25f);
        UAFSS_Util.log.info("UAFSS: Limen Abyssi created");
    }

    private static void addTrojanField(StarSystemAPI sys, SectorEntityToken star, float angle, float orbit, float period, String name) {
        SectorEntityToken field = sys.addTerrain(Terrain.ASTEROID_FIELD,
                new AsteroidFieldTerrainPlugin.AsteroidFieldParams(500f, 700f, 40, 60, 6f, 18f, name));
        field.setCircularOrbit(star, angle, orbit, period);
    }

    /** Charter of the Outer Veil ratified: the UAF drops its claim. */
    public static void revokeClaim() {
        StarSystemAPI sys = get();
        if (sys == null) return;
        // Misc.getClaimingFaction looks up this key first; an unknown faction id means "no claim".
        sys.getMemoryWithoutUpdate().set(MemFlags.CLAIMING_FACTION, "uafss_unclaimed");
    }

    /** Asteroid Field Cleanup: comm relay, sensor array and nav buoy slots (+2 stable points). */
    public static void addCleanupStablePoints() {
        StarSystemAPI sys = get();
        if (sys == null) return;
        if (sys.getMemoryWithoutUpdate().getBoolean("$uafss_cleanupDone")) return;
        PlanetAPI star = (PlanetAPI) sys.getEntityById(STAR);
        SectorEntityToken a = sys.addCustomEntity(null, null, Entities.STABLE_LOCATION, Factions.NEUTRAL);
        a.setCircularOrbitPointingDown(star, 260f, 4200f, 260f);
        SectorEntityToken b = sys.addCustomEntity(null, null, Entities.STABLE_LOCATION, Factions.NEUTRAL);
        b.setCircularOrbitPointingDown(star, 140f, 4200f, 260f);
        sys.getMemoryWithoutUpdate().set("$uafss_cleanupDone", true);
    }
}
