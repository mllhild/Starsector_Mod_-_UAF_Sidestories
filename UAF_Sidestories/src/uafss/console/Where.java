package uafss.console;

import org.lazywizard.console.BaseCommand;
import org.lazywizard.console.Console;
import uafss.debug.DebugInfo;

/** Console Commands: "ss_where". Shows your position in normal space and hyperspace (also written to starsector.log). */
public class Where implements BaseCommand {
    @Override
    public CommandResult runCommand(String args, CommandContext context) {
        if (context == CommandContext.MAIN_MENU || context == CommandContext.COMBAT_MISSION || context == CommandContext.COMBAT_SIMULATION) {
            Console.showMessage("Only in the campaign.");
            return CommandResult.WRONG_CONTEXT;
        }
        Console.showMessage(DebugInfo.where());
        return CommandResult.SUCCESS;
    }
}
