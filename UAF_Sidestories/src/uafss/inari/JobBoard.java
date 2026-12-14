package uafss.inari;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.CampaignFleetAPI;
import com.fs.starfarer.api.campaign.OptionPanelAPI;
import com.fs.starfarer.api.campaign.SectorEntityToken;
import com.fs.starfarer.api.campaign.StarSystemAPI;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.campaign.PersonImportance;
import com.fs.starfarer.api.impl.campaign.ids.Factions;
import com.fs.starfarer.api.impl.campaign.ids.FleetTypes;
import com.fs.starfarer.api.util.Misc;
import uafss.UAFSS_Util;
import uafss.quests.InariQuestIntel;

import java.util.ArrayList;
import java.util.List;

/**
 * Inari's normal contact jobs (design question 3.7): offered by the player's fleet type when talking to her,
 * kept for 30 days. Each success is one quest point; five quest points open the next upgrade chain.
 */
public final class JobBoard {
    private JobBoard() {}

    public static final String KEY = "$uafss_jobBoard";
    public static final float OFFER_DAYS = 30f;

    public static class Offer {
        public String type;      // trade, smuggle, bounty
        public String marketId;
        public int quantity;
        public int reward;
        public long created;
        public String label;
    }

    @SuppressWarnings("unchecked")
    public static List<Offer> offers() {
        Object o = UAFSS_Util.mem().get(KEY);
        if (o instanceof List) return (List<Offer>) o;
        List<Offer> l = new ArrayList<>();
        UAFSS_Util.mem().set(KEY, l);
        return l;
    }

    public static void refresh(MarketAPI here) {
        List<Offer> list = offers();
        list.removeIf(o -> Global.getSector().getClock().getElapsedDaysSince(o.created) > OFFER_DAYS
                || Global.getSector().getEconomy().getMarket(o.marketId) == null);
        if (!list.isEmpty()) return;
        float mult = payMult();
        if (UAFSS_Util.fleetHasCivilianCargo()) {
            MarketAPI dest = InariStory.pickUafMarket(here, true);
            Offer o = new Offer();
            o.type = "trade";
            o.marketId = dest.getId();
            o.quantity = (int) Math.max(50, Math.min(400, UAFSS_Util.cargoCapacity() * 0.4f) / 10 * 10);
            o.reward = (int) (o.quantity * 120 * mult) / 1000 * 1000;
            o.label = "Freight: " + o.quantity + " crates of surplus to " + dest.getName() + " (" + Misc.getDGSCredits(o.reward) + ")";
            add(list, o);
        }
        if (UAFSS_Util.fleetIsSmall() || !UAFSS_Util.fleetHasCivilianCargo()) {
            MarketAPI dest = InariStory.pickFreePort(here);
            if (dest != null) {
                Offer o = new Offer();
                o.type = "smuggle";
                o.marketId = dest.getId();
                o.quantity = 30;
                o.reward = (int) (18000 * mult) / 1000 * 1000;
                o.label = "Smuggling: a quiet package for " + dest.getName() + ", transponder off (" + Misc.getDGSCredits(o.reward) + ")";
                add(list, o);
            }
        }
        if (UAFSS_Util.fleetIsCombatCapable()) {
            MarketAPI near = InariStory.pickPirateMarket(here);
            if (near != null) {
                Offer o = new Offer();
                o.type = "bounty";
                o.marketId = near.getId();
                o.reward = (int) (30000 * mult) / 1000 * 1000;
                o.label = "Bounty: pirates preying on Auroran freighters near " + near.getContainingLocation().getName()
                        + " (" + Misc.getDGSCredits(o.reward) + ")";
                add(list, o);
            }
        }
    }

    private static void add(List<Offer> list, Offer o) {
        o.created = Global.getSector().getClock().getTimestamp();
        list.add(o);
    }

    static float payMult() {
        PersonImportance imp = InariStory.importance();
        switch (imp) {
            case VERY_LOW: return 0.6f;
            case LOW: return 1f;
            case MEDIUM: return 1.8f;
            case HIGH: return 3f;
            default: return 1f;
        }
    }

    public static void addOptions(OptionPanelAPI options) {
        List<Offer> list = offers();
        for (int i = 0; i < list.size(); i++) {
            options.addOption(list.get(i).label, "uafss_job_" + i);
        }
    }

    /** Builds the quest for the offer index stored in the option id. */
    public static InariQuestIntel accept(String indexStr, MarketAPI here) {
        List<Offer> list = offers();
        int idx;
        try { idx = Integer.parseInt(indexStr); } catch (Exception e) { return null; }
        if (idx < 0 || idx >= list.size()) return null;
        Offer o = list.remove(idx);
        MarketAPI dest = Global.getSector().getEconomy().getMarket(o.marketId);
        InariQuestIntel q;
        switch (o.type) {
            case "smuggle":
                q = InariStory.deliver("job", "Inari's Quiet Package", dest, o.quantity, true, 40, o.reward);
                q.description = "One of Inari's gray-market favours. Nobody asks, nobody scans.";
                break;
            case "bounty": {
                q = new InariQuestIntel("job", "Pirates on the Auroran Lanes");
                q.kind = InariQuestIntel.Kind.DESTROY;
                q.durationDays = 45;
                q.rewardCredits = o.reward;
                q.returnToGiver = true;
                q.description = "Pirates keep picking off freighters Inari's network depends on.";
                q.objectiveText = "Destroy the pirate raiders";
                SectorEntityToken anchor = dest.getPrimaryEntity();
                StarSystemAPI sys = anchor.getStarSystem();
                if (sys != null && !sys.getJumpPoints().isEmpty()) anchor = sys.getJumpPoints().get(0);
                CampaignFleetAPI f = InariStory.spawnNear(anchor, Factions.PIRATES, FleetTypes.PATROL_SMALL, "Lane Raiders",
                        40 * payMult(), 0, "job");
                q.addTarget(f);
                q.data.put("areaEntity", anchor);
                break;
            }
            default:
                q = InariStory.deliver("job", "Inari's Freight", dest, o.quantity, false, 45, o.reward);
                q.description = "Standard bar freight: a surplus lot that has to be somewhere else by yesterday.";
        }
        q.data.put("jobType", o.type);
        return q;
    }
}
