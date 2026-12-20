package uafss.console;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.CampaignFleetAPI;
import com.fs.starfarer.api.campaign.SectorEntityToken;
import org.lazywizard.console.BaseCommand;
import org.lazywizard.console.Console;
import uafss.exodus.ExodusData;
import uafss.exodus.ExodusSiteIntel;

import java.util.Map;
import java.util.TreeMap;

/**
 * Console Commands: "ss_exodus_sites [all|kind|logs|clear]" puts every Exodus site (rift system, Nexuses, wrecks,
 * crates, sealed ships, outposts, buoys, the lost scout, the survivors, quest sites) in the intel screen's fleet log.
 */
public class ExodusSites implements BaseCommand {
    @Override
    public CommandResult runCommand(String args, CommandContext context) {
        if (context == CommandContext.MAIN_MENU || context == CommandContext.COMBAT_MISSION || context == CommandContext.COMBAT_SIMULATION) {
            Console.showMessage("Only in the campaign.");
            return CommandResult.WRONG_CONTEXT;
        }
        if (!ExodusData.exists()) {
            Console.showMessage("No Exodus data in this save. Start a new game with UAF Sidestories 0.4.0 or later.");
            return CommandResult.ERROR;
        }
        String a = args == null ? "" : args.trim().toLowerCase();
        ExodusData d = ExodusData.get();
        Map<String, Integer> all = new TreeMap<>();
        for (ExodusData.Site s : d.sites) all.merge(s.kind, 1, Integer::sum);
        if (a.isEmpty()) {
            Console.showMessage("Exodus sites by kind: " + all + "\nNexus systems: " + d.nexusSystems.size() + ", story logs placed: " + d.logsPlaced
                    + "\nUsage: ss_exodus_sites all | <kind> | logs | clear");
            return CommandResult.SUCCESS;
        }
        if ("clear".equals(a)) {
            Console.showMessage("Removed " + ExodusSiteIntel.clearAll() + " Exodus fleet log entries.");
            return CommandResult.SUCCESS;
        }
        int added = 0, gone = 0;
        for (ExodusData.Site s : d.sites) {
            SectorEntityToken e = s.entity();
            boolean match = "all".equals(a) || a.equals(s.kind.toLowerCase());
            if ("logs".equals(a) && e != null) {
                match = e.getMemoryWithoutUpdate().getBoolean("$uafss_hasLog") || e.getMemoryWithoutUpdate().getBoolean("$uafss_buoy");
            }
            if (!match) continue;
            if (e == null) { gone++; continue; }
            if (ExodusSiteIntel.has(e.getId())) continue;
            if (!(e instanceof CampaignFleetAPI)) e.setDiscoverable(false);
            Global.getSector().getIntelManager().addIntel(new ExodusSiteIntel(e.getId(), s.kind, s.label), true);
            added++;
        }
        Console.showMessage("Added " + added + " fleet log entries (intel screen, Fleet log tab)." + (gone > 0 ? " " + gone + " sites no longer exist." : ""));
        return CommandResult.SUCCESS;
    }
}
