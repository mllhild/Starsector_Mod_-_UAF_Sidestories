package uafss.console;

import com.fs.starfarer.api.characters.PersonAPI;
import org.lazywizard.console.BaseCommand;
import org.lazywizard.console.Console;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Console Commands: "ss_setrelation [name] [value]" sets a story character's relationship with the player
 * (-100 to 100). Without arguments it lists the names and their current values.
 */
public class SetRelation implements BaseCommand {

    static Map<String, String> people() {
        Map<String, String> m = new LinkedHashMap<>();
        m.put("inari", UAFSS_Ids.INARI);
        m.put("nia", UAFSS_Ids.UAF_NIA);
        m.put("alexandra", UAFSS_Ids.UAF_ALEXANDRA);
        m.put("queen", UAFSS_Ids.UAF_QUEEN);
        m.put("rena", UAFSS_Ids.RENA);
        m.put("jackal", UAFSS_Ids.COUNT_JACKAL);
        m.put("seraphine", UAFSS_Ids.COUNTESS_JACKAL);
        m.put("vesna", UAFSS_Ids.COMMODORE);
        m.put("rhee", UAFSS_Ids.QUARTERMASTER);
        m.put("kestrel", UAFSS_Ids.MERC_CAPTAIN);
        m.put("okonkwo", UAFSS_Ids.COURIER_THIEF);
        m.put("yueshan", UAFSS_Ids.PIRATE_BROKER);
        return m;
    }

    @Override
    public CommandResult runCommand(String args, CommandContext context) {
        if (context == CommandContext.MAIN_MENU || context == CommandContext.COMBAT_MISSION || context == CommandContext.COMBAT_SIMULATION) {
            Console.showMessage("Only in the campaign.");
            return CommandResult.WRONG_CONTEXT;
        }
        String[] a = args == null ? new String[0] : args.trim().split("\\s+");
        if (a.length < 2 || a[0].isEmpty()) {
            StringBuilder b = new StringBuilder("Usage: ss_setrelation <name> <value -100..100>\nNames:");
            for (Map.Entry<String, String> e : people().entrySet()) {
                PersonAPI p = UAFSS_Util.person(e.getValue());
                b.append("\n  ").append(e.getKey()).append(p == null ? " (not in this game)" : " = " + (int) UAFSS_Util.rel(p));
            }
            b.append("\nA person id (for example uaf_niaauroria) works too.");
            Console.showMessage(b.toString());
            return a.length == 0 || a[0].isEmpty() ? CommandResult.SUCCESS : CommandResult.BAD_SYNTAX;
        }
        String id = people().getOrDefault(a[0].toLowerCase(), a[0]);
        PersonAPI p = UAFSS_Util.person(id);
        if (p == null) {
            Console.showMessage("No character called \"" + a[0] + "\". Run ss_setrelation without arguments for the list.");
            return CommandResult.ERROR;
        }
        float v;
        try { v = Float.parseFloat(a[1]); } catch (NumberFormatException e) { return CommandResult.BAD_SYNTAX; }
        v = Math.max(-100f, Math.min(100f, v));
        p.getRelToPlayer().setRel(v / 100f);
        Console.showMessage(p.getNameString() + ": relationship set to " + (int) v + ".");
        return CommandResult.SUCCESS;
    }
}
