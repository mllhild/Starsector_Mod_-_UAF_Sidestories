package fleetconv;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.FactionAPI;
import com.fs.starfarer.api.impl.campaign.RuleBasedInteractionDialogPluginImpl;
import com.fs.starfarer.api.impl.campaign.intel.BaseIntelPlugin;
import com.fs.starfarer.api.ui.IntelUIAPI;
import com.fs.starfarer.api.ui.SectorMapAPI;
import com.fs.starfarer.api.ui.TooltipMakerAPI;
import com.fs.starfarer.api.util.Misc;

import java.awt.Color;
import java.util.Set;

/** The permanent entry behind the intel screen's "Fleet" tab: one button per channel. */
public class FleetIntel extends BaseIntelPlugin {

    /** The intel screen makes a tab for every tag it finds, named after the tag. */
    public static final String TAG = "Fleet";

    public static void ensure() {
        if (Global.getSector().getIntelManager().hasIntelOfClass(FleetIntel.class)) return;
        FleetIntel intel = new FleetIntel();
        Global.getSector().getIntelManager().addIntel(intel, true);
        intel.setNew(false);
    }

    @Override
    protected String getName() {
        return "Fleet Conversations";
    }

    @Override
    public void createIntelInfo(TooltipMakerAPI info, ListInfoMode mode) {
        info.addPara(getName(), getTitleColor(mode), 0f);
        bullet(info);
        info.addPara("Talk to your officers, administrators, crew and passengers", 3f, getBulletColorForMode(mode));
        unindent(info);
    }

    @Override
    public void createSmallDescription(TooltipMakerAPI info, float width, float height) {
        float opad = 10f;
        info.addPara("Open a channel to the people who serve and travel with you.", opad);
        Color base = getFactionForUIColors().getBaseUIColor(), dark = getFactionForUIColors().getDarkUIColor();
        for (Channel c : Channel.values()) {
            info.addButton(c.label, c, base, dark, (int) Math.min(width, 240), 20f, opad);
        }
        if (FleetConversations.needsAttention()) {
            info.addPara("Someone in your fleet asked for a word.", opad, Misc.getHighlightColor());
        }
    }

    @Override
    public void buttonPressConfirmed(Object buttonId, IntelUIAPI ui) {
        if (!(buttonId instanceof Channel)) return;
        FleetConversations.setChannel((Channel) buttonId);
        ui.showDialog(Global.getSector().getPlayerFleet(), new RuleBasedInteractionDialogPluginImpl("FleetConvOpen"));
    }

    @Override
    public boolean doesButtonHaveConfirmDialog(Object buttonId) {
        return false;
    }

    @Override
    public String getIcon() {
        return Global.getSettings().getSpriteName("fleetconv", "fleet");
    }

    @Override
    public Set<String> getIntelTags(SectorMapAPI map) {
        Set<String> tags = super.getIntelTags(map);
        tags.add(TAG);
        return tags;
    }

    @Override
    public boolean shouldRemoveIntel() {
        return false;
    }

    @Override
    public FactionAPI getFactionForUIColors() {
        return Global.getSector().getPlayerFaction();
    }

    @Override
    public IntelSortTier getSortTier() {
        return IntelSortTier.TIER_0;
    }
}
