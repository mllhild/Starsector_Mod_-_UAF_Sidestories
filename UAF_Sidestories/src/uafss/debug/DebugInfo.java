package uafss.debug;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.CampaignFleetAPI;
import com.fs.starfarer.api.campaign.LocationAPI;
import com.fs.starfarer.api.campaign.SectorEntityToken;
import com.fs.starfarer.api.campaign.StarSystemAPI;
import com.fs.starfarer.api.campaign.rules.MemoryAPI;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.util.Misc;
import org.lwjgl.util.vector.Vector2f;
import uafss.UAFSS_Util;
import uafss.exodus.ExodusData;
import uafss.exodus.NeukoRescue;
import uafss.exodus.Rim;
import uafss.exodus.RiftSystem;
import uafss.inari.Connections;
import uafss.inari.InariStory;
import uafss.quests.InariQuestIntel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Text reports for testing (issue 25): every questline flag and variable, the player's position in normal space
 * and hyperspace, and every site the Exodus edits spawned with its location. Used by the ss_flags, ss_where and
 * ss_exodus_list console commands; each report is also written to starsector.log.
 */
public final class DebugInfo {
    private DebugInfo() {}

    // ------------------------------------------------------------------ flags and variables

    /** Every $uafss... key in global (sector) memory, sorted, optionally filtered by a substring. */
    public static String flags(String filter) {
        String f = filter == null ? "" : filter.trim().toLowerCase();
        MemoryAPI mem = Global.getSector().getMemoryWithoutUpdate();
        Map<String, String> sorted = new TreeMap<>();
        for (String key : mem.getKeys()) {
            if (!key.startsWith("$uafss")) continue;
            if (!f.isEmpty() && !key.toLowerCase().contains(f)) continue;
            Object v = mem.get(key);
            String val;
            if (key.startsWith("$uafss_t_") && v instanceof Long) {
                val = String.format("%.1f days ago", Global.getSector().getClock().getElapsedDaysSince((Long) v));
            } else if (v instanceof List) {
                val = "list of " + ((List<?>) v).size();
            } else {
                val = String.valueOf(v);
            }
            float exp = mem.getExpire(key);
            if (exp > 0) val += " (expires in " + String.format("%.1f", exp) + " days)";
            sorted.put(key, val);
        }
        StringBuilder b = new StringBuilder();
        if (f.isEmpty()) b.append(summary()).append("\n");
        b.append("Global memory, ").append(sorted.size()).append(" keys").append(f.isEmpty() ? "" : " matching \"" + f + "\"").append(":\n");
        for (Map.Entry<String, String> e : sorted.entrySet()) b.append("  ").append(e.getKey()).append(" = ").append(e.getValue()).append("\n");
        return log(b.toString());
    }

    /** A short summary of the questline state. */
    public static String summary() {
        StringBuilder b = new StringBuilder("=== UAF Sidestories state ===\n");
        PersonAPI inari = UAFSS_Util.inari();
        b.append("Inari: state ").append(InariStory.state())
                .append(", importance ").append(InariStory.importance())
                .append(", relationship ").append(String.format("%.0f", UAFSS_Util.rel(inari)))
                .append(" (").append(Connections.relTier(UAFSS_Util.rel(inari))).append(")")
                .append(", Connections ").append(Connections.get()).append(" (").append(Connections.tier(Connections.get())).append(")\n");
        b.append("  market ").append(InariStory.currentMarket() != null ? InariStory.currentMarket().getName() : "none")
                .append(", admin of ").append(InariStory.adminMarket() != null ? InariStory.adminMarket().getName() : "none")
                .append(", level ").append(inari != null ? inari.getStats().getLevel() : 0)
                .append(", in an officer slot: ").append(inari != null && UAFSS_Util.pf() != null && UAFSS_Util.pf().getFleetData().getOfficerData(inari) != null)
                .append(", admin pool: ").append(InariStory.isPlayerAdmin()).append("\n");
        List<String> quests = new ArrayList<>();
        for (InariQuestIntel q : InariQuestIntel.active()) quests.add(q.questId + "=" + q.status);
        Collections.sort(quests);
        b.append("Inari quests open: ").append(quests.isEmpty() ? "none" : String.join(", ", quests)).append("\n");
        b.append("Exodus stages: ");
        for (String q : new String[]{"aer", "cook", "cloak", "lastMoment", "auditor", "ears", "survivors",
                "lark", "sealed", "hoard", "song", "return"}) {
            b.append(q).append("=").append(UAFSS_Util.getStr("uafss_ex_" + q, "none"));
            String end = UAFSS_Util.getStr("uafss_ex_" + q + "_end", "");
            if (!end.isEmpty()) b.append("(").append(end).append(")");
            b.append(" ");
        }
        b.append("\nNeuko rescues: ");
        for (String q : NeukoRescue.SPECS.keySet()) {
            String end = UAFSS_Util.getStr("uafss_ex_" + q + "_end", "");
            b.append(q).append("=").append(UAFSS_Util.getStr("uafss_ex_" + q, "none")).append(end.isEmpty() ? "" : "(" + end + ")").append(" ");
        }
        b.append("\n");
        return b.toString();
    }

    // ------------------------------------------------------------------ position

    /** Where the player is: location, local and hyperspace coordinates, distance to the Abyss and the march. */
    public static String where() {
        CampaignFleetAPI pf = Global.getSector().getPlayerFleet();
        if (pf == null) return "No player fleet.";
        StringBuilder b = new StringBuilder("=== Your position ===\n");
        LocationAPI loc = pf.getContainingLocation();
        Vector2f hyper = pf.getLocationInHyperspace();
        if (pf.isInHyperspace()) {
            b.append("In hyperspace at ").append(xy(pf.getLocation())).append("\n");
            StarSystemAPI near = nearestSystem(hyper);
            if (near != null) b.append("Nearest system: ").append(near.getName()).append(", ")
                    .append(String.format("%.1f", Misc.getDistanceLY(hyper, near.getLocation()))).append(" ly (")
                    .append(String.format("%.0f", Misc.getDistance(hyper, near.getLocation()))).append(" units)\n");
        } else {
            b.append("In ").append(loc.getNameWithLowercaseType()).append(" at local ").append(xy(pf.getLocation())).append("\n");
            b.append("System position in hyperspace: ").append(xy(hyper)).append("\n");
            SectorEntityToken closest = null;
            float best = Float.MAX_VALUE;
            for (SectorEntityToken e : loc.getAllEntities()) {
                if (e == pf || e instanceof CampaignFleetAPI || e.getName() == null) continue;
                float d = Misc.getDistance(pf.getLocation(), e.getLocation());
                if (d < best) { best = d; closest = e; }
            }
            if (closest != null) b.append("Closest object: ").append(closest.getName()).append(" (").append(String.format("%.0f", best)).append(" units)\n");
        }
        b.append("Abyssal depth here: ").append(String.format("%.2f", Misc.getAbyssalDepth(hyper)))
                .append(", distance to the Abyss: ").append(abyssText(hyper)).append("\n");
        Float t = marchT(hyper);
        if (t != null) b.append("Long March position: ").append(t < 0 ? "outside the march" : String.format("%.2f (0 = rift, 1 = Aoi)", t)).append("\n");
        return log(b.toString());
    }

    // ------------------------------------------------------------------ Exodus sites

    /** Every spawned Exodus site of a kind ("all", a kind, "hyper" for everything in hyperspace), with its location. */
    public static String sites(String filter) {
        if (!ExodusData.exists()) return "No Exodus data in this save.";
        String f = filter == null || filter.trim().isEmpty() ? "all" : filter.trim().toLowerCase();
        CampaignFleetAPI pf = Global.getSector().getPlayerFleet();
        Vector2f me = pf != null ? pf.getLocationInHyperspace() : new Vector2f();
        List<String> lines = new ArrayList<>();
        int gone = 0;
        for (ExodusData.Site s : ExodusData.get().sites) {
            SectorEntityToken e = s.entity();
            boolean inHyper = e != null && e.isInHyperspace();
            boolean match = "all".equals(f) || f.equals(s.kind.toLowerCase()) || ("hyper".equals(f) && inHyper);
            if (!match) continue;
            if (e == null) { gone++; continue; }
            String where = inHyper ? "hyperspace " + xy(e.getLocation()) : e.getContainingLocation().getName() + " local " + xy(e.getLocation())
                    + ", system at " + xy(e.getLocationInHyperspace());
            String dist = String.format("%.1f ly", Misc.getDistanceLY(me, e.getLocationInHyperspace()));
            lines.add(String.format("[%s] %s | %s | %s from you%s", s.kind, s.label, where, dist,
                    e.getMemoryWithoutUpdate().getBoolean("$uafss_logRead") ? " | log read" : ""));
        }
        StringBuilder b = new StringBuilder("=== Exodus sites (" + f + "): " + lines.size() + " ===\n");
        for (String l : lines) b.append(l).append("\n");
        if (gone > 0) b.append(gone).append(" sites no longer exist (salvaged or destroyed).\n");
        return log(b.toString());
    }

    // ------------------------------------------------------------------ helpers

    public static String xy(Vector2f v) {
        return String.format("(%.0f, %.0f)", v.x, v.y);
    }

    static String abyssText(Vector2f p) {
        float d = Rim.abyssDistance(p, 40000f);
        return d > 40000f ? "over 40,000 units" : String.format("%.0f units", d);
    }

    static Float marchT(Vector2f p) {
        StarSystemAPI rift = RiftSystem.get();
        SectorEntityToken aoi = Global.getSector().getEntityById(uafss.UAFSS_Ids.UAF_NEW_AURORA);
        if (rift == null || aoi == null) return null;
        return Rim.marchT(p, Rim.angleOf(rift.getLocation()), Rim.angleOf(aoi.getLocationInHyperspace()));
    }

    static StarSystemAPI nearestSystem(Vector2f p) {
        StarSystemAPI best = null;
        float bd = Float.MAX_VALUE;
        for (StarSystemAPI s : Global.getSector().getStarSystems()) {
            float d = Misc.getDistance(p, s.getLocation());
            if (d < bd) { bd = d; best = s; }
        }
        return best;
    }

    static String log(String s) {
        UAFSS_Util.log.info("\n" + s);
        return s;
    }
}
