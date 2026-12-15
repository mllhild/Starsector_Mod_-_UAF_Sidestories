package uafss.fleetcomms;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.FactionAPI;
import com.fs.starfarer.api.campaign.SectorEntityToken;
import com.fs.starfarer.api.campaign.comm.IntelInfoPlugin;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.impl.campaign.RuleBasedInteractionDialogPluginImpl;
import com.fs.starfarer.api.impl.campaign.intel.BaseIntelPlugin;
import com.fs.starfarer.api.ui.IntelUIAPI;
import com.fs.starfarer.api.ui.SectorMapAPI;
import com.fs.starfarer.api.ui.TooltipMakerAPI;
import com.fs.starfarer.api.util.Misc;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;

import java.awt.Color;
import java.util.Set;

/**
 * New mechanic (missing quests, section 0): three channels to talk to the people in your own fleet.
 * Officers lists every officer with a placeholder hello and bye; Ship Crew and Passengers gain options when
 * special people join (Inari as crew, officer or partner). Opened from the intel screen, tab "Fleet Comms".
 */
public class FleetCommsIntel extends BaseIntelPlugin {

    public static final String TAG = "Fleet Comms";

    public static FleetCommsIntel get() {
        for (IntelInfoPlugin p : Global.getSector().getIntelManager().getIntel(FleetCommsIntel.class)) {
            return (FleetCommsIntel) p;
        }
        return null;
    }

    public static void ensure() {
        if (get() == null) {
            FleetCommsIntel intel = new FleetCommsIntel();
            Global.getSector().getIntelManager().addIntel(intel, true);
            intel.setNew(false);
        }
    }

    @Override
    protected String getName() {
        return "Fleet Comms";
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
        info.addPara("Open a channel to the people travelling with you.", opad);
        Color base = getFactionForUIColors().getBaseUIColor(), dark = getFactionForUIColors().getDarkUIColor();
        info.addButton("Officers", "officers", base, dark, (int) Math.min(width, 240), 20f, opad);
        info.addButton("Ship Crew", "crew", base, dark, (int) Math.min(width, 240), 20f, opad);
        info.addButton("Passengers", "passengers", base, dark, (int) Math.min(width, 240), 20f, opad);
        info.addButton("Administrators", "admins", base, dark, (int) Math.min(width, 240), 20f, opad);
        if (Boolean.TRUE.equals(Global.getSector().getMemoryWithoutUpdate().get("$uafss_commsAttention"))) {
            info.addPara("Someone in your fleet asked for a word.", opad, Misc.getHighlightColor());
        }
    }

    @Override
    public void buttonPressConfirmed(Object buttonId, IntelUIAPI ui) {
        String channel = String.valueOf(buttonId);
        PersonAPI p;
        switch (channel) {
            case "crew": p = UAFSS_Util.person(UAFSS_Ids.COMMS_CREW); break;
            case "passengers": p = UAFSS_Util.person(UAFSS_Ids.COMMS_PASSENGERS); break;
            case "admins": p = UAFSS_Util.person(UAFSS_Ids.COMMS_ADMINS); break;
            default: p = UAFSS_Util.person(UAFSS_Ids.COMMS_OFFICERS);
        }
        UAFSS_Util.setStr("uafss_commsChannel", channel);
        SectorEntityToken target = Global.getSector().getPlayerFleet();
        ui.showDialog(target, new RuleBasedInteractionDialogPluginImpl("UAFSSFleetCommsOpen"));
    }

    @Override
    public boolean doesButtonHaveConfirmDialog(Object buttonId) {
        return false;
    }

    @Override
    public String getIcon() {
        return UAFSS_Util.sprite("comms");
    }

    @Override
    public Set<String> getIntelTags(SectorMapAPI map) {
        Set<String> tags = super.getIntelTags(map);
        tags.add(TAG);
        tags.add(com.fs.starfarer.api.impl.campaign.ids.Tags.INTEL_CONTACTS);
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
