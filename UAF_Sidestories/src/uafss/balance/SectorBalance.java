package uafss.balance;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.campaign.rules.MemoryAPI;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;

/**
 * New-game balance changes, merged from the standalone "Custumization" mod: smaller UAF colonies with a size cap,
 * and industry limits that fit what each market already has. Existing saves are never touched.
 */
public final class SectorBalance {
    private SectorBalance() {}

    public static final String NEW_AURORA_NAME = "New Aurora";
    public static final int UAF_SIZE = 4;
    public static final int NEW_AURORA_SIZE = 5;

    /** Same key as the standalone mod, so the changes are made once even if both are enabled. */
    private static final String DONE_KEY = "$cstm_newGameSetupDone";

    public static void onNewGameAfterEconomyLoad() {
        MemoryAPI mem = Global.getSector().getMemoryWithoutUpdate();
        if (mem.getBoolean(DONE_KEY)) return;
        mem.set(DONE_KEY, true);
        resizeUafMarkets();
        fixIndustryLimits();
    }

    /** Other mods can add industries during the initial time pass, so check once more. */
    public static void onNewGameAfterTimePass() {
        fixIndustryLimits();
    }

    private static void resizeUafMarkets() {
        MarketAPI newAurora = UAFSS_Util.newAurora();
        for (MarketAPI market : Global.getSector().getEconomy().getMarketsCopy()) {
            if (!UAFSS_Ids.UAF.equals(market.getFactionId())) continue;
            boolean capital = market == newAurora || NEW_AURORA_NAME.equals(market.getName());
            int size = capital ? NEW_AURORA_SIZE : UAF_SIZE;
            MarketTweaks.setMaxSizeCondition(market, size);
            MarketTweaks.setMarketSize(market, size);
        }
    }

    private static void fixIndustryLimits() {
        for (MarketAPI market : Global.getSector().getEconomy().getMarketsCopy()) {
            MarketTweaks.raiseIndustryLimitToFit(market);
        }
    }
}
