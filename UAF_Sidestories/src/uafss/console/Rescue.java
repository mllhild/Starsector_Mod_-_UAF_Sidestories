package uafss.console;

import org.lazywizard.console.BaseCommand;
import org.lazywizard.console.Console;
import uafss.exodus.ExodusManager;
import uafss.exodus.ExodusQuests;
import uafss.exodus.NeukoRescue;

/**
 * Console Commands: "ss_rescue [quest]" resets one of AER-1A's Neuko rescues and starts it at once; "ss_rescue recover"
 * takes the captives of the current one aboard; "ss_rescue fail" loses them. No argument lists stages.
 */
public class Rescue implements BaseCommand {
    @Override
    public CommandResult runCommand(String args, CommandContext context) {
        if (context == CommandContext.MAIN_MENU || context == CommandContext.COMBAT_MISSION || context == CommandContext.COMBAT_SIMULATION) {
            Console.showMessage("Only in the campaign.");
            return CommandResult.WRONG_CONTEXT;
        }
        String a = args == null ? "" : args.trim();
        ExodusManager mgr = ExodusManager.ensure();
        if (a.isEmpty()) {
            StringBuilder sb = new StringBuilder("Neuko rescues, in the order AER-1A offers them:\n");
            for (NeukoRescue.Spec s : NeukoRescue.SPECS.values()) {
                sb.append("  ").append(s.id).append(" (").append(s.title).append(", ").append(s.faction).append("): ").append(ExodusQuests.stage(s.id)).append("\n");
            }
            sb.append("Usage: ss_rescue <quest> | recover | fail");
            Console.showMessage(sb.toString());
            return CommandResult.SUCCESS;
        }
        NeukoRescue.Spec active = NeukoRescue.active();
        if ("recover".equalsIgnoreCase(a) || "fail".equalsIgnoreCase(a)) {
            if (active == null) {
                Console.showMessage("No rescue is under way.");
                return CommandResult.ERROR;
            }
            if ("fail".equalsIgnoreCase(a)) NeukoRescue.abandon(mgr, null);
            else NeukoRescue.forceRecover(mgr);
            Console.showMessage(active.title + ": " + ExodusQuests.stage(active.id) + ".");
            return CommandResult.SUCCESS;
        }
        for (NeukoRescue.Spec s : NeukoRescue.SPECS.values()) {
            if (!s.id.equalsIgnoreCase(a)) continue;
            NeukoRescue.reset(mgr, s.id);
            if (!NeukoRescue.start(mgr, s.id, null)) {
                Console.showMessage("The faction " + s.faction + " has no worlds in this sector.");
                return CommandResult.ERROR;
            }
            Console.showMessage(s.title + " started. See the intel screen.");
            return CommandResult.SUCCESS;
        }
        return CommandResult.BAD_SYNTAX;
    }
}
