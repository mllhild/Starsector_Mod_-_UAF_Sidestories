package uafss.console;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.SectorEntityToken;
import org.lazywizard.console.BaseCommand;
import org.lazywizard.console.Console;
import uafss.UAFSS_Util;
import uafss.exodus.ExodusData;
import uafss.exodus.ExodusManager;
import uafss.exodus.ExodusQuests;
import uafss.exodus.ExodusSiteIntel;
import uafss.exodus.RiftSystem;
import uafss.exodus.WreckQuests;

/**
 * Console Commands: "ss_exodus_start [quest]" resets an Exodus quest so it can start again, and starts it where it
 * has no bar event (cook spawns the Kestrela next to you, aer starts the AER-1A mission, the wreck quests place their wreck). No argument lists stages.
 */
public class ExodusStart implements BaseCommand {
    static final String[] QUESTS = {"aer", "cook", "cloak", "lastMoment", "auditor", "ears", "survivors",
            "lark", "sealed", "hoard", "song", "return"};

    @Override
    public CommandResult runCommand(String args, CommandContext context) {
        if (context == CommandContext.MAIN_MENU || context == CommandContext.COMBAT_MISSION || context == CommandContext.COMBAT_SIMULATION) {
            Console.showMessage("Only in the campaign.");
            return CommandResult.WRONG_CONTEXT;
        }
        String a = args == null ? "" : args.trim();
        if (a.isEmpty()) {
            StringBuilder sb = new StringBuilder("Exodus quest stages:\n");
            for (String q : QUESTS) sb.append("  ").append(q).append(": ").append(ExodusQuests.stage(q)).append("\n");
            sb.append("Usage: ss_exodus_start <quest>. Bar events: cloak (New Aurora, UAF -10+), lastMoment (New Aurora or Lunamun, UAF 25+), "
                    + "auditor (Vermilion, UAF 10+), ears (Favonius, UAF -10+). "
                    + "The wreck quests (lark, sealed, hoard, song, return) start at once and mark their wreck.");
            Console.showMessage(sb.toString());
            return CommandResult.SUCCESS;
        }
        String q = null;
        for (String s : QUESTS) if (s.equalsIgnoreCase(a)) q = s;
        if (q == null) return CommandResult.BAD_SYNTAX;
        ExodusManager mgr = ExodusManager.ensure();
        ExodusQuests.setStage(q, "none");
        switch (q) {
            case "cook":
                mgr.forget("kestrela", true);
                ExodusQuests.spawnKestrela(mgr);
                Console.showMessage("The UAFS Kestrela is next to you. Open a comm link with her fleet.");
                break;
            case "aer":
                ExodusQuests.aerStart(null);
                SectorEntityToken ruins = Global.getSector().getEntityById(RiftSystem.RUINS);
                if (ruins != null && !ExodusSiteIntel.has(ruins.getId())) {
                    Global.getSector().getIntelManager().addIntel(new ExodusSiteIntel(ruins.getId(), "ruins", "Black Site Ruins (Observers)"), true);
                }
                Console.showMessage("Echoes at the Edge started. Talk to the Observers at the Black Site Ruins.");
                break;
            case "survivors":
                String pid = ExodusData.get().survivorPlanetId;
                SectorEntityToken p = pid == null ? null : Global.getSector().getEntityById(pid);
                if (p == null) { Console.showMessage("This sector has no survivor planet."); break; }
                p.getMemoryWithoutUpdate().set("$uafss_survivors", true);
                if (!ExodusSiteIntel.has(p.getId())) Global.getSector().getIntelManager().addIntel(new ExodusSiteIntel(p.getId(), "survivors", "Crash survivors on " + p.getName()), true);
                Console.showMessage("Survivors are waiting on " + p.getName() + " (" + p.getContainingLocation().getName() + ").");
                break;
            case "lark":
            case "sealed":
            case "hoard":
            case "song":
            case "return":
                WreckQuests.reset(mgr, q);
                WreckQuests.start(mgr, q, "half", null);
                Console.showMessage(q + " started. Its wreck is marked on the map; see the intel screen.");
                break;
            default:
                Console.showMessage(q + " reset; its bar event is available again.");
        }
        UAFSS_Util.log.info("UAFSS: console reset Exodus quest " + q);
        return CommandResult.SUCCESS;
    }
}
