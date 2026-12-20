package uafss.exodus;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.FactionAPI;
import com.fs.starfarer.api.campaign.SectorEntityToken;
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
import java.util.Set;

/**
 * Intel for one Exodus side quest. The story lives in rules.csv and ExodusQuests; this only shows the current
 * objective, where to go and the time left, and the outcome once it is over.
 */
public class ExodusQuestIntel extends BaseIntelPlugin {

    public final String questId;
    public final String title;
    public String description;
    public String objective;
    public String mapEntityId;
    public float durationDays;
    public long startTimestamp;
    public String outcome;
    public boolean success;

    public ExodusQuestIntel(String questId, String title, String description) {
        this.questId = questId;
        this.title = title;
        this.description = description;
        this.startTimestamp = Global.getSector().getClock().getTimestamp();
    }

    public static ExodusQuestIntel get(String questId) {
        for (IntelInfoPlugin p : Global.getSector().getIntelManager().getIntel(ExodusQuestIntel.class)) {
            ExodusQuestIntel q = (ExodusQuestIntel) p;
            if (q.questId.equals(questId) && !q.isEnded() && !q.isEnding()) return q;
        }
        return null;
    }

    public ExodusQuestIntel start(TextPanelAPI text) {
        Global.getSector().getIntelManager().addIntel(this, false, text);
        setImportant(true);
        return this;
    }

    public float daysElapsed() {
        return Global.getSector().getClock().getElapsedDaysSince(startTimestamp);
    }

    public float daysLeft() {
        return durationDays <= 0 ? 0 : Math.max(0, durationDays - daysElapsed());
    }

    /** New objective; marks the target important and tells the player. */
    public void update(String objective, SectorEntityToken target, TextPanelAPI text) {
        SectorEntityToken old = mapEntity();
        if (old != null) Misc.makeUnimportant(old, "uafss_ex_" + questId);
        this.objective = objective;
        this.mapEntityId = target == null ? null : target.getId();
        if (target != null) Misc.makeImportant(target, "uafss_ex_" + questId);
        if (text != null) sendUpdate("update", text);
        else sendUpdateIfPlayerHasIntel("update", false);
    }

    public void finish(String outcome, boolean success, TextPanelAPI text) {
        SectorEntityToken old = mapEntity();
        if (old != null) Misc.makeUnimportant(old, "uafss_ex_" + questId);
        this.outcome = outcome;
        this.success = success;
        this.objective = null;
        if (text != null) sendUpdate("done", text);
        else sendUpdateIfPlayerHasIntel("done", false);
        endAfterDelay();
    }

    public SectorEntityToken mapEntity() {
        return mapEntityId == null ? null : Global.getSector().getEntityById(mapEntityId);
    }

    @Override
    protected String getName() {
        if (outcome != null) return title + (success ? " - Completed" : " - Over");
        return title;
    }

    @Override
    public void createIntelInfo(TooltipMakerAPI info, ListInfoMode mode) {
        info.addPara(getName(), getTitleColor(mode), 0f);
        Color tc = getBulletColorForMode(mode), h = Misc.getHighlightColor();
        bullet(info);
        if (outcome != null) info.addPara(outcome, 3f, tc);
        else {
            if (objective != null) info.addPara(objective, 3f, tc);
            if (durationDays > 0) info.addPara("%s days left", 3f, tc, h, "" + (int) Math.ceil(daysLeft()));
        }
        unindent(info);
    }

    @Override
    public void createSmallDescription(TooltipMakerAPI info, float width, float height) {
        float opad = 10f;
        info.addImage(UAFSS_Util.sprite("emblem"), width, 128f, opad);
        if (description != null) info.addPara(description, opad);
        Color h = Misc.getHighlightColor();
        if (outcome != null) {
            info.addPara(outcome, opad, success ? Misc.getPositiveHighlightColor() : Misc.getGrayColor());
            return;
        }
        if (objective != null) info.addPara(objective, opad, h);
        SectorEntityToken e = mapEntity();
        if (e != null) info.addPara("Location: %s.", opad, h, e.getContainingLocation().getNameWithLowercaseType());
        if (durationDays > 0) info.addPara("%s days left.", opad, h, "" + (int) Math.ceil(daysLeft()));
    }

    @Override
    public String getIcon() {
        return UAFSS_Util.sprite("emblem");
    }

    @Override
    public Set<String> getIntelTags(SectorMapAPI map) {
        Set<String> tags = super.getIntelTags(map);
        tags.add(Tags.INTEL_MISSIONS);
        if (outcome == null) tags.add(Tags.INTEL_ACCEPTED);
        tags.add("Exodus");
        return tags;
    }

    @Override
    public SectorEntityToken getMapLocation(SectorMapAPI map) {
        return mapEntity();
    }

    @Override
    public FactionAPI getFactionForUIColors() {
        FactionAPI uaf = Global.getSector().getFaction(UAFSS_Ids.UAF);
        return uaf != null ? uaf : Global.getSector().getPlayerFaction();
    }

    @Override
    public String getSortString() {
        return "Exodus " + title;
    }
}
