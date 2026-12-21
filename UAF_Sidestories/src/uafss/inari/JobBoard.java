package uafss.inari;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.CampaignFleetAPI;
import com.fs.starfarer.api.campaign.OptionPanelAPI;
import com.fs.starfarer.api.campaign.SectorEntityToken;
import com.fs.starfarer.api.campaign.StarSystemAPI;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.impl.campaign.ids.Factions;
import com.fs.starfarer.api.impl.campaign.ids.FleetTypes;
import com.fs.starfarer.api.util.Misc;
import uafss.UAFSS_Util;
import uafss.quests.InariQuestIntel;

import java.util.ArrayList;
import java.util.List;

/**
 * Inari's normal contact jobs: offered by the player's fleet type when talking to her, kept for 30 days.
 * Their size, value and number scale with her Connections (not with her importance or the player's fleet),
 * and so does the danger: raiders go after her deliveries more often, and harder. A contract negotiation is
 * on the board as well whenever none is running.
 */
public final class JobBoard {
    private JobBoard() {}

    public static final String KEY = "$uafss_jobBoard";
    public static final float OFFER_DAYS = 30f;

    public static class Offer {
        public String type;      // trade, smuggle, smuggle_pickup, bounty, nego
        public String marketId;
        public String pickupId;  // smuggle_pickup: where the goods are collected
        public String commodityId, weaponId;
        public int weaponQty;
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
        int freightRuns = 1 + (Connections.get() >= 25 ? 1 : 0) + (Connections.get() >= 60 ? 1 : 0);
        if (UAFSS_Util.fleetHasCivilianCargo()) for (int run = 0; run < freightRuns; run++) {
            MarketAPI dest = InariStory.pickUafMarket(here, true);
            InariQuestIntel probe = new InariQuestIntel("probe", "");
            InariStory.pickFreight(probe, mult);
            Offer o = fromProbe(probe);
            o.type = "trade";
            o.marketId = dest.getId();
            int units = probe.weaponId != null ? probe.weaponQty * 5 : probe.quantity;
            o.reward = (int) (Math.max(8000, units * 60) * mult) / 1000 * 1000;
            o.label = "Freight: " + probe.cargoLabel() + " to " + dest.getName() + " (" + Misc.getDGSCredits(o.reward) + ")";
            add(list, o);
        }
        if (UAFSS_Util.fleetIsSmall() || !UAFSS_Util.fleetHasCivilianCargo()) for (int run = 0; run < (Connections.get() >= 45 ? 2 : 1); run++) {
            MarketAPI dest = InariStory.pickFreePort(here);
            if (dest != null) {
                InariQuestIntel probe = new InariQuestIntel("probe", "");
                InariStory.pickContraband(probe, mult);
                Offer o = fromProbe(probe);
                o.type = "smuggle";
                o.marketId = dest.getId();
                o.reward = (int) (20000 * mult) / 1000 * 1000;
                o.label = "Smuggling: " + probe.cargoLabel() + " to " + dest.getName() + ", transponder off (" + Misc.getDGSCredits(o.reward) + ")";
                add(list, o);
            }
            // pick-up-and-deliver: collect contraband at a pirate or free port, run it into Federation space
            MarketAPI from = InariStory.pickPirateMarket(here);
            MarketAPI to = InariStory.pickUafMarket(here, true);
            if (from != null && to != null && from != to) {
                InariQuestIntel probe = new InariQuestIntel("probe", "");
                InariStory.pickContraband(probe, mult);
                Offer o = fromProbe(probe);
                o.type = "smuggle_pickup";
                o.pickupId = from.getId();
                o.marketId = to.getId();
                o.reward = (int) (32000 * mult) / 1000 * 1000;
                o.label = "Smuggling: collect " + probe.cargoLabel() + " at " + from.getName() + " and slip it into " + to.getName()
                        + ", transponder off (" + Misc.getDGSCredits(o.reward) + ")";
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
        if (InariQuestIntel.get("nego") == null) {
            MarketAPI t = Negotiations.pickTarget(here);
            if (t != null) {
                Offer o = new Offer();
                o.type = "nego";
                o.marketId = t.getId();
                boolean trade = Negotiations.isTradeContract(t);
                o.reward = Negotiations.reward(trade);
                o.label = (trade ? "Negotiate a trade contract" : "Negotiate a back-channel smuggling contract") + " with "
                        + t.getFaction().getDisplayNameWithArticle() + " at " + t.getName() + " (" + Misc.getDGSCredits(o.reward) + ", raises her Connections)";
                add(list, o);
            }
        }
    }

    private static Offer fromProbe(InariQuestIntel probe) {
        Offer o = new Offer();
        o.commodityId = probe.commodityId;
        o.quantity = probe.quantity;
        o.weaponId = probe.weaponId;
        o.weaponQty = probe.weaponQty;
        return o;
    }

    private static void applyCargo(InariQuestIntel q, Offer o, MarketAPI dest) {
        if (o.commodityId == null && o.weaponId == null) return;   // offers saved before cargo was stored
        q.commodityId = o.commodityId;
        q.quantity = o.quantity;
        q.weaponId = o.weaponId;
        q.weaponQty = o.weaponQty;
        q.objectiveText = "Deliver " + q.cargoLabel() + " to " + dest.getName() + (q.needsTransponderOff ? " with your transponder off" : "");
    }

    private static void add(List<Offer> list, Offer o) {
        o.created = Global.getSector().getClock().getTimestamp();
        list.add(o);
    }

    /** Scales pay and amounts with Inari's Connections. */
    static float payMult() {
        return Connections.scale();
    }

    public static void addOptions(OptionPanelAPI options) {
        List<Offer> list = offers();
        boolean slotFree = InariStory.openJobs() < Connections.jobSlots();
        boolean negoFree = InariQuestIntel.get("nego") == null;
        for (int i = 0; i < list.size(); i++) {
            Offer o = list.get(i);
            options.addOption(o.label, "uafss_job_" + i);
            if ("nego".equals(o.type) ? !negoFree : !slotFree) {
                options.setEnabled("uafss_job_" + i, false);
                options.setTooltip("uafss_job_" + i, "nego".equals(o.type) ? "You are already negotiating a contract for her."
                        : "Inari won't give you more jobs at once than her network can cover (" + Connections.jobSlots() + " at her current Connections).");
            }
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
        String id = InariStory.freeJobId();
        switch (o.type) {
            case "nego": {
                boolean trade = Negotiations.isTradeContract(dest);
                return Negotiations.createNego(dest, trade, o.reward);
            }
            case "smuggle":
                q = InariStory.deliver(id, "Inari's Quiet Package", dest, true, 40, o.reward, payMult());
                applyCargo(q, o, dest);
                q.description = "One of Inari's gray-market favours. Nobody asks, nobody scans.";
                break;
            case "smuggle_pickup": {
                q = InariStory.deliver(id, "Inari's Back Door", dest, true, 50, o.reward, payMult());
                applyCargo(q, o, dest);
                MarketAPI from = Global.getSector().getEconomy().getMarket(o.pickupId);
                if (from != null) {
                    q.pickupMarketId = from.getId();
                    q.objectiveText = "Collect " + q.cargoLabel() + " at " + from.getName() + ", then deliver it to " + dest.getName()
                            + " with your transponder off";
                }
                q.description = "A friend of a friend has goods that need to reach Federation space without passing customs.";
                break;
            }
            case "bounty": {
                q = new InariQuestIntel(id, "Pirates on the Auroran Lanes");
                q.kind = InariQuestIntel.Kind.DESTROY;
                q.durationDays = 45;
                q.rewardCredits = o.reward;
                q.returnToGiver = true;
                q.description = "Pirates keep picking off freighters Inari's network depends on.";
                SectorEntityToken anchor = dest.getPrimaryEntity();
                StarSystemAPI sys = anchor.getStarSystem();
                if (sys != null && !sys.getJumpPoints().isEmpty()) anchor = sys.getJumpPoints().get(0);
                q.objectiveText = "Destroy the pirate raiders near " + InariStory.where(anchor);
                CampaignFleetAPI f = InariStory.spawnNear(anchor, Factions.PIRATES, FleetTypes.PATROL_SMALL, "Lane Raiders",
                        40 * payMult(), 0, id);
                q.addTarget(f);
                // past 100 Connections the raiders she sends you after have friends
                if (Connections.hard()) {
                    CampaignFleetAPI escort = InariStory.spawnNear(anchor, Factions.PIRATES, FleetTypes.PATROL_MEDIUM, "Lane Raider Escort",
                            40 * payMult() * Connections.danger(), 0, id);
                    q.addTarget(escort);
                    q.objectiveText += " (two fleets)";
                }
                q.data.put("areaEntity", anchor);
                break;
            }
            default:
                q = InariStory.deliver(id, "Inari's Freight", dest, false, 45, o.reward, payMult());
                applyCargo(q, o, dest);
                q.description = "Standard bar freight: a surplus lot that has to be somewhere else by yesterday.";
        }
        q.data.put("jobType", o.type);
        // past 100 Connections her clients pay for speed: shorter deadlines
        if (q.kind == InariQuestIntel.Kind.DELIVER && Connections.hard()) q.durationDays = Math.max(20f, q.durationDays * Connections.deadlineMult());
        // the further her network reaches, the more her cargo is worth stealing
        if (q.kind == InariQuestIntel.Kind.DELIVER && new java.util.Random().nextFloat() < Connections.raidChance()) {
            q.data.put("raidFP", Connections.raidStrength());
        }
        return q;
    }
}
