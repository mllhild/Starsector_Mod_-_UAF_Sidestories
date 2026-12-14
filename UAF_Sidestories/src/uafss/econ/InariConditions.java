package uafss.econ;

import com.fs.starfarer.api.impl.campaign.econ.BaseMarketConditionPlugin;
import com.fs.starfarer.api.impl.campaign.ids.Stats;
import com.fs.starfarer.api.ui.TooltipMakerAPI;
import com.fs.starfarer.api.util.Misc;
import uafss.UAFSS_Util;

/** Market conditions used by the Inari line. */
public final class InariConditions {
    private InariConditions() {}

    /** Entiaris under Inari: Access +10, Production +1 from her post, plus what the governing missions earned. */
    public static class Governance extends BaseMarketConditionPlugin {
        @Override
        public void apply(String id) {
            int stab = UAFSS_Util.getInt("uafss_ent_stab");
            int acc = UAFSS_Util.getInt("uafss_ent_access");
            if (stab > 0) market.getStability().modifyFlat(id, stab, "Inari's governing missions");
            if (acc > 0) market.getAccessibilityMod().modifyFlat(id, acc / 100f, "Inari's governing missions");
        }
        @Override
        public void unapply(String id) {
            market.getStability().unmodifyFlat(id);
            market.getAccessibilityMod().unmodifyFlat(id);
        }
        @Override
        protected void createTooltipAfterDescription(TooltipMakerAPI tooltip, boolean expanded) {
            tooltip.addPara("Relief convoys and bounties for Inari: %s stability, %s accessibility (caps +2 and +20%%).", 10f,
                    Misc.getHighlightColor(), "+" + UAFSS_Util.getInt("uafss_ent_stab"), "+" + UAFSS_Util.getInt("uafss_ent_access") + "%");
        }
    }

    /** Hem Fayette station colony: hard size cap of 4. */
    public static class HemFayetteStation extends BaseMarketConditionPlugin {
        @Override
        public void apply(String id) {
            market.getStats().getDynamic().getMod(Stats.MAX_MARKET_SIZE).modifyFlat(id, 4 - Misc.MAX_COLONY_SIZE);
        }
        @Override
        public void unapply(String id) {
            market.getStats().getDynamic().getMod(Stats.MAX_MARKET_SIZE).unmodifyFlat(id);
        }
        @Override
        protected void createTooltipAfterDescription(TooltipMakerAPI tooltip, boolean expanded) {
            tooltip.addPara("Maximum colony size: %s.", 10f, Misc.getHighlightColor(), "4");
        }
    }

    /** The Jac-Kals' covert blockade: -20% accessibility until Sanctions & Sabotage is done. */
    public static class Blockade extends BaseMarketConditionPlugin {
        @Override
        public void apply(String id) {
            market.getAccessibilityMod().modifyFlat(id, -0.2f, "Covert blockade");
        }
        @Override
        public void unapply(String id) {
            market.getAccessibilityMod().unmodifyFlat(id);
        }
        @Override
        protected void createTooltipAfterDescription(TooltipMakerAPI tooltip, boolean expanded) {
            tooltip.addPara("%s accessibility.", 10f, Misc.getNegativeHighlightColor(), "-20%");
        }
    }
}
