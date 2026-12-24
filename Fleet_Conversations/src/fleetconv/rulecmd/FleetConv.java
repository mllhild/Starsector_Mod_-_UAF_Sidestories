package fleetconv.rulecmd;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.InteractionDialogAPI;
import com.fs.starfarer.api.campaign.OptionPanelAPI;
import com.fs.starfarer.api.campaign.TextPanelAPI;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.campaign.rules.MemoryAPI;
import com.fs.starfarer.api.characters.AdminData;
import com.fs.starfarer.api.characters.OfficerDataAPI;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.impl.campaign.rulecmd.BaseCommandPlugin;
import com.fs.starfarer.api.util.Misc;
import fleetconv.Channel;
import fleetconv.Conversation;
import fleetconv.FleetConversations;

import java.util.List;
import java.util.Map;

/**
 * Rule command for the Fleet tab: "FleetConv [action]".
 * open: the channel's list of people. officer, admin: the generic talk with the person picked from it.
 * optionStarts [prefix]: condition, true if the selected option's id starts with the prefix.
 */
public class FleetConv extends BaseCommandPlugin {

    private static final String OFFICER = "fleetconv_off_";
    private static final String ADMIN = "fleetconv_adm_";

    @Override
    public boolean execute(String ruleId, InteractionDialogAPI dialog, List<Misc.Token> params, Map<String, MemoryAPI> memoryMap) {
        if (dialog == null || params.isEmpty()) return false;
        MemoryAPI local = memoryMap.get("local");
        String option = local == null ? "" : String.valueOf(local.get("$option"));
        switch (params.get(0).getString(memoryMap)) {
            case "optionStarts":
                return option.startsWith(params.get(1).getString(memoryMap));
            case "open":
                open(dialog);
                return true;
            case "officer":
                officer(dialog, Integer.parseInt(option.substring(OFFICER.length())));
                return true;
            case "admin":
                admin(dialog, Integer.parseInt(option.substring(ADMIN.length())));
                return true;
            default:
                return false;
        }
    }

    private static void open(InteractionDialogAPI dialog) {
        Channel channel = FleetConversations.getChannel();
        List<Conversation> extra = FleetConversations.collect(channel);
        OptionPanelAPI options = dialog.getOptionPanel();
        TextPanelAPI text = dialog.getTextPanel();
        options.clearOptions();
        FleetConversations.clearAttention();

        String opening;
        String nobody = null;
        switch (channel) {
            case OFFICERS: {
                opening = "You open the officers' channel. The duty roster scrolls past.";
                List<OfficerDataAPI> officers = officers();
                for (int i = 0; i < officers.size(); i++) {
                    PersonAPI p = officers.get(i).getPerson();
                    if (FleetConversations.isHandled(p)) continue;
                    options.addOption(p.getNameString() + " (level " + p.getStats().getLevel() + ")", OFFICER + i);
                }
                if (officers.isEmpty() && extra.isEmpty()) nobody = "Nobody answers. You have no officers yet.";
                break;
            }
            case ADMINS: {
                opening = "You open the administrators' channel. Status reports from your colonies scroll past.";
                List<AdminData> admins = admins();
                for (int i = 0; i < admins.size(); i++) {
                    PersonAPI p = admins.get(i).getPerson();
                    if (FleetConversations.isHandled(p)) continue;
                    MarketAPI m = admins.get(i).getMarket();
                    options.addOption(p.getNameString() + (m != null ? " (" + m.getName() + ")" : " (unassigned)"), ADMIN + i);
                }
                if (admins.isEmpty() && extra.isEmpty()) nobody = "Nobody answers. You have no administrators yet.";
                break;
            }
            case CREW:
                opening = "The crew channel crackles with a hundred conversations at once, until the bosun calls for quiet.";
                break;
            default:
                opening = extra.isEmpty()
                        ? "The passenger deck answers with polite curiosity. Nobody aboard has asked to speak with you yet."
                        : "The passenger deck answers.";
        }

        StringBuilder intro = new StringBuilder(opening);
        for (Conversation c : extra) {
            if (c.intro != null) intro.append(' ').append(c.intro);
            options.addOption(c.label, c.optionId);
        }
        text.addPara(intro.toString());
        if (nobody != null) text.addPara(nobody);
        options.addOption("Close the channel", FleetConversations.OPTION_CLOSE);
    }

    private static void officer(InteractionDialogAPI dialog, int index) {
        List<OfficerDataAPI> officers = officers();
        if (index >= officers.size()) return;
        PersonAPI p = officers.get(index).getPerson();
        dialog.getVisualPanel().showPersonInfo(p, true, false);
        dialog.getTextPanel().addPara("\"Captain.\" " + p.getNameString() + " straightens up in front of the camera. \"Anything you need?\"");
        dialog.getTextPanel().addPara("You exchange a few words about the ship and the next jump. \"Understood. I'll be at my station.\"");
        backOrClose(dialog, "Back to the roster");
    }

    private static void admin(InteractionDialogAPI dialog, int index) {
        List<AdminData> admins = admins();
        if (index >= admins.size()) return;
        PersonAPI p = admins.get(index).getPerson();
        MarketAPI m = admins.get(index).getMarket();
        TextPanelAPI text = dialog.getTextPanel();
        dialog.getVisualPanel().showPersonInfo(p, true, false);
        if (m != null) {
            text.addPara("\"Administrator's office, " + m.getName() + ".\" " + p.getNameString()
                    + " looks up from a stack of reports. \"Stability is " + (int) m.getStabilityValue() + ", the ledgers balance. Anything you need?\"");
        } else {
            text.addPara("\"Captain.\" " + p.getNameString() + " answers from a borrowed desk. \"Still waiting for a colony to run. Whenever you're ready.\"");
        }
        text.addPara("You talk through the month's figures. \"Understood. I'll keep things running.\"");
        backOrClose(dialog, "Back to the list");
    }

    private static void backOrClose(InteractionDialogAPI dialog, String backLabel) {
        dialog.getOptionPanel().clearOptions();
        dialog.getOptionPanel().addOption(backLabel, FleetConversations.OPTION_BACK);
        dialog.getOptionPanel().addOption("Close the channel", FleetConversations.OPTION_CLOSE);
    }

    private static List<OfficerDataAPI> officers() {
        return Global.getSector().getPlayerFleet().getFleetData().getOfficersCopy();
    }

    private static List<AdminData> admins() {
        return Global.getSector().getCharacterData().getAdmins();
    }
}
