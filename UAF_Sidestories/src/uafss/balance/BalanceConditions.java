package uafss.balance;

import com.fs.starfarer.api.combat.StatBonus;
import com.fs.starfarer.api.impl.campaign.econ.BaseMarketConditionPlugin;
import com.fs.starfarer.api.impl.campaign.ids.Stats;
import com.fs.starfarer.api.ui.TooltipMakerAPI;
import com.fs.starfarer.api.util.Misc;

/** Market conditions that change the industry limit or cap colony size (ids cstm_* in market_conditions.csv). */
public final class BalanceConditions {
    private BalanceConditions() {}

    /**
     * Changes the maximum number of industries a market can have by a fixed amount.
     * Subclasses only provide the amount (+2, +1, -1, -2).
     */
    public abstract static class BaseIndustryLimitCondition extends BaseMarketConditionPlugin {

        protected abstract int getIndustryDelta();

        @Override
        public void apply(String id) {
            market.getStats().getDynamic().getMod(Stats.MAX_INDUSTRIES)
                    .modifyFlat(getModId(), getIndustryDelta(), condition.getName());
        }

        @Override
        public void unapply(String id) {
            market.getStats().getDynamic().getMod(Stats.MAX_INDUSTRIES).unmodifyFlat(getModId());
        }

        @Override
        protected void createTooltipAfterDescription(TooltipMakerAPI tooltip, boolean expanded) {
            super.createTooltipAfterDescription(tooltip, expanded);
            int delta = getIndustryDelta();
            String sign = delta > 0 ? "+" : "";
            tooltip.addPara("%s maximum number of industries.", 10f,
                    delta > 0 ? Misc.getHighlightColor() : Misc.getNegativeHighlightColor(),
                    sign + delta);
        }
    }

    public static class IndustryLimitPlus2 extends BaseIndustryLimitCondition {
        @Override
        protected int getIndustryDelta() { return 2; }
    }

    public static class IndustryLimitPlus1 extends BaseIndustryLimitCondition {
        @Override
        protected int getIndustryDelta() { return 1; }
    }

    public static class IndustryLimitMinus1 extends BaseIndustryLimitCondition {
        @Override
        protected int getIndustryDelta() { return -1; }
    }

    public static class IndustryLimitMinus2 extends BaseIndustryLimitCondition {
        @Override
        protected int getIndustryDelta() { return -2; }
    }

    /**
     * Caps the maximum size a market can grow to.
     * The game reads the limit from Misc.getMaxMarketSize(), which is the MAX_MARKET_SIZE stat applied
     * to Misc.MAX_COLONY_SIZE. This condition adds whatever (negative) flat modifier is needed so the
     * result equals the cap. It never raises the limit if something else already keeps it lower.
     */
    public abstract static class BaseMaxSizeCondition extends BaseMarketConditionPlugin {

        protected abstract int getMaxSize();

        @Override
        public void apply(String id) {
            StatBonus stat = market.getStats().getDynamic().getMod(Stats.MAX_MARKET_SIZE);
            stat.unmodifyFlat(getModId());

            float current = stat.computeEffective(Misc.MAX_COLONY_SIZE);
            int cap = getMaxSize();
            if (current <= cap) return;

            float mult = stat.getMult();
            if (mult <= 0f) mult = 1f;
            // computeEffective = (base * (1 + percent/100) + flat) * mult, so adding (cap - current) / mult lands on cap
            stat.modifyFlat(getModId(), (cap - current) / mult, condition.getName());
        }

        @Override
        public void unapply(String id) {
            market.getStats().getDynamic().getMod(Stats.MAX_MARKET_SIZE).unmodifyFlat(getModId());
        }

        @Override
        protected void createTooltipAfterDescription(TooltipMakerAPI tooltip, boolean expanded) {
            super.createTooltipAfterDescription(tooltip, expanded);
            tooltip.addPara("Maximum colony size: %s.", 10f, Misc.getHighlightColor(), "" + getMaxSize());
        }
    }

    public static class MaxSize5 extends BaseMaxSizeCondition {
        @Override
        protected int getMaxSize() { return 5; }
    }

    public static class MaxSize4 extends BaseMaxSizeCondition {
        @Override
        protected int getMaxSize() { return 4; }
    }

    public static class MaxSize3 extends BaseMaxSizeCondition {
        @Override
        protected int getMaxSize() { return 3; }
    }

    public static class MaxSize2 extends BaseMaxSizeCondition {
        @Override
        protected int getMaxSize() { return 2; }
    }
}
