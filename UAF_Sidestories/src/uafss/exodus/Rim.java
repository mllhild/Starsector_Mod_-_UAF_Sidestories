package uafss.exodus;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.StarSystemAPI;
import com.fs.starfarer.api.util.Misc;
import org.lwjgl.util.vector.Vector2f;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Geometry of the Long March: where the Abyss starts, how far a point is from it, and how far along the
 * clockwise march (rift on the north-eastern rim, then east, south and west to Aoi) a system lies.
 */
public final class Rim {
    private Rim() {}

    /**
     * Width of the rim band (design: 5,000 units). Issue 25: the procgen sector leaves about 10,000 units of empty
     * space before the map edge, so almost no system lies within 5,000 of the Abyss itself and no Nexus spawned.
     * The band is now measured from the outermost systems in each direction (see rimSystems).
     */
    public static final float RIM_DISTANCE = 5000f;
    /** How far abyssDistance looks when measuring the band. */
    public static final float FAR = 40000f;
    /** Angular sectors used to find the outermost systems. */
    public static final float SECTOR_DEG = 15f;

    public static boolean inAbyss(Vector2f p) {
        return Misc.getAbyssalDepth(p) > 0f;
    }

    /**
     * Distance from p to the nearest abyssal point, sampled along 16 rays in 250-unit steps.
     * Returns max + 1 when there is none within max.
     */
    public static float abyssDistance(Vector2f p, float max) {
        if (inAbyss(p)) return 0f;
        float best = max + 1f;
        for (int i = 0; i < 16; i++) {
            float a = (float) Math.toRadians(i * 22.5f);
            float dx = (float) Math.cos(a), dy = (float) Math.sin(a);
            for (float d = 250f; d <= Math.min(max, best); d += (d < 6000f ? 250f : 500f)) {
                if (inAbyss(new Vector2f(p.x + dx * d, p.y + dy * d))) {
                    if (d < best) best = d;
                    break;
                }
            }
        }
        return best;
    }

    /**
     * The rim systems among the candidates, with their distance to the Abyss: a system is on the rim when it is
     * within RIM_DISTANCE of the Abyss, or within RIM_DISTANCE of the outermost candidate in its direction
     * (15-degree sectors around the Sector's centre, smoothed with the neighbouring sectors).
     */
    public static Map<StarSystemAPI, Float> rimSystems(Collection<StarSystemAPI> candidates) {
        int bins = (int) (360f / SECTOR_DEG);
        float[] min = new float[bins];
        java.util.Arrays.fill(min, Float.MAX_VALUE);
        Map<StarSystemAPI, Float> dist = new HashMap<>();
        for (StarSystemAPI s : candidates) {
            float d = abyssDistance(s.getLocation(), FAR);
            dist.put(s, d);
            int b = bin(s.getLocation(), bins);
            if (d < min[b]) min[b] = d;
        }
        Map<StarSystemAPI, Float> out = new HashMap<>();
        for (Map.Entry<StarSystemAPI, Float> e : dist.entrySet()) {
            int b = bin(e.getKey().getLocation(), bins);
            float edge = Math.min(min[b], Math.min(min[(b + 1) % bins], min[(b + bins - 1) % bins]));
            float d = e.getValue();
            if (d > FAR) continue;
            if (d <= RIM_DISTANCE || d <= edge + RIM_DISTANCE) out.put(e.getKey(), d);
        }
        return out;
    }

    static int bin(Vector2f p, int bins) {
        return Math.min(bins - 1, (int) (angleOf(p) / SECTOR_DEG));
    }

    /** Walks from the centre of the Sector towards an angle until the Abyss starts, then backs off by margin. */
    public static Vector2f pointNearRim(float angleDeg, float margin) {
        float w = Global.getSettings().getFloat("sectorWidth");
        float h = Global.getSettings().getFloat("sectorHeight");
        float max = (float) Math.sqrt(w * w + h * h);
        float a = (float) Math.toRadians(angleDeg);
        float dx = (float) Math.cos(a), dy = (float) Math.sin(a);
        float edge = -1f;
        for (float d = 2000f; d < max; d += 200f) {
            if (inAbyss(new Vector2f(dx * d, dy * d))) {
                edge = d;
                break;
            }
        }
        if (edge < 0) edge = Math.min(w, h) * 0.45f;
        float d = Math.max(2000f, edge - margin);
        return new Vector2f(dx * d, dy * d);
    }

    public static float angleOf(Vector2f p) {
        return Misc.normalizeAngle(Misc.getAngleInDegrees(new Vector2f(0, 0), p));
    }

    /**
     * Position along the march: 0 at the rift, 1 at Aoi, following the rim clockwise (decreasing angle).
     * Negative when the point lies outside that sweep.
     */
    public static float marchT(Vector2f p, float riftAngle, float aoiAngle) {
        float span = Misc.normalizeAngle(riftAngle - aoiAngle);
        if (span < 1f) span = 360f;
        float off = Misc.normalizeAngle(riftAngle - angleOf(p));
        if (off > span) return -1f;
        return off / span;
    }

    public static Vector2f hyperLoc(StarSystemAPI s) {
        return s.getLocation();
    }
}
