package uafss.exodus;

import com.fs.starfarer.api.EveryFrameScript;
import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.*;
import com.fs.starfarer.api.campaign.listeners.FleetEventListener;
import com.fs.starfarer.api.impl.campaign.RuleBasedInteractionDialogPluginImpl;
import com.fs.starfarer.api.impl.campaign.ids.MemFlags;
import com.fs.starfarer.api.util.IntervalUtil;
import com.fs.starfarer.api.util.Misc;
import uafss.UAFSS_Util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Runs the Exodus content: a daily tick for quest triggers and timers, the quest fleets (and their battles),
 * and scenes that open on their own after a battle (queued until no other dialog is showing).
 */
public class ExodusManager implements EveryFrameScript, FleetEventListener {

    private final IntervalUtil daily = new IntervalUtil(0.9f, 1.1f);
    final Map<String, CampaignFleetAPI> fleets = new HashMap<>();
    private final List<String> pendingDialogs = new ArrayList<>();

    public static ExodusManager get() {
        for (EveryFrameScript s : Global.getSector().getScripts()) {
            if (s instanceof ExodusManager) return (ExodusManager) s;
        }
        return null;
    }

    public static ExodusManager ensure() {
        ExodusManager m = get();
        if (m == null) {
            m = new ExodusManager();
            Global.getSector().addScript(m);
        }
        return m;
    }

    @Override public boolean isDone() { return false; }
    @Override public boolean runWhilePaused() { return true; }

    @Override
    public void advance(float amount) {
        if (!pendingDialogs.isEmpty() && canShowDialog()) {
            String trigger = pendingDialogs.remove(0);
            try {
                Global.getSector().getCampaignUI().showInteractionDialog(
                        new RuleBasedInteractionDialogPluginImpl(trigger), Global.getSector().getPlayerFleet());
            } catch (Throwable t) {
                UAFSS_Util.log.error("UAFSS: could not open scene " + trigger, t);
            }
        }
        if (Global.getSector().isPaused()) return;
        float days = Global.getSector().getClock().convertToDays(amount);
        daily.advance(days);
        if (!daily.intervalElapsed()) return;
        try {
            ExodusQuests.dailyTick(this);
        } catch (Throwable t) {
            UAFSS_Util.log.error("UAFSS: Exodus daily tick failed", t);
        }
    }

    private static boolean canShowDialog() {
        CampaignUIAPI ui = Global.getSector().getCampaignUI();
        if (ui == null || Global.getSector().getPlayerFleet() == null) return false;
        if (ui.getCurrentInteractionDialog() != null || ui.isShowingDialog() || ui.isShowingMenu()) return false;
        return !Global.getSector().getPlayerFleet().isInHyperspaceTransition();
    }

    /** Opens a rules scene ("trigger") as soon as nothing else is on screen. */
    public void queueDialog(String trigger) {
        pendingDialogs.add(trigger);
    }

    // ------------------------------------------------------------ fleets

    public void track(String role, CampaignFleetAPI fleet) {
        fleet.getMemoryWithoutUpdate().set("$uafss_exRole", role);
        fleet.getMemoryWithoutUpdate().set("$uafss_" + role, true);
        fleet.addEventListener(this);
        fleets.put(role, fleet);
    }

    public CampaignFleetAPI fleet(String role) {
        CampaignFleetAPI f = fleets.get(role);
        if (f != null && !f.isAlive()) {
            fleets.remove(role);
            return null;
        }
        return f;
    }

    /**
     * Stops tracking a quest fleet. The listener stays attached (without a role it does nothing): this can run while
     * the game is looping over the fleet's listeners, and removing one there throws a ConcurrentModificationException.
     */
    public void forget(String role, boolean despawn) {
        CampaignFleetAPI f = fleets.remove(role);
        if (f == null) return;
        f.getMemoryWithoutUpdate().unset("$uafss_exRole");
        if (despawn && f.isAlive()) f.despawn();
    }

    /** Calls a hostile quest fleet off: no longer hostile or a quest target, it flies away and despawns. */
    public void release(String role, String reason) {
        CampaignFleetAPI f = fleet(role);
        if (f != null) {
            f.getMemoryWithoutUpdate().unset(MemFlags.MEMORY_KEY_MAKE_HOSTILE);
            f.getMemoryWithoutUpdate().unset(MemFlags.MEMORY_KEY_MAKE_AGGRESSIVE);
            f.getMemoryWithoutUpdate().set(MemFlags.MEMORY_KEY_MAKE_NON_HOSTILE, true);
            f.getMemoryWithoutUpdate().unset("$uafss_" + role);
            Misc.makeUnimportant(f, reason);
            Misc.giveStandardReturnToSourceAssignments(f, true);
        }
        forget(role, false);
    }

    @Override
    public void reportFleetDespawnedToListener(CampaignFleetAPI fleet, CampaignEventListener.FleetDespawnReason reason, Object param) {
        String role = fleet.getMemoryWithoutUpdate().getString("$uafss_exRole");
        if (role == null) return;
        try {
            if (reason == CampaignEventListener.FleetDespawnReason.DESTROYED_BY_BATTLE
                    && !fleet.getMemoryWithoutUpdate().getBoolean("$uafss_exBeaten")) {
                fleet.getMemoryWithoutUpdate().set("$uafss_exBeaten", true);
                ExodusQuests.onDefeated(this, role, fleet);
            }
        } catch (Throwable t) {
            UAFSS_Util.log.error("UAFSS: Exodus despawn handler failed", t);
        }
        fleets.remove(role);
    }

    @Override
    public void reportBattleOccurred(CampaignFleetAPI fleet, CampaignFleetAPI primaryWinner, BattleAPI battle) {
        String role = fleet.getMemoryWithoutUpdate().getString("$uafss_exRole");
        if (role == null || !fleet.getMemoryWithoutUpdate().contains("$uafss_exRole")) return;
        try {
            ExodusQuests.onBattle(this, role, fleet, primaryWinner, battle);
            boolean beaten = fleet.getFleetData().getNumMembers() == 0
                    || (battle.isPlayerInvolved() && !battle.isOnPlayerSide(fleet) && battle.isOnPlayerSide(primaryWinner)
                        && fleet.getFleetPoints() < 10f);
            if (beaten && !fleet.getMemoryWithoutUpdate().getBoolean("$uafss_exBeaten")) {
                fleet.getMemoryWithoutUpdate().set("$uafss_exBeaten", true);
                ExodusQuests.onDefeated(this, role, fleet);
            }
        } catch (Throwable t) {
            UAFSS_Util.log.error("UAFSS: Exodus battle handler failed", t);
        }
    }
}
