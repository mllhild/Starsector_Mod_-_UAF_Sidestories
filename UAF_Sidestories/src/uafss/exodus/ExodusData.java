package uafss.exodus;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.SectorEntityToken;

import java.util.ArrayList;
import java.util.List;

/**
 * Everything the Exodus sector edits placed, kept in the save's persistent data.
 * The console command ss_exodus_sites reads the site list to put every place in the fleet log.
 */
public class ExodusData {

    public static final String KEY = "uafss_exodus_data";

    /** One placed thing the player can find. */
    public static class Site {
        public String entityId;
        public String kind;      // rift, ruins, memorial, beacon, nexus, wreck, hyperwreck, abyss, debris, crate, ark, outpost, buoy, scout, survivors, lane
        public String label;
        public float t;          // position along the Long March, 0 at the rift, 1 at Aoi

        public Site(String entityId, String kind, String label, float t) {
            this.entityId = entityId;
            this.kind = kind;
            this.label = label;
            this.t = t;
        }

        public SectorEntityToken entity() {
            return entityId == null ? null : Global.getSector().getEntityById(entityId);
        }
    }

    public String riftSystemId;
    public String riftId;
    public String ruinsId;
    public String survivorPlanetId;
    public final List<Site> sites = new ArrayList<>();
    public final List<String> nexusSystems = new ArrayList<>();
    public int logsPlaced;

    public static ExodusData get() {
        Object o = Global.getSector().getPersistentData().get(KEY);
        if (o instanceof ExodusData) return (ExodusData) o;
        ExodusData d = new ExodusData();
        Global.getSector().getPersistentData().put(KEY, d);
        return d;
    }

    public static boolean exists() {
        return Global.getSector().getPersistentData().get(KEY) instanceof ExodusData;
    }

    public Site add(SectorEntityToken e, String kind, String label, float t) {
        if (e == null) return null;
        Site s = new Site(e.getId(), kind, label, t);
        sites.add(s);
        return s;
    }

    public void remove(String entityId) {
        sites.removeIf(s -> entityId.equals(s.entityId));
    }
}
