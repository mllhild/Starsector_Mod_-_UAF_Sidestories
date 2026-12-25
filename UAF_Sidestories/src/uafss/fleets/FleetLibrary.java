package uafss.fleets;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.AICoreOfficerPlugin;
import com.fs.starfarer.api.campaign.CampaignFleetAPI;
import com.fs.starfarer.api.characters.MutableCharacterStatsAPI;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.combat.ShipVariantAPI;
import com.fs.starfarer.api.fleet.FleetMemberAPI;
import com.fs.starfarer.api.fleet.FleetMemberType;
import com.fs.starfarer.api.impl.campaign.DModManager;
import com.fs.starfarer.api.impl.campaign.events.OfficerManagerEvent;
import com.fs.starfarer.api.impl.campaign.fleets.FleetFactoryV3;
import com.fs.starfarer.api.impl.campaign.fleets.FleetParamsV3;
import com.fs.starfarer.api.impl.campaign.ids.FleetTypes;
import com.fs.starfarer.api.impl.campaign.ids.HullMods;
import com.fs.starfarer.api.impl.campaign.ids.Personalities;
import com.fs.starfarer.api.impl.campaign.ids.Ranks;
import com.fs.starfarer.api.impl.campaign.ids.Tags;
import com.fs.starfarer.api.loading.HullModSpecAPI;
import com.fs.starfarer.api.loading.VariantSource;
import com.fs.starfarer.api.util.Misc;
import org.apache.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import uafss.UAFSS_Ids;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Hand-written enemy fleets. Each is one file, data/fleets/[faction]/[size]dp - [type] - [behaviour].json, described in
 * data/fleets/README.md. Quest code asks for a faction, type and behaviour and gets the file whose size is closest to the
 * player's fleet:
 * <pre>CampaignFleetAPI f = FleetLibrary.createForPlayer(Factions.PIRATES, FleetLibrary.CARRIER, FleetLibrary.AGGRESSIVE, 1f, "Varga's Crew");</pre>
 */
public final class FleetLibrary {
    private FleetLibrary() {}

    private static final Logger log = Global.getLogger(FleetLibrary.class);

    public static final String DIR = "data/fleets/";

    /** Sizes in deployment points. The game can't list a folder, so a new size has to be added here. */
    public static final int[] SIZES = {15, 30, 45, 75, 120, 195};

    // fleet types
    public static final String MIXED = "mixed";
    public static final String BATTLESHIP_LINE = "battleship line";
    public static final String SCOUT = "scout";
    public static final String CARRIER = "carrier";
    public static final String ASSAULT = "assault";
    public static final String[] TYPES = {MIXED, BATTLESHIP_LINE, SCOUT, CARRIER, ASSAULT};

    // behaviours
    public static final String RECKLESS = "reckless";
    public static final String AGGRESSIVE = "aggressive";
    public static final String STANDARD = "standard";
    public static final String TIMID = "timid";
    public static final String[] BEHAVIOURS = {STANDARD, AGGRESSIVE, RECKLESS, TIMID};

    /** Highest s-mods and d-mods one ship can get. */
    private static final int MAX_SMODS = 3, MAX_DMODS = 5;

    // ------------------------------------------------------------------ choosing a file

    /** Deployment points of the player's combat ships, without civilian and mothballed ones. */
    public static float playerDP() {
        CampaignFleetAPI pf = Global.getSector().getPlayerFleet();
        if (pf == null) return 0f;
        float dp = 0f;
        for (FleetMemberAPI m : pf.getFleetData().getMembersListCopy()) {
            if (m.isFighterWing() || m.isCivilian() || m.isMothballed()) continue;
            dp += m.getDeploymentPointsCost();
        }
        return dp;
    }

    /** The size in SIZES closest to dp; of two equally close, the larger. */
    public static int closestSize(float dp) {
        int best = SIZES[0];
        for (int s : SIZES) if (Math.abs(s - dp) <= Math.abs(best - dp)) best = s;
        return best;
    }

    public static String path(String faction, int size, String type, String behaviour) {
        return DIR + faction + "/" + size + "dp - " + type + " - " + behaviour + ".json";
    }

    /**
     * A fleet sized to the player's. strength 1 is an even match, 0.5 half the player's deployment points, 1.5 half as many
     * again. Returns null if the library has nothing usable for the faction, so callers can fall back to a generated fleet.
     */
    public static CampaignFleetAPI createForPlayer(String faction, String type, String behaviour, float strength, String name) {
        return create(faction, closestSize(playerDP() * strength), type, behaviour, name, null);
    }

    /** A fleet of a given size, whatever the player has. The caller places it. */
    public static CampaignFleetAPI create(String faction, int size, String type, String behaviour, String name, Random random) {
        JSONObject def = find(faction, size, type, behaviour);
        if (def == null) {
            log.warn("No fleet file for " + path(faction, size, type, behaviour) + " or anything close to it");
            return null;
        }
        try {
            return build(def, faction, behaviour, name, random == null ? new Random() : random);
        } catch (JSONException e) {
            log.error("Fleet file is missing something: " + path(faction, size, type, behaviour), e);
            return null;
        }
    }

    /**
     * The file asked for or, when it does not exist, the nearest: another behaviour of the same size and type (officers
     * still get the behaviour asked for), then the next smaller and larger sizes, then the mixed fleets.
     */
    private static JSONObject find(String faction, int size, String type, String behaviour) {
        List<Integer> sizes = new ArrayList<>();
        for (int s : SIZES) sizes.add(s);
        sizes.sort((a, b) -> Math.abs(a - size) - Math.abs(b - size));
        String[] types = MIXED.equals(type) ? new String[]{MIXED} : new String[]{type, MIXED};
        for (String t : types) {
            for (int s : sizes) {
                JSONObject def = load(path(faction, s, t, behaviour));
                if (def != null) return def;
                for (String b : BEHAVIOURS) {
                    def = b.equals(behaviour) ? null : load(path(faction, s, t, b));
                    if (def != null) return def;
                }
            }
        }
        return null;
    }

    private static JSONObject load(String path) {
        try {
            return Global.getSettings().loadJSON(path, UAFSS_Ids.MOD_ID);
        } catch (JSONException e) {
            log.error("Fleet file is not valid JSON: " + path, e);
        } catch (Exception e) {
            log.info("No fleet file " + path); // the game throws a RuntimeException for a missing file
        }
        return null;
    }

    // ------------------------------------------------------------------ building the fleet

    private static CampaignFleetAPI build(JSONObject def, String faction, String behaviour, String name, Random random) throws JSONException {
        CampaignFleetAPI fleet = FleetFactoryV3.createEmptyFleet(faction, FleetTypes.PATROL_MEDIUM, null);
        if (name != null) {
            fleet.setName(name);
            fleet.setNoFactionInName(true);
        }
        List<FleetMemberAPI> ships = new ArrayList<>();
        JSONArray list = def.getJSONArray("ships");
        for (int i = 0; i < list.length(); i++) {
            JSONObject s = list.getJSONObject(i);
            String variant = s.getString("variant");
            if (!Global.getSettings().doesVariantExist(variant)) {
                log.error("Fleet file for " + faction + " names a variant that does not exist: " + variant);
                continue;
            }
            for (int n = 0; n < s.optInt("count", 1); n++) {
                FleetMemberAPI m = Global.getFactory().createFleetMember(FleetMemberType.SHIP, variant);
                // its own copy, or the s-mods and d-mods would change the stock variant
                ShipVariantAPI v = m.getVariant().clone();
                v.setSource(VariantSource.REFIT);
                m.setVariant(v, false, false);
                fleet.getFleetData().addFleetMember(m);
                m.setShipName(fleet.getFaction().pickRandomShipName(random));
                ships.add(m);
            }
        }
        if (ships.isEmpty()) return null;

        addOfficers(fleet, ships, def.getJSONObject("officers"), behaviour, random);
        int[] sMods = spread(def.optDouble("averageSMods", 0), ships.size(), MAX_SMODS, random);
        int[] dMods = spread(def.optDouble("averageDMods", 0), ships.size(), MAX_DMODS, random);
        for (int i = 0; i < ships.size(); i++) {
            ShipVariantAPI v = ships.get(i).getVariant();
            addSMods(v, sMods[i]);
            int add = dMods[i] - DModManager.getNumDMods(v);
            if (add > 0) {
                DModManager.setDHull(v);
                DModManager.addDMods(v, true, add, random);
            }
            ships.get(i).setVariant(v, false, true);
        }

        fleet.setInflater(null); // the variants are final: no autofit when the player comes near
        fleet.getFleetData().setSyncNeeded();
        fleet.getFleetData().syncIfNeeded();
        for (FleetMemberAPI m : ships) m.getRepairTracker().setCR(m.getRepairTracker().getMaxCR());
        return fleet;
    }

    /** Whole numbers for n ships that add up to the average, at most max each. */
    private static int[] spread(double average, int n, int max, Random random) {
        int[] out = new int[n];
        int total = (int) Math.round(Math.max(0, Math.min(max, average)) * n);
        int each = total / n;
        for (int i = 0; i < n; i++) out[i] = each;
        for (int left = total - each * n; left > 0; ) {
            int i = random.nextInt(n);
            if (out[i] > each) continue;
            out[i]++;
            left--;
        }
        return out;
    }

    /** Builds the variant's own dearest hullmods in, as a player would, and spends the points that frees on vents and capacitors. */
    private static void addSMods(ShipVariantAPI v, int count) {
        for (int n = v.getSMods().size(); n < count; n++) {
            HullModSpecAPI pick = null;
            for (String id : v.getNonBuiltInHullmods()) {
                HullModSpecAPI spec = Global.getSettings().getHullModSpec(id);
                if (spec == null || spec.hasTag(Tags.HULLMOD_NO_BUILD_IN) || spec.hasTag(Tags.HULLMOD_DMOD)) continue;
                if (v.getPermaMods().contains(id)) continue;
                if (pick == null || spec.getCostFor(v.getHullSize()) > pick.getCostFor(v.getHullSize())) pick = spec;
            }
            String id = pick != null ? pick.getId() : v.hasHullMod(HullMods.REINFORCEDHULL) ? null : HullMods.REINFORCEDHULL;
            if (id == null) return;
            v.removeMod(id);
            v.addPermaMod(id, true);
        }
        int max;
        switch (v.getHullSize()) {
            case CAPITAL_SHIP: max = 50; break;
            case CRUISER: max = 30; break;
            case DESTROYER: max = 20; break;
            default: max = 10;
        }
        int spare = count > 0 ? v.getUnusedOP((MutableCharacterStatsAPI) null) : 0;
        int vents = Math.max(0, Math.min(spare, max - v.getNumFluxVents()));
        int caps = Math.max(0, Math.min(spare - vents, max - v.getNumFluxCapacitors()));
        if (vents > 0) v.setNumFluxVents(v.getNumFluxVents() + vents);
        if (caps > 0) v.setNumFluxCapacitors(v.getNumFluxCapacitors() + caps);
    }

    // ------------------------------------------------------------------ officers

    /** Officers take ships in file order; the first ship is the flagship and gets the commander, who has the highest level. */
    private static void addOfficers(CampaignFleetAPI fleet, List<FleetMemberAPI> ships, JSONObject def, String behaviour, Random random)
            throws JSONException {
        String type = def.optString("type", "human");
        int count = Math.min(def.optInt("count", 1), ships.size());
        int[] levels = levels(def.optDouble("averageLevel", 1), count);
        String personality = personality(behaviour);
        for (int i = 0; i < count; i++) {
            FleetMemberAPI m = ships.get(i);
            PersonAPI p;
            if ("human".equals(type)) {
                p = OfficerManagerEvent.createOfficer(fleet.getFaction(), levels[i], FleetFactoryV3.getSkillPrefForShip(m),
                        false, fleet, true, true, -1, random);
                if (i == 0) {
                    p.setRankId(Ranks.SPACE_COMMANDER);
                    p.setPostId(Ranks.POST_FLEET_COMMANDER);
                    FleetFactoryV3.addCommanderSkills(p, fleet, (FleetParamsV3) null, random);
                }
            } else {
                String core = core(type, levels[i]);
                AICoreOfficerPlugin plugin = Misc.getAICoreOfficerPlugin(core);
                if (plugin == null) {
                    log.error("No officer for AI core " + core + " (officer type " + type + ")");
                    continue;
                }
                p = plugin.createPerson(core, fleet.getFaction().getId(), random);
            }
            p.setPersonality(personality);
            m.setCaptain(p);
            if (i == 0) {
                fleet.setCommander(p);
                fleet.getFleetData().setFlagship(m);
            }
        }
        if (count == 0) fleet.getFleetData().setFlagship(ships.get(0));
        // ships without an officer fight by the faction's doctrine
    }

    /** Levels that add up to the average, in descending order, one level either side of it when there are enough officers. */
    private static int[] levels(double average, int count) {
        int[] out = new int[count];
        if (count == 0) return out;
        int total = (int) Math.round(average * count);
        for (int i = 0; i < count; i++) out[i] = total / count + (i < total % count ? 1 : 0);
        for (int i = 0; i < count / 3; i++) {
            if (out[count - 1 - i] <= 1) continue;
            out[i]++;
            out[count - 1 - i]--;
        }
        for (int i = 0; i < count; i++) out[i] = Math.max(1, out[i]);
        return out;
    }

    /** AI cores come in three levels: gamma 3, beta 5, alpha 7. */
    private static String core(String type, int level) {
        int tier = level <= 3 ? 0 : level <= 5 ? 1 : 2;
        if ("neuko_core".equals(type)) return new String[]{"uaf_courtesan_core", "uaf_princess_core", "uaf_crown_princess_core"}[tier];
        return new String[]{"gamma_core", "beta_core", "alpha_core"}[tier];
    }

    private static String personality(String behaviour) {
        switch (behaviour) {
            case RECKLESS: return Personalities.RECKLESS;
            case AGGRESSIVE: return Personalities.AGGRESSIVE;
            case TIMID: return Personalities.TIMID;
            default: return Personalities.STEADY;
        }
    }
}
