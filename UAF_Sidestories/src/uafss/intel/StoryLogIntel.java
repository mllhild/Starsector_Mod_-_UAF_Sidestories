package uafss.intel;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.FactionAPI;
import com.fs.starfarer.api.campaign.SectorEntityToken;
import com.fs.starfarer.api.impl.campaign.ids.Tags;
import com.fs.starfarer.api.impl.campaign.intel.BaseIntelPlugin;
import com.fs.starfarer.api.ui.SectorMapAPI;
import com.fs.starfarer.api.ui.TooltipMakerAPI;
import com.fs.starfarer.api.util.Misc;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;

import java.util.Set;

/**
 * A story note that stays in the intel screen's "Story" tab until the player deletes it, like a fleet log entry.
 * Used for rumours and story news (Limen Abyssi, Inari's fate, recovered evidence).
 */
public class StoryLogIntel extends BaseIntelPlugin {

    protected final String title;
    protected final String text;
    protected final String mapEntityId;

    public StoryLogIntel(String title, String text, SectorEntityToken mapEntity) {
        this.title = title;
        this.text = text;
        this.mapEntityId = mapEntity == null ? null : mapEntity.getId();
    }

    /** Adds the note and shows the usual intel notification. */
    public static StoryLogIntel add(String title, String text, SectorEntityToken mapEntity) {
        StoryLogIntel intel = new StoryLogIntel(title, text, mapEntity);
        Global.getSector().getIntelManager().addIntel(intel);
        return intel;
    }

    @Override
    protected String getName() {
        return title;
    }

    @Override
    public void createIntelInfo(TooltipMakerAPI info, ListInfoMode mode) {
        info.addPara(getName(), getTitleColor(mode), 0f);
        bullet(info);
        String line = text;
        if (mode != ListInfoMode.INTEL && line.length() > 140) line = line.substring(0, 137) + "...";
        if (mode != ListInfoMode.INTEL) info.addPara(line, 3f, getBulletColorForMode(mode));
        unindent(info);
    }

    @Override
    public void createSmallDescription(TooltipMakerAPI info, float width, float height) {
        float opad = 10f;
        info.addImage(UAFSS_Util.sprite("emblem"), width, 128f, opad);
        info.addPara(text, opad);
        addDeleteButton(info, width, "Delete note");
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
    public SectorEntityToken getMapLocation(SectorMapAPI map) {
        return mapEntityId == null ? null : Global.getSector().getEntityById(mapEntityId);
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
    public String getCommMessageSound() {
        return getSoundMinorMessage();
    }

    @Override
    public String getSortString() {
        return "Story " + Misc.ucFirst(title);
    }
}
