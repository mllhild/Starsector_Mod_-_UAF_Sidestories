package uafss.quests;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.*;
import com.fs.starfarer.api.campaign.comm.IntelInfoPlugin;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.campaign.listeners.FleetEventListener;
import com.fs.starfarer.api.impl.campaign.intel.BaseIntelPlugin;
import com.fs.starfarer.api.impl.campaign.ids.Tags;
import com.fs.starfarer.api.ui.ButtonAPI;
import com.fs.starfarer.api.ui.IntelUIAPI;
import com.fs.starfarer.api.ui.SectorMapAPI;
import com.fs.starfarer.api.ui.TooltipMakerAPI;
import com.fs.starfarer.api.util.Misc;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;
import uafss.inari.InariStory;

import java.awt.Color;
import java.util.*;

/**
 * One generic quest intel for every Inari mission. Each quest has a set of objectives
 * (deliver, procure, destroy fleets, visit) and a stage memory flag $global.uafss_q_[id]:
 * "active" while running, "done" when the objectives are met and the player must report back,
 * "complete" after the report, "failed" on timeout or abandonment.
 *
 * Rules decide the story; this class only tracks objectives and calls InariStory hooks.
 */
public class InariQuestIntel extends BaseIntelPlugin implements FleetEventListener {

    public enum Kind { DELIVER, PROCURE, DESTROY, VISIT, STORY }

    public static final String BUTTON_ABANDON = "uafss_abandon";
    public static final String ACTIVE = "active", DONE = "done", COMPLETE = "complete", FAILED = "failed";

    public String questId;
    public String title;
    public String giverName = "Inari LaFayette";
    public String description;
    public Kind kind = Kind.STORY;
    public String destMarketId;
    public String destEntityId;
    public String commodityId;
    public int quantity;
    public String commodity2Id;
    public int quantity2;
    /** Weapons as cargo (low-value bulk weapons for freight, launchers for smuggling). */
    public String weaponId;
    public int weaponQty;
    public boolean needsTransponderOff;
    /** Pick-up-and-deliver jobs: the cargo is collected here first, then taken to destMarketId. */
    public String pickupMarketId;
    public boolean pickedUp;
    /** Smuggling jobs: extra black-market suspicion where the contraband changes hands. */
    public float suspicion;
    public float durationDays = 60f;
    public long startTimestamp;
    public int rewardCredits;
    public boolean returnToGiver = true;
    public boolean canAbandon = true;
    public String objectiveText;
    public String returnText = "Report back to Inari.";
    public final List<CampaignFleetAPI> targets = new ArrayList<>();
    public int targetsToKill;
    public int targetsKilled;
    public boolean objectiveDone;
    public String status = ACTIVE;
    public final Map<String, Object> data = new HashMap<>();

    public InariQuestIntel(String questId, String title) {
        this.questId = questId;
        this.title = title;
        this.startTimestamp = Global.getSector().getClock().getTimestamp();
    }

    // -------------------------------------------------------------- lifecycle

    public InariQuestIntel start(TextPanelAPI text) {
        // only one instance per quest id
        InariQuestIntel old = get(questId);
        if (old != null && old != this) old.endQuiet();
        setMem(ACTIVE);
        Global.getSector().getIntelManager().addIntel(this, false, text);
        Global.getSector().addScript(this);
        setImportant(true);
        if (destEntity() != null) Misc.makeImportant(destEntity(), "uafss_" + questId);
        return this;
    }

    // -------------------------------------------------------------- cargo

    public boolean awaitingPickup() {
        return pickupMarketId != null && !pickedUp;
    }

    public MarketAPI pickupMarket() {
        return pickupMarketId == null ? null : Global.getSector().getEconomy().getMarket(pickupMarketId);
    }

    /** "150 Food", "4 Semibreve Launcher (L)", "80 Heavy Armaments and 300 Supplies". */
    public String cargoLabel() {
        List<String> parts = new ArrayList<>();
        if (commodityId != null && quantity > 0) parts.add(quantity + " " + Global.getSettings().getCommoditySpec(commodityId).getName());
        if (commodity2Id != null && quantity2 > 0) parts.add(quantity2 + " " + Global.getSettings().getCommoditySpec(commodity2Id).getName());
        if (weaponId != null && weaponQty > 0) parts.add(weaponQty + " " + Global.getSettings().getWeaponSpec(weaponId).getWeaponName());
        return Misc.getAndJoined(parts);
    }

    /** Puts the job's cargo into the player's holds (delivery jobs). */
    public void giveCargo(TextPanelAPI text, MarketAPI where) {
        CargoAPI c = Global.getSector().getPlayerFleet().getCargo();
        if (commodityId != null && quantity > 0) {
            c.addCommodity(commodityId, quantity);
            if (text != null) com.fs.starfarer.api.impl.campaign.rulecmd.AddRemoveCommodity.addCommodityGainText(commodityId, quantity, text);
        }
        if (weaponId != null && weaponQty > 0) {
            c.addWeapons(weaponId, weaponQty);
            if (text != null) com.fs.starfarer.api.impl.campaign.rulecmd.AddRemoveCommodity.addWeaponGainText(weaponId, weaponQty, text);
        }
        if (suspicion > 0 && where != null) {
            com.fs.starfarer.api.campaign.rules.MemoryAPI mem = where.getMemoryWithoutUpdate();
            float curr = mem.getFloat(com.fs.starfarer.api.impl.campaign.ids.MemFlags.MARKET_EXTRA_SUSPICION);
            mem.set(com.fs.starfarer.api.impl.campaign.ids.MemFlags.MARKET_EXTRA_SUSPICION, Math.min(1f, curr + suspicion), 30f);
            if (text != null) {
                text.setFontSmallInsignia();
                text.addPara("The hand-off did not go unnoticed: black market suspicion at %s increased.", Misc.getNegativeHighlightColor(), where.getName());
                text.setFontInsignia();
            }
        }
    }

    public boolean playerHasCargo() {
        CargoAPI c = Global.getSector().getPlayerFleet().getCargo();
        if (commodityId != null && quantity > 0 && c.getCommodityQuantity(commodityId) < quantity) return false;
        if (commodity2Id != null && quantity2 > 0 && c.getCommodityQuantity(commodity2Id) < quantity2) return false;
        if (weaponId != null && weaponQty > 0 && c.getNumWeapons(weaponId) < weaponQty) return false;
        return true;
    }

    public void takeCargo(TextPanelAPI text) {
        CargoAPI c = Global.getSector().getPlayerFleet().getCargo();
        if (commodityId != null && quantity > 0) {
            c.removeCommodity(commodityId, quantity);
            if (text != null) com.fs.starfarer.api.impl.campaign.rulecmd.AddRemoveCommodity.addCommodityLossText(commodityId, quantity, text);
        }
        if (commodity2Id != null && quantity2 > 0) {
            c.removeCommodity(commodity2Id, quantity2);
            if (text != null) com.fs.starfarer.api.impl.campaign.rulecmd.AddRemoveCommodity.addCommodityLossText(commodity2Id, quantity2, text);
        }
        if (weaponId != null && weaponQty > 0) {
            c.removeWeapons(weaponId, weaponQty);
            if (text != null) com.fs.starfarer.api.impl.campaign.rulecmd.AddRemoveCommodity.addWeaponLossText(weaponId, weaponQty, text);
        }
    }

    /** Pick-up jobs: the goods come aboard at the pick-up market, then the destination lights up. */
    public void pickUp(TextPanelAPI text, MarketAPI where) {
        if (!awaitingPickup()) return;
        if (pickupMarket() != null) Misc.makeUnimportant(pickupMarket().getPrimaryEntity(), "uafss_" + questId);
        pickedUp = true;
        giveCargo(text, where);
        if (destEntity() != null) Misc.makeImportant(destEntity(), "uafss_" + questId);
        notifyPlayer("pickup", text);
    }

    public static InariQuestIntel get(String questId) {
        for (IntelInfoPlugin p : Global.getSector().getIntelManager().getIntel(InariQuestIntel.class)) {
            InariQuestIntel q = (InariQuestIntel) p;
            if (q.questId.equals(questId) && !q.isEnded() && !q.isEnding()) return q;
        }
        return null;
    }

    public static List<InariQuestIntel> active() {
        List<InariQuestIntel> out = new ArrayList<>();
        for (IntelInfoPlugin p : Global.getSector().getIntelManager().getIntel(InariQuestIntel.class)) {
            InariQuestIntel q = (InariQuestIntel) p;
            if (!q.isEnded() && !q.isEnding()) out.add(q);
        }
        return out;
    }

    private void setMem(String value) {
        status = value;
        UAFSS_Util.setStr("uafss_q_" + questId, value);
    }

    @Override
    protected void advanceImpl(float amount) {
        if (!ACTIVE.equals(status) && !DONE.equals(status)) return;
        if (ACTIVE.equals(status) && durationDays > 0 && getDaysElapsed() > durationDays) {
            fail(null, "time ran out");
            return;
        }
        if (kind == Kind.DESTROY && !objectiveDone && targetsToKill > 0 && targetsKilled >= targetsToKill) {
            objectiveComplete(null);
        }
    }

    public float getDaysElapsed() {
        return Global.getSector().getClock().getElapsedDaysSince(startTimestamp);
    }

    public float getDaysLeft() {
        return Math.max(0, durationDays - getDaysElapsed());
    }

    /** Objectives met. Either waits for the report to Inari or completes directly. */
    public void objectiveComplete(TextPanelAPI text) {
        if (objectiveDone) return;
        objectiveDone = true;
        cleanupMarkers();
        if (returnToGiver) {
            setMem(DONE);
            notifyPlayer("objective", text);
            InariStory.onObjectiveDone(this, text);
        } else {
            complete(text);
        }
    }

    /** Called from rules on the report to Inari (or directly when no report is needed). */
    public void complete(TextPanelAPI text) {
        if (COMPLETE.equals(status)) return;
        setMem(COMPLETE);
        cleanupMarkers();
        despawnTargets();
        handOverRecoveredCargo(text);
        if (rewardCredits > 0) {
            Global.getSector().getPlayerFleet().getCargo().getCredits().add(rewardCredits);
            if (text != null) com.fs.starfarer.api.impl.campaign.rulecmd.AddRemoveCommodity.addCreditsGainText(rewardCredits, text);
        }
        InariStory.onQuestCompleted(this, text);
        notifyPlayer("complete", text);
        endAfterDelay();
    }

    /** Cargo recovered for Inari (data "returnCargo": commodity id to amount) goes to her at the report. */
    @SuppressWarnings("unchecked")
    private void handOverRecoveredCargo(TextPanelAPI text) {
        Object o = data.get("returnCargo");
        if (!(o instanceof Map)) return;
        CargoAPI c = Global.getSector().getPlayerFleet().getCargo();
        float want = 0, got = 0;
        for (Map.Entry<String, Integer> e : ((Map<String, Integer>) o).entrySet()) {
            float have = Math.min(e.getValue(), c.getCommodityQuantity(e.getKey()));
            want += e.getValue();
            got += have;
            if (have > 0) {
                c.removeCommodity(e.getKey(), have);
                if (text != null) com.fs.starfarer.api.impl.campaign.rulecmd.AddRemoveCommodity.addCommodityLossText(e.getKey(), (int) have, text);
            }
        }
        if (want > 0 && got < want) {
            rewardCredits = (int) (rewardCredits * (0.25f + 0.75f * got / want));
            if (text != null) UAFSS_Util.info(text, "Part of the cargo is missing; Inari pays less.");
        }
        data.remove("returnCargo");
    }

    public void fail(TextPanelAPI text, String why) {
        if (FAILED.equals(status) || COMPLETE.equals(status)) return;
        setMem(FAILED);
        data.put("failReason", why);
        cleanupMarkers();
        despawnTargets();
        removeQuestCargo();
        notifyPlayer("failed", text);
        InariStory.onQuestFailed(this, text);
        endAfterDelay();
    }

    /** Ends without touching the story (used when a quest is replaced). */
    public void endQuiet() {
        cleanupMarkers();
        despawnTargets();
        endImmediately();
    }

    /** Update message for the player: in the dialog text if one is open, else as a campaign message. */
    void notifyPlayer(String what, TextPanelAPI text) {
        if (text != null) super.sendUpdate((Object) what, text);
        else sendUpdateIfPlayerHasIntel(what, false);
    }

    private void cleanupMarkers() {
        if (destEntity() != null) Misc.makeUnimportant(destEntity(), "uafss_" + questId);
    }

    private void despawnTargets() {
        for (CampaignFleetAPI f : targets) {
            if (f == null || !f.isAlive()) continue;
            Misc.makeUnimportant(f, "uafss_" + questId);
            f.getMemoryWithoutUpdate().unset(com.fs.starfarer.api.impl.campaign.ids.MemFlags.MEMORY_KEY_MAKE_HOSTILE);
            f.getMemoryWithoutUpdate().unset(com.fs.starfarer.api.impl.campaign.ids.MemFlags.MEMORY_KEY_MISSION_IMPORTANT);
            Misc.giveStandardReturnToSourceAssignments(f, true);
        }
    }

    /** Failed delivery: whatever is left of the goods Inari handed over goes back to her people. */
    public void removeQuestCargo() {
        if (kind != Kind.DELIVER || awaitingPickup() || Global.getSector().getPlayerFleet() == null) return;
        CargoAPI c = Global.getSector().getPlayerFleet().getCargo();
        if (commodityId != null && quantity > 0) c.removeCommodity(commodityId, Math.min(quantity, c.getCommodityQuantity(commodityId)));
        if (weaponId != null && weaponQty > 0) c.removeWeapons(weaponId, Math.min(weaponQty, c.getNumWeapons(weaponId)));
    }

    // -------------------------------------------------------------- objectives

    public MarketAPI destMarket() {
        return destMarketId == null ? null : Global.getSector().getEconomy().getMarket(destMarketId);
    }

    public SectorEntityToken destEntity() {
        if (awaitingPickup() && pickupMarket() != null) return pickupMarket().getPrimaryEntity();
        if (destEntityId != null) return Global.getSector().getEntityById(destEntityId);
        MarketAPI m = destMarket();
        return m == null ? null : m.getPrimaryEntity();
    }

    public boolean isAtDestination(MarketAPI market) {
        if (market == null) return false;
        if (awaitingPickup()) return false;
        if (destMarketId != null) return destMarketId.equals(market.getId());
        return false;
    }

    public void addTarget(CampaignFleetAPI fleet) {
        targets.add(fleet);
        targetsToKill++;
        fleet.addEventListener(this);
        fleet.getMemoryWithoutUpdate().set("$uafss_questFleet", questId);
    }

    @Override
    public void reportFleetDespawnedToListener(CampaignFleetAPI fleet, CampaignEventListener.FleetDespawnReason reason, Object param) {
        if (!targets.contains(fleet)) return;
        if (reason == CampaignEventListener.FleetDespawnReason.DESTROYED_BY_BATTLE) countKill(fleet);
    }

    @Override
    public void reportBattleOccurred(CampaignFleetAPI fleet, CampaignFleetAPI primaryWinner, BattleAPI battle) {
        if (!targets.contains(fleet)) return;
        if (!battle.isPlayerInvolved()) return;
        // A target that lost most of its ships counts as defeated even if a straggler escapes.
        if (fleet.getFleetData().getNumMembers() == 0 || (fleet.getFleetPoints() < 8 && battle.isOnPlayerSide(primaryWinner))) {
            if (countKill(fleet)) Misc.giveStandardReturnToSourceAssignments(fleet, true);
        }
    }

    /** Counts a defeated target once, however the game reports it (battle, then despawn). */
    private boolean countKill(CampaignFleetAPI fleet) {
        if (Boolean.TRUE.equals(fleet.getMemoryWithoutUpdate().get("$uafss_counted"))) return false;
        fleet.getMemoryWithoutUpdate().set("$uafss_counted", true);
        targetsKilled++;
        InariStory.onTargetDestroyed(this, fleet);
        return true;
    }

    // -------------------------------------------------------------- UI

    @Override
    protected String getName() {
        String s = title;
        if (DONE.equals(status)) s += " - Report back";
        else if (COMPLETE.equals(status)) s += " - Completed";
        else if (FAILED.equals(status)) s += " - Failed";
        return s;
    }

    @Override
    public void createIntelInfo(TooltipMakerAPI info, ListInfoMode mode) {
        Color c = getTitleColor(mode);
        info.addPara(getName(), c, 0f);
        float pad = 3f;
        Color h = Misc.getHighlightColor();
        Color tc = getBulletColorForMode(mode);
        bullet(info);
        if (ACTIVE.equals(status)) {
            if (awaitingPickup() && pickupMarket() != null) info.addPara("Pick up the goods at %s", pad, tc, h, pickupMarket().getName());
            else if (objectiveText != null) info.addPara(objectiveText, pad, tc, h);
            if (durationDays > 0) info.addPara("%s days left", pad, tc, h, "" + (int) Math.ceil(getDaysLeft()));
            if (kind == Kind.DESTROY && targetsToKill > 1) {
                info.addPara("%s of %s fleets defeated", pad, tc, h, "" + targetsKilled, "" + targetsToKill);
            }
        } else if (DONE.equals(status)) {
            info.addPara(returnText, pad, tc, h);
        }
        unindent(info);
    }

    @Override
    public void createSmallDescription(TooltipMakerAPI info, float width, float height) {
        float opad = 10f;
        info.addImage(UAFSS_Util.sprite("emblem"), width, 128f, opad);
        if (description != null) info.addPara(description, opad);
        Color h = Misc.getHighlightColor();
        if (ACTIVE.equals(status)) {
            if (objectiveText != null) info.addPara(objectiveText, opad, h);
            if (awaitingPickup() && pickupMarket() != null) {
                info.addPara("Pick up %s at %s in the %s first.", opad, h, cargoLabel(), pickupMarket().getName(),
                        pickupMarket().getContainingLocation().getNameWithLowercaseType());
            } else if (kind == Kind.DELIVER && cargoLabel().length() > 0) {
                info.addPara("Cargo: %s.", opad, h, cargoLabel());
            }
            Object area = data.get("areaEntity");
            if (kind == Kind.DESTROY && area instanceof SectorEntityToken) {
                SectorEntityToken a = (SectorEntityToken) area;
                info.addPara("Last reported near %s in the %s.", opad, h, a.getName(), a.getContainingLocation().getNameWithLowercaseType());
            }
            if (destMarket() != null) {
                info.addPara("Destination: %s in the %s.", opad, h, destMarket().getName(),
                        destMarket().getContainingLocation().getNameWithLowercaseType());
            }
            if (needsTransponderOff) {
                info.addPara("The hand-off only happens with your %s.", opad, Misc.getNegativeHighlightColor(), "transponder off");
            }
            if (durationDays > 0) info.addPara("%s days left.", opad, h, "" + (int) Math.ceil(getDaysLeft()));
            if (rewardCredits > 0) info.addPara("Promised pay: %s.", opad, h, Misc.getDGSCredits(rewardCredits));
            if (canAbandon) {
                ButtonAPI b = info.addButton("Abandon", BUTTON_ABANDON, getFactionForUIColors().getBaseUIColor(),
                        getFactionForUIColors().getDarkUIColor(), (int) Math.min(width, 200), 20f, opad * 2f);
            }
        } else if (DONE.equals(status)) {
            info.addPara(returnText, opad, h);
        } else if (FAILED.equals(status)) {
            info.addPara("You failed this job" + (data.get("failReason") != null ? " (" + data.get("failReason") + ")." : "."), opad,
                    Misc.getNegativeHighlightColor());
        } else {
            info.addPara("Completed.", opad, Misc.getPositiveHighlightColor());
        }
    }

    @Override
    public boolean doesButtonHaveConfirmDialog(Object buttonId) {
        return BUTTON_ABANDON.equals(buttonId);
    }

    @Override
    public void createConfirmationPrompt(Object buttonId, TooltipMakerAPI prompt) {
        prompt.addPara("Abandon this job? Inari will treat it as a failure.", 0f, Misc.getNegativeHighlightColor());
    }

    @Override
    public void buttonPressConfirmed(Object buttonId, IntelUIAPI ui) {
        if (BUTTON_ABANDON.equals(buttonId)) {
            fail(null, "abandoned");
            ui.updateUIForItem(this);
        }
    }

    @Override
    public String getIcon() {
        return UAFSS_Util.sprite("emblem");
    }

    @Override
    public Set<String> getIntelTags(SectorMapAPI map) {
        Set<String> tags = super.getIntelTags(map);
        tags.add(Tags.INTEL_MISSIONS);
        tags.add(Tags.INTEL_ACCEPTED);
        tags.add("Inari LaFayette");
        return tags;
    }

    @Override
    public SectorEntityToken getMapLocation(SectorMapAPI map) {
        if (DONE.equals(status)) {
            com.fs.starfarer.api.characters.PersonAPI inari = UAFSS_Util.inari();
            if (inari != null && inari.getMarket() != null) return inari.getMarket().getPrimaryEntity();
        }
        if (destEntity() != null) return destEntity();
        for (CampaignFleetAPI f : targets) {
            if (f != null && f.isAlive() && f.isVisibleToPlayerFleet()) return f;
        }
        Object hint = data.get("areaEntity");
        if (hint instanceof SectorEntityToken) return (SectorEntityToken) hint;
        return null;
    }

    @Override
    public FactionAPI getFactionForUIColors() {
        return Global.getSector().getFaction(UAFSS_Ids.UAF) != null ? Global.getSector().getFaction(UAFSS_Ids.UAF)
                : Global.getSector().getPlayerFaction();
    }

    @Override
    public String getSortString() {
        return "Inari";
    }
}
