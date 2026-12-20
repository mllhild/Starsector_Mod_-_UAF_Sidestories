package uafss.exodus;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.StarSystemAPI;
import com.fs.starfarer.api.util.Misc;
import org.lwjgl.util.vector.Vector2f;

/**
 * Geometry of the Long March: where the Abyss starts, how far a point is from it, and how far along the
 * clockwise march (rift on the north-eastern rim, then east, south and west to Aoi) a system lies.
 */
public final class Rim {
    private Rim() {}

    /** Systems closer than this to the Abyss count as "on the rim" (design: 5,000 units). */
    public static final float RIM_DISTANCE = 5000f;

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
            for (float d = 250f; d <= Math.min(max, best); d += 250f) {
                if (inAbyss(new Vector2f(p.x + dx * d, p.y + dy * d))) {
                    if (d < best) best = d;
                    break;
                }
            }
        }
        return best;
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
