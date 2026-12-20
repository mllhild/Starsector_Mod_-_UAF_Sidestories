package uafss.balance;

import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.impl.campaign.population.CoreImmigrationPluginImpl;
import com.fs.starfarer.api.util.Misc;
import org.apache.log4j.Logger;

import com.fs.starfarer.api.Global;

/** Reusable helpers for changing markets. */
public final class MarketTweaks {

    private static final Logger log = Global.getLogger(MarketTweaks.class);

    public static final String COND_INDUSTRIES_PLUS_2 = "cstm_industries_plus2";
    public static final String COND_INDUSTRIES_PLUS_1 = "cstm_industries_plus1";
    public static final String COND_INDUSTRIES_MINUS_1 = "cstm_industries_minus1";
    public static final String COND_INDUSTRIES_MINUS_2 = "cstm_industries_minus2";

    public static final String COND_MAX_SIZE_PREFIX = "cstm_max_size_";
    public static final int MIN_MAX_SIZE_CONDITION = 2;
    public static final int MAX_MAX_SIZE_CONDITION = 5;

    private MarketTweaks() {
    }

    /**
     * Sets the market size and its population to the given value (clamped to 1..10).
     * Swaps the vanilla population_N condition, resets the population weight to what a market
     * of that size starts with, and reapplies conditions and industries.
     */
    public static void setMarketSize(MarketAPI market, int size) {
        if (market == null) return;
        if (size < 1) size = 1;
        if (size > 10) size = 10;

        for (int i = 0; i <= 10; i++) {
            String popId = "population_" + i;
            int guard = 0;
            while (market.hasCondition(popId) && guard++ < 10) {
                market.removeCondition(popId);
            }
        }
        market.addCondition("population_" + size);
        market.setSize(size);

        market.getPopulation().setWeight(CoreImmigrationPluginImpl.getWeightForMarketSizeStatic(size));
        market.getPopulation().normalize();

        market.reapplyConditions();
        market.reapplyIndustries();
        log.info("UAFSS balance: set size of " + market.getName() + " (" + market.getId() + ") to " + size);
    }

    /**
     * Puts one of the max-size conditions (2..5) on the market, replacing any other max-size condition from this mod.
     */
    public static void setMaxSizeCondition(MarketAPI market, int maxSize) {
        if (market == null) return;
        if (maxSize < MIN_MAX_SIZE_CONDITION || maxSize > MAX_MAX_SIZE_CONDITION) {
            log.warn("UAFSS balance: no max-size condition for size " + maxSize + ", only "
                    + MIN_MAX_SIZE_CONDITION + " to " + MAX_MAX_SIZE_CONDITION + " exist");
            return;
        }
        for (int i = MIN_MAX_SIZE_CONDITION; i <= MAX_MAX_SIZE_CONDITION; i++) {
            String id = COND_MAX_SIZE_PREFIX + i;
            int guard = 0;
            while (market.hasCondition(id) && guard++ < 10) {
                market.removeCondition(id);
            }
        }
        market.addCondition(COND_MAX_SIZE_PREFIX + maxSize);
        market.reapplyConditions();
    }

    /**
     * If the market has more industries than it may have, adds +2 / +1 industry conditions
     * until the maximum equals the current number of industries.
     *
     * @return how much the limit was raised (0 if nothing was needed)
     */
    public static int raiseIndustryLimitToFit(MarketAPI market) {
        if (market == null) return 0;
        market.reapplyConditions();
        market.reapplyIndustries();

        int count = Misc.getNumIndustries(market);
        int max = Misc.getMaxIndustries(market);
        int missing = count - max;
        if (missing <= 0) return 0;

        // +2s first, then a +1 for an odd remainder (1 -> +1, 2 -> +2, 3 -> +2 and +1, ...).
        int remaining = missing;
        while (remaining >= 2) {
            market.addCondition(COND_INDUSTRIES_PLUS_2);
            remaining -= 2;
        }
        if (remaining == 1) {
            market.addCondition(COND_INDUSTRIES_PLUS_1);
        }
        market.reapplyConditions();

        if (Misc.getNumIndustries(market) > Misc.getMaxIndustries(market)) {
            log.warn("UAFSS balance: " + market.getName() + " still has more industries than its limit"
                    + " (the game may not stack two copies of the same condition)");
        }

        log.info("UAFSS balance: " + market.getName() + " (" + market.getId() + ") had " + count
                + " industries with a limit of " + max + ", raised limit to " + Misc.getMaxIndustries(market));
        return missing;
    }
}
