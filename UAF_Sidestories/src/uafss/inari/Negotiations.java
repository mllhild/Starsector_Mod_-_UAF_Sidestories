package uafss.inari;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.*;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.impl.campaign.ids.Factions;
import com.fs.starfarer.api.impl.campaign.ids.FleetTypes;
import com.fs.starfarer.api.impl.campaign.ids.Ranks;
import com.fs.starfarer.api.util.Misc;
import com.fs.starfarer.api.util.WeightedRandomPicker;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;
import uafss.people.UAFSS_People;
import uafss.quests.InariQuestIntel;
import uafss.quests.InariQuestIntel.Kind;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Contract negotiations, Inari's way of growing her Connections.
 *
 * "nego": the player meets a trade representative of another faction for her. If the UAF is on good terms with
 * that faction it is a trade contract, otherwise a smuggling contract (met with the transponder off). The other
 * side wants a favour first: a shipment of something they lack, or raiders cleared from their space. A signing
 * bonus can replace the favour. Reporting the signed contract to Inari raises her Connections.
 *
 * "envoy": Inari comes along as a passenger to negotiate with an old friend herself (Nia Auroria at Vermilion,
 * Alexandra on Nur, Rena "Miss Choco Lava" Jac-Al on Favonius), then the player takes her home to New Aurora.
 */
public final class Negotiations {
    private Negotiations() {}

    // ================================================================== regular negotiations

    /** A market of another faction to negotiate with: size 4+, not UAF, not the player, preferably near New Aurora. */
    public static MarketAPI pickTarget(MarketAPI exclude) {
        MarketAPI na = UAFSS_Util.newAurora();
        List<MarketAPI> list = new ArrayList<>();
        for (MarketAPI m : Global.getSector().getEconomy().getMarketsCopy()) {
            if (m.isHidden() || m == exclude || m.isPlayerOwned() || m.getSize() < 4) continue;
            if (UAFSS_Ids.UAF.equals(m.getFactionId()) || Factions.PLAYER.equals(m.getFactionId())) continue;
            if (m.getPrimaryEntity() == null || m.getPrimaryEntity().getContainingLocation() == null) continue;
            list.add(m);
        }
        if (list.isEmpty()) return null;
        if (na != null) {
            final MarketAPI ref = na;
            list.sort((a, b) -> Float.compare(Misc.getDistanceLY(a.getLocationInHyperspace(), ref.getLocationInHyperspace()),
                    Misc.getDistanceLY(b.getLocationInHyperspace(), ref.getLocationInHyperspace())));
        }
        WeightedRandomPicker<MarketAPI> picker = new WeightedRandomPicker<>();
        // more Connections, longer reach
        int n = Math.min(list.size(), 6 + Connections.get() / 8);
        for (int i = 0; i < n; i++) picker.add(list.get(i));
        return picker.pick();
    }

    /** Trade contract if the UAF is at least favourable with the faction, otherwise smuggling. */
    public static boolean isTradeContract(MarketAPI m) {
        FactionAPI uaf = Global.getSector().getFaction(UAFSS_Ids.UAF);
        if (uaf == null || m == null) return false;
        return uaf.getRelationship(m.getFactionId()) >= 0.1f;
    }

    public static int reward(boolean trade) {
        return (int) ((trade ? 25000 : 35000) * Connections.scale()) / 1000 * 1000;
    }

    public static InariQuestIntel createNego(MarketAPI target, boolean trade, int reward) {
        InariQuestIntel q = new InariQuestIntel("nego", trade ? "Inari's Trade Contract" : "Inari's Back-Channel Contract");
        q.kind = Kind.VISIT;
        q.destMarketId = target.getId();
        q.durationDays = 90;
        q.rewardCredits = reward;
        q.needsTransponderOff = !trade;
        PersonAPI rep = target.getFaction().createRandomPerson();
        rep.setRankId(Ranks.CITIZEN);
        rep.setPostId(trade ? Ranks.POST_TRADER : Ranks.POST_SMUGGLER);
        rep.setMarket(target);
        q.data.put("rep", rep);
        q.data.put("contract", trade ? "trade" : "smuggle");
        q.data.put("stage", "meet");
        q.description = trade
                ? "Inari wants a standing freight contract with " + target.getFaction().getDisplayNameWithArticle()
                  + ". She sends you to negotiate it with their trade representative, " + rep.getNameString() + "."
                : "The UAF and " + target.getFaction().getDisplayNameWithArticle() + " are not on speaking terms, so Inari wants "
                  + "a quiet back-channel contract instead. Her contact there is " + rep.getNameString() + ".";
        q.objectiveText = "Meet " + rep.getNameString() + " at " + target.getName() + (trade ? "" : " with your transponder off");
        q.returnText = "Report the signed contract to Inari.";
        return q;
    }

    public static InariQuestIntel active() {
        return InariQuestIntel.get("nego");
    }

    static String stage(InariQuestIntel q) {
        Object s = q.data.get("stage");
        return s == null ? "" : s.toString();
    }

    public static boolean meetHere(MarketAPI here) {
        InariQuestIntel q = active();
        return q != null && InariQuestIntel.ACTIVE.equals(q.status) && "meet".equals(stage(q)) && here != null
                && here.getId().equals(q.destMarketId);
    }

    public static boolean meetBlocked() {
        InariQuestIntel q = active();
        return q != null && q.needsTransponderOff && UAFSS_Util.pf().isTransponderOn();
    }

    /** The meeting: the representative names the favour; options for the rules to handle. */
    public static void meet(InteractionDialogAPI dialog) {
        InariQuestIntel q = active();
        if (q == null || dialog == null) return;
        PersonAPI rep = (PersonAPI) q.data.get("rep");
        MarketAPI m = q.destMarket();
        boolean trade = "trade".equals(q.data.get("contract"));
        TextPanelAPI t = dialog.getTextPanel();
        if (rep != null) dialog.getVisualPanel().showPersonInfo(rep, true, false);
        Random r = new Random();
        if (q.data.get("favor") == null) {
            q.data.put("favor", r.nextBoolean() ? "goods" : "pirates");
            q.data.put("favorCommodity", InariStory.pickShortage(m));
            q.data.put("favorQty", Math.max(40, Math.round(60 * Connections.scale() / 10f) * 10));
        }
        String name = rep != null ? rep.getNameString() : "The representative";
        if (trade) {
            t.addPara(name + " receives you in a glass-walled office above the cargo docks and reads Inari's proposal twice. "
                    + "\"LaFayette. I know the name. The terms are fair, which makes me suspicious, so let's say you prove her people deliver.\"");
        } else {
            t.addPara(name + " meets you in a sealed cargo bay where the cameras have been unplugged. "
                    + "\"The Federation and my bosses don't talk. That's fine. Their customs officers don't talk to me either. "
                    + "But nobody signs anything with a fox they've never seen, so you'll do me a favour first.\"");
        }
        String c = String.valueOf(q.data.get("favorCommodity"));
        int qty = (Integer) q.data.get("favorQty");
        if ("goods".equals(q.data.get("favor"))) {
            t.addPara("\"We're short of " + Global.getSettings().getCommoditySpec(c).getLowerCaseName() + ". Bring me " + qty
                    + " units and the contract is signed the same day.\"");
        } else {
            t.addPara("\"Raiders have been hitting our freighters at the edge of the system. Clear them out and I'll sign.\"");
        }
        int bonus = signingBonus(q);
        t.addPara("\"Or,\" " + (rep != null ? rep.getHeOrShe() : "they") + " adds, \"a signing bonus of " + Misc.getDGSCredits(bonus)
                + " would make the favour unnecessary.\"");
        OptionPanelAPI o = dialog.getOptionPanel();
        o.clearOptions();
        o.addOption("goods".equals(q.data.get("favor")) ? "Agree to bring the goods" : "Agree to deal with the raiders", "uafss_nego_favor");
        o.addOption("Pay the signing bonus (" + Misc.getDGSCredits(bonus) + ")", "uafss_nego_pay");
        if (UAFSS_Util.pf().getCargo().getCredits().get() < bonus) {
            o.setEnabled("uafss_nego_pay", false);
            o.setTooltip("uafss_nego_pay", "You don't have enough credits.");
        }
        o.addOption("Think it over and come back later", "uafss_nego_later");
    }

    static int signingBonus(InariQuestIntel q) {
        return Math.max(10000, (int) (q.rewardCredits * 0.6f) / 1000 * 1000);
    }

    public static void agreeFavor(TextPanelAPI text) {
        InariQuestIntel q = active();
        if (q == null) return;
        PersonAPI rep = (PersonAPI) q.data.get("rep");
        MarketAPI m = q.destMarket();
        String name = rep != null ? rep.getNameString() : "the representative";
        q.data.put("stage", "favor");
        if ("goods".equals(q.data.get("favor"))) {
            q.kind = Kind.PROCURE;
            q.commodityId = String.valueOf(q.data.get("favorCommodity"));
            q.quantity = (Integer) q.data.get("favorQty");
            q.needsTransponderOff = false;
            q.objectiveText = "Bring " + q.cargoLabel() + " to " + name + " at " + m.getName();
        } else {
            SectorEntityToken anchor = m.getPrimaryEntity();
            StarSystemAPI sys = anchor.getStarSystem();
            if (sys != null && !sys.getJumpPoints().isEmpty()) anchor = sys.getJumpPoints().get(new Random().nextInt(sys.getJumpPoints().size()));
            Misc.makeUnimportant(m.getPrimaryEntity(), "uafss_nego");
            q.kind = Kind.DESTROY;
            q.destMarketId = null;
            q.needsTransponderOff = false;
            CampaignFleetAPI f = InariStory.spawnNear(anchor, Factions.PIRATES, FleetTypes.PATROL_SMALL, "Freighter Raiders",
                    30 + Connections.get() * 0.8f, 0, "nego");
            q.addTarget(f);
            q.data.put("areaEntity", anchor);
            q.objectiveText = "Destroy the raiders near " + InariStory.where(anchor) + " for " + name;
        }
        if (text != null) text.addPara("\"Then we have an understanding.\"");
    }

    public static void paySigningBonus(TextPanelAPI text) {
        InariQuestIntel q = active();
        if (q == null) return;
        int bonus = signingBonus(q);
        UAFSS_Util.pf().getCargo().getCredits().subtract(bonus);
        if (text != null) com.fs.starfarer.api.impl.campaign.rulecmd.AddRemoveCommodity.addCreditsLossText(bonus, text);
        if (text != null) text.addPara("The bonus clears, and the contract is signed with a flourish. \"Give Miss LaFayette my regards.\"");
        q.data.put("stage", "signed");
        q.objectiveComplete(text);
    }

    /** Called when the favour is done (goods handed over or raiders destroyed). */
    public static void onFavorDone(InariQuestIntel q) {
        q.data.put("stage", "signed");
        PersonAPI rep = (PersonAPI) q.data.get("rep");
        InariStory.news(q.title, (rep != null ? rep.getNameString() : "The representative") + " signs Inari's contract. Report it to her.");
    }

    public static void onCompleted(InariQuestIntel q, TextPanelAPI text) {
        boolean trade = "trade".equals(q.data.get("contract"));
        Connections.add(trade ? 5 : 6, trade ? "trade contract" : "back-channel contract", text);
        UAFSS_Util.addInt("uafss_inari_negoDone", 1);
    }

    // ================================================================== escorted negotiations

    public static final String[] FRIENDS = {"nia", "alexandra", "rena"};

    public static int minConnections(String friend) {
        switch (friend) {
            case "nia": return 15;
            case "alexandra": return 30;
            default: return 50;
        }
    }

    public static String friendName(String friend) {
        switch (friend) {
            case "nia": return "Nia Auroria";
            case "alexandra": return "Alexandra";
            default: return "Rena \"Miss Choco Lava\" Jac-Al";
        }
    }

    public static String friendPersonId(String friend) {
        switch (friend) {
            case "nia": return UAFSS_Ids.UAF_NIA;
            case "alexandra": return UAFSS_Ids.UAF_ALEXANDRA;
            default: return UAFSS_Ids.RENA;
        }
    }

    public static MarketAPI friendMarket(String friend) {
        MarketAPI m;
        switch (friend) {
            case "nia": m = UAFSS_Util.findMarket(UAFSS_Ids.UAF_VERMILION_MARKET); break;
            case "alexandra": m = UAFSS_Util.findMarket(UAFSS_Ids.UAF_NUR_MARKET); break;
            default: m = UAFSS_Util.findMarket(UAFSS_Ids.UAF_FAVONIUS_MARKET);
        }
        if (m == null) {
            PersonAPI p = UAFSS_Util.person(friendPersonId(friend));
            if (p != null) m = p.getMarket();
        }
        return m;
    }

    public static boolean aboard() {
        return UAFSS_Util.flag("uafss_inari_aboard");
    }

    public static InariQuestIntel startEnvoy(String friend, TextPanelAPI text) {
        MarketAPI m = friendMarket(friend);
        if (m == null) return null;
        InariQuestIntel q = new InariQuestIntel("envoy", "Inari's Old Friends: " + friendName(friend));
        q.kind = Kind.VISIT;
        q.destMarketId = m.getId();
        q.durationDays = 120;
        q.rewardCredits = (int) (15000 * Connections.scale()) / 1000 * 1000;
        q.returnToGiver = false;
        q.data.put("friend", friend);
        q.data.put("stage", "travel");
        q.description = "Inari wants to negotiate with " + friendName(friend) + " in person, and she is travelling as a passenger on your flagship.";
        q.objectiveText = "Take Inari to " + friendName(friend) + " at " + m.getName();
        UAFSS_Util.setFlag("uafss_inari_aboard", true);
        UAFSS_People.removeFromMarket(UAFSS_Ids.INARI);
        if (friend.equals("rena")) UAFSS_People.placeAt(UAFSS_Ids.RENA, m, false);
        q.start(text);
        if (text != null) UAFSS_Util.info(text, "Inari comes aboard as a passenger. You can visit her in the intel screen's Fleet tab, Passengers.");
        return q;
    }

    public static InariQuestIntel envoy() {
        return InariQuestIntel.get("envoy");
    }

    /** envoyHere friend : Inari is aboard and this is where that friend waits. */
    public static boolean envoyAt(String friend, MarketAPI here) {
        InariQuestIntel q = envoy();
        return q != null && InariQuestIntel.ACTIVE.equals(q.status) && "travel".equals(stage(q))
                && friend.equals(q.data.get("friend")) && here != null && here.getId().equals(q.destMarketId);
    }

    public static boolean envoyHome(MarketAPI here) {
        InariQuestIntel q = envoy();
        return q != null && InariQuestIntel.ACTIVE.equals(q.status) && "home".equals(stage(q)) && here != null
                && here.getId().equals(q.destMarketId);
    }

    /** The meeting is done: the deal is made, now take her home. */
    public static void envoyMet(TextPanelAPI text) {
        InariQuestIntel q = envoy();
        if (q == null) return;
        String friend = String.valueOf(q.data.get("friend"));
        UAFSS_Util.setFlag("uafss_envoy_" + friend + "_done", true);
        Connections.add(12, "deal with " + friendName(friend), text);
        UAFSS_Util.adjustPersonRel(UAFSS_Util.person(friendPersonId(friend)), 5, text);
        if (q.destEntity() != null) Misc.makeUnimportant(q.destEntity(), "uafss_envoy");
        MarketAPI home = UAFSS_Util.newAurora();
        q.data.put("stage", "home");
        q.destMarketId = home != null ? home.getId() : null;
        q.objectiveText = "Take Inari home to " + (home != null ? home.getName() : "New Aurora");
        if (q.destEntity() != null) Misc.makeImportant(q.destEntity(), "uafss_envoy");
    }

    /** At New Aurora: she disembarks and the job completes. */
    public static void envoyDone(TextPanelAPI text) {
        InariQuestIntel q = envoy();
        if (q == null) return;
        UAFSS_Util.adjustPersonRel(UAFSS_Util.inari(), 5, text);
        q.objectiveComplete(text);
    }

    /** Ends the passenger trip, however it ended: she goes back to her booth on New Aurora. */
    public static void disembark() {
        if (!aboard()) return;
        UAFSS_Util.setFlag("uafss_inari_aboard", false);
        MarketAPI home = UAFSS_Util.newAurora();
        if (home != null) InariStory.moveTo(home);
    }
}
