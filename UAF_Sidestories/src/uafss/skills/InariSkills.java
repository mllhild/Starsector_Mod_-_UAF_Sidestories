package uafss.skills;

import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.characters.CharacterStatsSkillEffect;
import com.fs.starfarer.api.characters.MarketSkillEffect;
import com.fs.starfarer.api.characters.MutableCharacterStatsAPI;
import com.fs.starfarer.api.characters.ShipSkillEffect;
import com.fs.starfarer.api.combat.MutableShipStatsAPI;
import com.fs.starfarer.api.combat.ShipAPI;
import com.fs.starfarer.api.impl.campaign.ids.Stats;

/** Inari's custom skills (file 10): two administrator skills and her partner-only officer skill. */
public final class InariSkills {
    private InariSkills() {}

    /**
     * Logistics Savant, part 1, scaled by her Connections (issue 25): +10% accessibility per 50 Connections,
     * and -1 stability per 50 Connections above 100.
     */
    public static class Access implements MarketSkillEffect {
        public void apply(MarketAPI market, String id, float level) {
            float acc = uafss.inari.Connections.adminAccess();
            int stab = uafss.inari.Connections.adminStabilityPenalty();
            if (acc > 0) market.getAccessibilityMod().modifyFlat(id, acc, "Inari's network");
            else market.getAccessibilityMod().unmodifyFlat(id);
            if (stab > 0) market.getStability().modifyFlat(id, -stab, "Enemies of Inari's network");
            else market.getStability().unmodifyFlat(id);
        }
        public void unapply(MarketAPI market, String id) {
            market.getAccessibilityMod().unmodifyFlat(id);
            market.getStability().unmodifyFlat(id);
        }
        public String getEffectDescription(float level) {
            int c = uafss.inari.Connections.get();
            int acc = Math.round(uafss.inari.Connections.adminAccess() * 100f);
            int stab = uafss.inari.Connections.adminStabilityPenalty();
            return "+10% accessibility per 50 Connections, -1 stability per 50 Connections above 100 (now " + c
                    + " Connections: +" + acc + "% accessibility" + (stab > 0 ? ", -" + stab + " stability" : "") + ")";
        }
        public String getEffectPerLevelDescription() { return null; }
        public ScopeDescription getScopeDescription() { return ScopeDescription.GOVERNED_OUTPOST; }
    }

    /** Logistics Savant, part 2: +1 production for every industry on the governed colony. */
    public static class Production implements CharacterStatsSkillEffect {
        public void apply(MutableCharacterStatsAPI stats, String id, float level) {
            stats.getDynamic().getMod(Stats.SUPPLY_BONUS_MOD).modifyFlat(id, 1);
        }
        public void unapply(MutableCharacterStatsAPI stats, String id) {
            stats.getDynamic().getMod(Stats.SUPPLY_BONUS_MOD).unmodifyFlat(id);
        }
        public String getEffectDescription(float level) { return "All industries supply 1 more unit of all the commodities they produce"; }
        public String getEffectPerLevelDescription() { return null; }
        public ScopeDescription getScopeDescription() { return ScopeDescription.GOVERNED_OUTPOST; }
    }

    /** Steady Hand: +1 stability (earned by governing Entiaris, or the 500 marines mission). */
    public static class Stability implements MarketSkillEffect {
        public void apply(MarketAPI market, String id, float level) {
            market.getStability().modifyFlat(id, 1, "Inari's steady hand");
        }
        public void unapply(MarketAPI market, String id) {
            market.getStability().unmodifyFlat(id);
        }
        public String getEffectDescription(float level) { return "+1 stability"; }
        public String getEffectPerLevelDescription() { return null; }
        public ScopeDescription getScopeDescription() { return ScopeDescription.GOVERNED_OUTPOST; }
    }

    /** Sultry Fox: +15% maximum combat readiness for the ship she captains only (design question 3.5). */
    public static class SultryFox implements ShipSkillEffect {
        public void apply(MutableShipStatsAPI stats, ShipAPI.HullSize hullSize, String id, float level) {
            stats.getMaxCombatReadiness().modifyFlat(id, 0.15f, "Sultry Fox");
        }
        public void unapply(MutableShipStatsAPI stats, ShipAPI.HullSize hullSize, String id) {
            stats.getMaxCombatReadiness().unmodify(id);
        }
        public String getEffectDescription(float level) { return "+15% maximum combat readiness"; }
        public String getEffectPerLevelDescription() { return null; }
        public ScopeDescription getScopeDescription() { return ScopeDescription.PILOTED_SHIP; }
    }
}
