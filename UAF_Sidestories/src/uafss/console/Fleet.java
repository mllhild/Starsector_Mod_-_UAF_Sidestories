package uafss.console;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.CampaignFleetAPI;
import com.fs.starfarer.api.campaign.FleetAssignment;
import com.fs.starfarer.api.fleet.FleetMemberAPI;
import com.fs.starfarer.api.impl.campaign.DModManager;
import com.fs.starfarer.api.util.Misc;
import org.lazywizard.console.BaseCommand;
import org.lazywizard.console.Console;
import org.lwjgl.util.vector.Vector2f;
import uafss.UAFSS_Util;
import uafss.fleets.FleetLibrary;

import java.util.Arrays;

/**
 * Console Commands: "ss_fleet faction, type, behaviour, size" spawns a fleet from data/fleets next to you, hostile, and
 * prints what is in it. Without a size it uses the one closest to your own fleet.
 */
public class Fleet implements BaseCommand {
    @Override
    public CommandResult runCommand(String args, CommandContext context) {
        if (context == CommandContext.MAIN_MENU || context == CommandContext.COMBAT_MISSION || context == CommandContext.COMBAT_SIMULATION) {
            Console.showMessage("Only in the campaign.");
            return CommandResult.WRONG_CONTEXT;
        }
        String[] a = args == null || args.trim().isEmpty() ? new String[0] : args.trim().split("\\s*,\\s*");
        if (a.length == 0) {
            Console.showMessage("Usage: ss_fleet faction, type, behaviour, size\n  types: " + String.join(", ", FleetLibrary.TYPES)
                    + "\n  behaviours: " + String.join(", ", FleetLibrary.BEHAVIOURS) + "\n  sizes: " + Arrays.toString(FleetLibrary.SIZES)
                    + "\nYour combat ships: " + Math.round(FleetLibrary.playerDP()) + " DP.");
            return CommandResult.SUCCESS;
        }
        if (Global.getSector().getFaction(a[0]) == null) {
            Console.showMessage("No faction with the id " + a[0] + ".");
            return CommandResult.ERROR;
        }
        String type = a.length > 1 ? a[1] : FleetLibrary.MIXED;
        String behaviour = a.length > 2 ? a[2] : FleetLibrary.STANDARD;
        int size;
        try {
            size = a.length > 3 ? Integer.parseInt(a[3].replace("dp", "").trim()) : FleetLibrary.closestSize(FleetLibrary.playerDP());
        } catch (NumberFormatException e) {
            return CommandResult.BAD_SYNTAX;
        }
        CampaignFleetAPI f = FleetLibrary.create(a[0], size, type, behaviour, "Test fleet", null);
        if (f == null) {
            Console.showMessage("No usable fleet file; see starsector.log.");
            return CommandResult.ERROR;
        }
        CampaignFleetAPI pf = Global.getSector().getPlayerFleet();
        pf.getContainingLocation().addEntity(f);
        Vector2f p = Misc.getPointAtRadius(pf.getLocation(), 600f);
        f.setLocation(p.x, p.y);
        UAFSS_Util.makeHostileQuestFleet(f, "uafss_test");
        f.addAssignment(FleetAssignment.HOLD, null, 30f);

        StringBuilder sb = new StringBuilder();
        float dp = 0f;
        for (FleetMemberAPI m : f.getFleetData().getMembersListCopy()) {
            dp += m.getDeploymentPointsCost();
            sb.append("  ").append(m.getVariant().getFullDesignationWithHullName()).append(", ")
                    .append(Math.round(m.getDeploymentPointsCost())).append(" DP, ").append(m.getVariant().getSMods().size()).append(" s-mods, ")
                    .append(DModManager.getNumDMods(m.getVariant())).append(" d-mods");
            if (!m.getCaptain().isDefault()) {
                sb.append(", level ").append(m.getCaptain().getStats().getLevel()).append(" ").append(m.getCaptain().getPersonalityAPI().getId());
            }
            sb.append("\n");
        }
        Console.showMessage(size + "dp - " + type + " - " + behaviour + " (" + a[0] + "), really " + Math.round(dp) + " DP:\n" + sb);
        return CommandResult.SUCCESS;
    }
}
