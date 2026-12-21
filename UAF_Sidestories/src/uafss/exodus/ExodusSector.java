package uafss.exodus;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.SectorEntityToken;
import com.fs.starfarer.api.campaign.StarSystemAPI;
import uafss.UAFSS_Util;

import java.util.Random;

/** Applies the Exodus sector edits once per game, and the lore fixes from the audit on every load. */
public final class ExodusSector {
    private ExodusSector() {}

    public static final String KANA = "uaf_ayama_gas_giant";

    public static void generate() {
        if (UAFSS_Util.flag("uafss_exodusDone")) return;
        UAFSS_Util.setFlag("uafss_exodusDone", true);
        UAFSS_Util.stamp("exStart");
        Random r = new Random();
        try {
            StarSystemAPI rift = RiftSystem.generate(r);
            LongMarch.generate(rift, r);
        } catch (Throwable t) {
            UAFSS_Util.log.error("UAFSS: Exodus sector edits failed", t);
        }
    }

    /** Lore audit (issue 21): Kana's mass sacrifices become a rumour. */
    public static void applyLoreFixes() {
        SectorEntityToken kana = Global.getSector().getEntityById(KANA);
        if (kana != null) kana.setCustomDescriptionId("uafss_kana_rumour");
        try {
            RiftSystem.migrateRuins();
        } catch (Throwable t) {
            UAFSS_Util.log.error("UAFSS: Black Site Ruins migration failed", t);
        }
    }
}
