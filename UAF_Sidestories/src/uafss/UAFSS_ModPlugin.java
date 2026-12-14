package uafss;

import com.fs.starfarer.api.BaseModPlugin;
import com.fs.starfarer.api.Global;
import uafss.fleetcomms.FleetCommsIntel;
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
    }

    @Override
    public void onNewGameAfterEconomyLoad() {
        setup(true);
    }

    @Override
    public void onGameLoad(boolean newGame) {
        if (!UAFSS_Util.flag("uafss_setupDone")) setup(false);
        InariManager.ensure();
        FleetCommsIntel.ensure();
        InariManager.Listener listener = new InariManager.Listener();
        Global.getSector().addTransientListener(listener);
        Global.getSector().getListenerManager().addListener(listener, true);
        InariStory.updatePortrait();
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
        InariStory.moveTo(InariStory.pickBar(null));
        UAFSS_Util.stamp("moved");
        UAFSS_Util.setFlag("uafss_setupDone", true);
        UAFSS_Util.log.info("UAFSS: setup done (new game: " + newGame + ")");
    }
}
