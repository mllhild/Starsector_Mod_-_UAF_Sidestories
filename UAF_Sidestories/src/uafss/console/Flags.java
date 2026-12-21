package uafss.console;

import org.lazywizard.console.BaseCommand;
import org.lazywizard.console.Console;
import uafss.debug.DebugInfo;

/** Console Commands: "ss_flags [filter]". Prints every UAF Sidestories flag and variable (also written to starsector.log). */
public class Flags implements BaseCommand {
    @Override
    public CommandResult runCommand(String args, CommandContext context) {
        if (context == CommandContext.MAIN_MENU || context == CommandContext.COMBAT_MISSION || context == CommandContext.COMBAT_SIMULATION) {
            Console.showMessage("Only in the campaign.");
            return CommandResult.WRONG_CONTEXT;
        }
        Console.showMessage(DebugInfo.flags(args));
        return CommandResult.SUCCESS;
    }
}
