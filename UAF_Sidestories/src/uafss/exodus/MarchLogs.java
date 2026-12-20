package uafss.exodus;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Short, half-corrupted log entries left along the Long March. Story logs (m01..m13) are spread along the route
 * in order; the others are generic and can repeat. "[...]" marks corrupted data. Keep them short.
 */
public final class MarchLogs {
    private MarchLogs() {}

    public static final class Log {
        public final String id, title, text;
        public final float t;      // where along the march a story log belongs; -1 for generic logs
        Log(String id, float t, String title, String text) { this.id = id; this.t = t; this.title = title; this.text = text; }
    }

    public static final Map<String, Log> ALL = new LinkedHashMap<>();

    private static void add(String id, float t, String title, String text) {
        ALL.put(id, new Log(id, t, title, text));
    }

    static {
        // ---- the march in order
        add("m01", 0.02f, "Fleet log, three days after the Crossing",
                "\"[...] the opening is smaller again. Engineering swears it's our drives tearing at it. The supply fleet squeezed through. Nothing else will. [...]\"");
        add("m02", 0.08f, "UAFS Hanami, navigation log",
                "\"Storm front out of nothing. Lost contact with four ships. Hyperspace is not the sea they taught us about. [...]\"");
        add("m03", 0.15f, "Flag bridge, recorded order",
                "\"Turn north, back to the edge. The datapads from the black site show stars, not storms. We fly by the edge until we learn. [...]\"");
        add("m04", 0.24f, "Scout report, partial",
                "\"Habitable world, breathable air [...] cyan ships in orbit. They did not hail. They did not stop. Two scouts lost.\"");
        add("m05", 0.32f, "Personal log, sensor officer",
                "\"The station over the second world is broken open, and it is still more than we could ever kill. What fought a war like that? I hope it's gone. [...]\"");
        add("m06", 0.40f, "Quartermaster's ledger",
                "\"Rations cut to two-thirds. The galley on the Cherry Vanguard is baking sweet bread from [...] It keeps the crews quiet. Order more sugar.\"");
        add("m07", 0.47f, "Escort log, sealed ship 7",
                "\"Sealed ship 7 is not answering. Reactor [...] We were told it carried weapons of last resort. Why would weapons need life support?\"");
        add("m08", 0.55f, "Fleet log, day 40 at anchor",
                "\"Still holding for Scout Group Lark. The Queen will not leave without them. Fuel reserves at [...]\"");
        add("m09", 0.62f, "Recorded order from the flagship",
                "\"We move at 0600. Scout Group Lark is listed as lost. The Queen read the order herself. Her voice held until the last line. [...]\"");
        add("m10", 0.70f, "UAFS Tsubame, captain's log",
                "\"Half my bridge crew is down with [...] The Neukos have taken the watch. They don't complain. They sing while they work.\"");
        add("m11", 0.78f, "Fleet log, the southern rim",
                "\"Every world we can reach has the cyan ships, or nothing. The fleet is half what crossed. [...] Command still says we have a destination.\"");
        add("m12", 0.86f, "Navigation log",
                "\"The datapad calls the next star Limen Abyssi. Nothing there either. Brown dwarf, rocks, gas. [...] We can't keep going much longer.\"");
        add("m13", 0.93f, "Last log aboard UAFS Mizore",
                "\"Command calls it a Hail Mary: south-east, into the storms. If anyone reads this, that's where we went. [...]\"");

        // ---- generic, by kind
        add("engine", -1f, "Drive core failure",
                "\"Drive core failing. The star has us. Ejecting the logs. Long live the Queen. [...]\"");
        add("fuelA", -1f, "Out of fuel",
                "\"Tanks dry. The fleet couldn't turn back for us. Taking the shuttles to the moons to look for volatiles. If we find enough, we follow. If not [...]\"");
        add("fuelB", -1f, "Out of fuel",
                "\"Tanks dry. We drew lots for the last shuttle and I lost. It's quiet now. The stars here are very beautiful.\"");
        add("hyper", -1f, "Distress loop",
                "\"[...] storm threw us off the line. We can see the fleet's running lights. They can't see us. [...]\"");
        add("abyss", -1f, "Distress loop, very weak",
                "\"We are at the edge. Past it there is nothing, not even storms. Holding here, hoping someone looks back.\"");
        add("outpost", -1f, "Outpost log",
                "\"Ice and ore for a month, the survey said. The fleet moved on without us. We packed up when the cyan ships came. [...]\"");
        add("ark", -1f, "Sealed ship manifest, partial",
                "\"Pods: 1,200. Pod failures: [...] Medical note: no organ recovery from failed pods, by order of the flag bridge. [...]\"");
        add("scout", -1f, "Scout Kite-3, final report",
                "\"I pushed too deep. Not enough fuel to rejoin the fleet. Sending everything I have on the next burst. Don't wait for me. Tell the Queen the way north of here is clear.\"");
        add("buoyIntact", -1f, "Auroran navigation buoy",
                "\"Habitable. Hostile automated defences. Lost two scouts. Continuing.\"");
        add("buoyDamaged", -1f, "Auroran navigation buoy",
                "\"Habitable. Station damaged but active. What breaks a thing like that? Avoid. Continuing.\"");
    }

    public static Log get(String id) {
        return id == null ? null : ALL.get(id);
    }
}
