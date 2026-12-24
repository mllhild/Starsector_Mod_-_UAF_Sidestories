package uafss.rulecmd;

import com.fs.starfarer.api.campaign.InteractionDialogAPI;
import com.fs.starfarer.api.campaign.SectorEntityToken;
import com.fs.starfarer.api.campaign.TextPanelAPI;
import com.fs.starfarer.api.campaign.rules.MemoryAPI;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.impl.campaign.rulecmd.BaseCommandPlugin;
import com.fs.starfarer.api.util.Misc;
import uafss.UAFSS_Util;
import uafss.exodus.ExodusManager;
import uafss.exodus.WreckQuests;

import java.util.List;
import java.util.Map;

/**
 * Rule command for the Exodus wreck quests: "UAFSSWreck [action] [args...]". Conditions return true/false; scripts
 * return true. Shared conditions (stage, at, credits...) are in UAFSSEx. Dialogue: tools/gen_exodus_wrecks.py.
 */
public class UAFSSWreck extends BaseCommandPlugin {

    @Override
    public boolean execute(String ruleId, InteractionDialogAPI dialog, List<Misc.Token> params, Map<String, MemoryAPI> memoryMap) {
        if (params.isEmpty()) return false;
        String action = params.get(0).getString(memoryMap);
        String a1 = params.size() > 1 ? params.get(1).getString(memoryMap) : null;
        String a2 = params.size() > 2 ? params.get(2).getString(memoryMap) : null;
        TextPanelAPI text = dialog == null ? null : dialog.getTextPanel();
        SectorEntityToken target = dialog == null ? null : dialog.getInteractionTarget();
        ExodusManager mgr = ExodusManager.ensure();
        try {
            switch (action) {
                // conditions
                case "available":                    // available quest : its bar event can be offered
                    return WreckQuests.available(a1);
                case "guarded":                      // guarded quest : looters are still at the wreck
                    return WreckQuests.guarded(mgr, a1);
                case "atFaction":                    // atFaction id : the market here belongs to that faction
                    return target != null && target.getMarket() != null && a1.equals(target.getMarket().getFactionId());

                // scripts
                case "show": {                       // show personKey : portrait panel
                    PersonAPI p = WreckQuests.person(a1);
                    if (dialog != null && p != null) dialog.getVisualPanel().showPersonInfo(p, true);
                    return true;
                }
                case "start":                        // start quest [paid|half]
                    WreckQuests.start(mgr, a1, a2, text);
                    return true;
                case "looters":                      // looters quest price : they leave the wreck (0 = frightened off)
                    WreckQuests.looters(mgr, a1, Integer.parseInt(a2), text);
                    return true;
                case "larkBoarded":
                    WreckQuests.larkBoarded(text);
                    return true;
                case "sealedBoarded":
                    WreckQuests.sealedBoarded(text);
                    return true;
                case "sealedHarvest":
                    WreckQuests.sealedHarvest(mgr, text);
                    return true;
                case "hoardBoarded":
                    WreckQuests.hoardBoarded(text);
                    return true;
                case "songRelieved":
                    WreckQuests.songRelieved(text);
                    return true;
                case "songStripped":
                    WreckQuests.songStripped(mgr, text);
                    return true;
                case "returnBoarded":
                    WreckQuests.returnBoarded(text);
                    return true;
                case "finish":                       // finish quest ending
                    WreckQuests.finish(mgr, a1, a2, text);
                    return true;
            }
        } catch (Throwable t) {
            UAFSS_Util.log.error("UAFSSWreck " + action + " failed in " + ruleId, t);
        }
        return false;
    }
}
