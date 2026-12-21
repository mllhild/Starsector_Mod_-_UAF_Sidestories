package uafss.exodus;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.FactionAPI;
import com.fs.starfarer.api.campaign.SectorEntityToken;
import com.fs.starfarer.api.campaign.comm.IntelInfoPlugin;
import com.fs.starfarer.api.impl.campaign.ids.Tags;
import com.fs.starfarer.api.impl.campaign.intel.BaseIntelPlugin;
import com.fs.starfarer.api.ui.SectorMapAPI;
import com.fs.starfarer.api.ui.TooltipMakerAPI;
import com.fs.starfarer.api.util.Misc;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;

import java.util.Set;

/** A fleet log entry for one Exodus site, added by the ss_exodus_sites console command for testing. */
public class ExodusSiteIntel extends BaseIntelPlugin {

    public static final String TAG = "Exodus sites";

    protected final String entityId;
    protected final String label;
    protected final String kind;

    public ExodusSiteIntel(String entityId, String kind, String label) {
        this.entityId = entityId;
        this.kind = kind;
        this.label = label;
    }

    public static boolean has(String entityId) {
        for (IntelInfoPlugin p : Global.getSector().getIntelManager().getIntel(ExodusSiteIntel.class)) {
            if (entityId.equals(((ExodusSiteIntel) p).entityId)) return true;
        }
        return false;
    }

    public static int clearAll() {
        int n = 0;
        for (IntelInfoPlugin p : Global.getSector().getIntelManager().getIntel(ExodusSiteIntel.class)) {
            ((ExodusSiteIntel) p).endImmediately();
            n++;
        }
        return n;
    }

    @Override
    protected String getName() {
        return label;
    }

    @Override
    public void createIntelInfo(TooltipMakerAPI info, ListInfoMode mode) {
        info.addPara(getName(), getTitleColor(mode), 0f);
        SectorEntityToken e = Global.getSector().getEntityById(entityId);
        if (e != null) {
            bullet(info);
            info.addPara(e.getContainingLocation().getNameWithLowercaseTypeShort(), 3f, getBulletColorForMode(mode));
            unindent(info);
        }
    }

    @Override
    public void createSmallDescription(TooltipMakerAPI info, float width, float height) {
        SectorEntityToken e = Global.getSector().getEntityById(entityId);
        info.addPara(label + ".", 10f);
        if (e == null) info.addPara("It is gone (destroyed or salvaged).", 10f, Misc.getGrayColor());
        else {
            info.addPara("Location: %s.", 10f, Misc.getHighlightColor(), e.getContainingLocation().getNameWithLowercaseType());
            if (e.isInHyperspace()) {
                info.addPara("Hyperspace coordinates: %s.", 3f, Misc.getHighlightColor(), uafss.debug.DebugInfo.xy(e.getLocation()));
            } else {
                info.addPara("Coordinates in the system: %s. The system lies at %s in hyperspace.", 3f, Misc.getHighlightColor(),
                        uafss.debug.DebugInfo.xy(e.getLocation()), uafss.debug.DebugInfo.xy(e.getLocationInHyperspace()));
            }
        }
        addDeleteButton(info, width, "Delete entry");
    }

    @Override
    public String getIcon() {
        return UAFSS_Util.sprite("emblem");
    }

    @Override
    public Set<String> getIntelTags(SectorMapAPI map) {
        Set<String> tags = super.getIntelTags(map);
        tags.add(Tags.INTEL_FLEET_LOG);
        tags.add(TAG);
        return tags;
    }

    @Override
    public SectorEntityToken getMapLocation(SectorMapAPI map) {
        return Global.getSector().getEntityById(entityId);
    }

    @Override
    public boolean shouldRemoveIntel() {
        return isEnded();
    }

    @Override
    public FactionAPI getFactionForUIColors() {
        FactionAPI uaf = Global.getSector().getFaction(UAFSS_Ids.UAF);
        return uaf != null ? uaf : Global.getSector().getPlayerFaction();
    }

    @Override
    public String getSortString() {
        return kind + " " + label;
    }
}
