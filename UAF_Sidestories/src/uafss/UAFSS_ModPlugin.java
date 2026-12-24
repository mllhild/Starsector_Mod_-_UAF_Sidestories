package uafss;

import com.fs.starfarer.api.BaseModPlugin;
import com.fs.starfarer.api.Global;
import fleetconv.FleetConversations;
import uafss.balance.SectorBalance;
import uafss.fleetcomms.FleetCommsIntel;
import uafss.fleetcomms.SidestoryConversations;
import uafss.inari.InariManager;
import uafss.inari.InariStory;
import uafss.people.UAFSS_People;
import uafss.world.HemFayette;
import uafss.world.LimenAbyssi;

/** Entry point. Builds the world additions once per save and wires the listeners on every load. */
public class UAFSS_ModPlugin extends BaseModPlugin {

    @Override
    public void onApplicationLoad() throws Exception {
        if (!Global.getSettings().getModManager().isModEnabled(UAFSS_Ids.UAF)) {
            throw new RuntimeException("UAF Sidestories needs the United Aurora Federation mod (id \"uaf\").");
        }
        FleetConversations.register(new SidestoryConversations());
    }

    @Override
    public void onNewGameAfterEconomyLoad() {
        setup(true);
        // After setup, so the UAF habitat that Hem Fayette replaces is already gone.
        SectorBalance.onNewGameAfterEconomyLoad();
        uafss.exodus.ExodusSector.generate();
    }

    @Override
    public void onNewGameAfterTimePass() {
        SectorBalance.onNewGameAfterTimePass();
    }

    @Override
    public void onGameLoad(boolean newGame) {
        if (!UAFSS_Util.flag("uafss_setupDone")) setup(false);
        InariManager.ensure();
        FleetCommsIntel.removeOld();
        if (!UAFSS_Util.flag("uafss_exodusDone")) uafss.exodus.ExodusSector.generate();
        uafss.exodus.ExodusManager.ensure();
        uafss.exodus.ExodusSector.applyLoreFixes();
        InariManager.Listener listener = new InariManager.Listener();
        Global.getSector().addTransientListener(listener);
        Global.getSector().getListenerManager().addListener(listener, true);
        InariStory.updatePortrait();
        repairSave();
    }

    /** Fixes saves made with 0.1.0, where finishing a quest crashed half-way. */
    private void repairSave() {
        // Hem Fayette had a tiny sensor profile and only showed up on the map at close range.
        com.fs.starfarer.api.campaign.SectorEntityToken hf = HemFayette.get();
        if (hf != null && hf.hasSensorProfile()) hf.setSensorProfile(null);

        // A crash while moving her between bars could leave her out of the bar's people list.
        com.fs.starfarer.api.campaign.econ.MarketAPI bar = InariStory.currentMarket();
        if (bar != null && InariStory.isInBarAt(bar)) InariStory.moveTo(bar);

        // The first job (or the second chance) completed, but Inari never became a contact.
        String[][] firstJobs = {{"bar1", "LOW"}, {"second_chance", "VERY_LOW"}};
        for (String[] job : firstJobs) {
            if (!InariStory.stateIs(job[0], job[0] + "_job")) continue;
            if (!uafss.quests.InariQuestIntel.COMPLETE.equals(UAFSS_Util.getStr("uafss_q_" + job[0], ""))) continue;
            uafss.quests.InariQuestIntel q = uafss.quests.InariQuestIntel.get(job[0]);
            if (q != null && !q.isEnding() && !q.isEnded()) q.endAfterDelay();
            UAFSS_Util.adjustPersonRel(UAFSS_Util.inari(), 10, null);
            InariStory.becomeContact(com.fs.starfarer.api.campaign.PersonImportance.valueOf(job[1]), null, null);
            UAFSS_Util.log.info("UAFSS: repaired save, Inari is now a contact after " + job[0]);
        }
    }

    private void setup(boolean newGame) {
        if (UAFSS_Util.flag("uafss_setupDone")) return;
        UAFSS_People.createAll();
        HemFayette.generate(newGame);
        LimenAbyssi.generate();
        UAFSS_Util.setStr("uafss_inari_state", "unmet");
        UAFSS_Util.setStr("uafss_inari_imp", "VERY_LOW");
        UAFSS_Util.setStr("uafss_inari_shuttle", "untouched");
        UAFSS_Util.setInt("uafss_inari_qp", 0);
        UAFSS_Util.setInt("uafss_inari_chain", 0);
        InariStory.moveTo(InariStory.home());
        UAFSS_Util.stamp("moved");
        UAFSS_Util.setFlag("uafss_setupDone", true);
        UAFSS_Util.log.info("UAFSS: setup done (new game: " + newGame + ")");
    }
}
