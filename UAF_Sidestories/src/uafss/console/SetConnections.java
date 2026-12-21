package uafss.console;

import org.lazywizard.console.BaseCommand;
import org.lazywizard.console.Console;
import uafss.inari.Connections;

/** Console Commands: "ss_setconnections [value]" sets Inari's Connections (0 to 500); no argument shows them. */
public class SetConnections implements BaseCommand {
    @Override
    public CommandResult runCommand(String args, CommandContext context) {
        if (context == CommandContext.MAIN_MENU || context == CommandContext.COMBAT_MISSION || context == CommandContext.COMBAT_SIMULATION) {
            Console.showMessage("Only in the campaign.");
            return CommandResult.WRONG_CONTEXT;
        }
        String a = args == null ? "" : args.trim();
        if (a.isEmpty()) {
            Console.showMessage("Inari's Connections: " + Connections.get() + " (" + Connections.tier(Connections.get()) + ").\nUsage: ss_setconnections <0..500>");
            return CommandResult.SUCCESS;
        }
        int v;
        try { v = Integer.parseInt(a); } catch (NumberFormatException e) { return CommandResult.BAD_SYNTAX; }
        Connections.set(v);
        Console.showMessage("Inari's Connections set to " + Connections.get() + " (" + Connections.tier(Connections.get()) + ").");
        return CommandResult.SUCCESS;
    }
}
