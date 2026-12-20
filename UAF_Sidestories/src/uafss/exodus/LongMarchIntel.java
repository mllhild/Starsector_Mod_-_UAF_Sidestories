package uafss.exodus;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.FactionAPI;
import com.fs.starfarer.api.campaign.TextPanelAPI;
import com.fs.starfarer.api.campaign.comm.IntelInfoPlugin;
import com.fs.starfarer.api.impl.campaign.ids.Tags;
import com.fs.starfarer.api.impl.campaign.intel.BaseIntelPlugin;
import com.fs.starfarer.api.ui.SectorMapAPI;
import com.fs.starfarer.api.ui.TooltipMakerAPI;
import com.fs.starfarer.api.util.Misc;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** "The Long March": every march log the player has found, in march order, in the Story tab. */
public class LongMarchIntel extends BaseIntelPlugin {

    protected final List<String> found = new ArrayList<>();

    public static LongMarchIntel get() {
        for (IntelInfoPlugin p : Global.getSector().getIntelManager().getIntel(LongMarchIntel.class)) {
            return (LongMarchIntel) p;
        }
        return null;
    }

    /** Records a log; returns false if it was already known (generic logs are recorded once per kind). */
    public static boolean record(String logId, TextPanelAPI text) {
        if (MarchLogs.get(logId) == null) return false;
        LongMarchIntel intel = get();
        boolean isNew = intel == null;
        if (intel == null) {
            intel = new LongMarchIntel();
            Global.getSector().getIntelManager().addIntel(intel, true);
        }
        if (intel.found.contains(logId)) return false;
        intel.found.add(logId);
        intel.found.sort((a, b) -> Float.compare(order(a), order(b)));
        if (text != null) {
            text.setFontSmallInsignia();
            text.addPara("Added to the Long March log in the intel screen (" + intel.storyCount() + " of 13 march entries found).",
                    Misc.getGrayColor());
            text.setFontInsignia();
        }
        if (isNew) intel.setNew(true);
        return true;
    }

    private static float order(String id) {
        MarchLogs.Log l = MarchLogs.get(id);
        return l == null || l.t < 0 ? 2f : l.t;
    }

    public int storyCount() {
        int n = 0;
        for (String id : found) {
            MarchLogs.Log l = MarchLogs.get(id);
            if (l != null && l.t >= 0) n++;
        }
        return n;
    }

    @Override
    protected String getName() {
        return "The Long March";
    }

    @Override
    public void createIntelInfo(TooltipMakerAPI info, ListInfoMode mode) {
        info.addPara(getName(), getTitleColor(mode), 0f);
        bullet(info);
        info.addPara("%s of 13 march logs found", 3f, getBulletColorForMode(mode), Misc.getHighlightColor(), "" + storyCount());
        unindent(info);
    }

    @Override
    public void createSmallDescription(TooltipMakerAPI info, float width, float height) {
        float opad = 10f;
        info.addPara("Logs recovered from the trail the Auroran fleet left on its way from the rift to Aoi. "
                + "Most are corrupted; the fleet's own recorders were never meant to last this long.", opad);
        Color h = Misc.getHighlightColor();
        for (String id : found) {
            MarchLogs.Log l = MarchLogs.get(id);
            if (l == null) continue;
            info.addPara(l.title, h, opad);
            info.addPara(l.text, 3f);
        }
    }

    @Override
    public String getIcon() {
        return UAFSS_Util.sprite("emblem");
    }

    @Override
    public Set<String> getIntelTags(SectorMapAPI map) {
        Set<String> tags = super.getIntelTags(map);
        tags.add(Tags.INTEL_STORY);
        return tags;
    }

    @Override
    public FactionAPI getFactionForUIColors() {
        FactionAPI uaf = Global.getSector().getFaction(UAFSS_Ids.UAF);
        return uaf != null ? uaf : Global.getSector().getPlayerFaction();
    }

    @Override
    public String getSortString() {
        return "Story Long March";
    }
}
