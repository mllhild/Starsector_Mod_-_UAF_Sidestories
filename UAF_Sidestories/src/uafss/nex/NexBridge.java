package uafss.nex;

import com.fs.starfarer.api.campaign.econ.MarketAPI;
import exerelin.campaign.intel.rebellion.RebellionIntel;

/**
 * Direct calls into Nexerelin. The game forbids reflection in mod code, so these are ordinary calls in a class of
 * their own: it is only loaded when one of its methods runs. Call it only when UAFSS_Util.isNex() is true.
 */
public final class NexBridge {
    private NexBridge() {}

    /** Strengthens the government against a running rebellion on this market. False if there is no rebellion. */
    public static boolean strengthenGovernment(MarketAPI market, int points) {
        RebellionIntel reb = RebellionIntel.getOngoingEvent(market);
        if (reb == null) return false;
        reb.setGovtStrength(reb.getGovtStrength() * (1f + 0.25f * points) + 5f * points);
        return true;
    }
}
