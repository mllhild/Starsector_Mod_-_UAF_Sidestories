package exerelin.campaign.intel.rebellion;

import com.fs.starfarer.api.campaign.econ.MarketAPI;

/** Compile-time stand-in for Nexerelin's class, used by build.sh when Nexerelin isn't installed. Never packed. */
public class RebellionIntel {
    public static RebellionIntel getOngoingEvent(MarketAPI market) { return null; }
    public float getGovtStrength() { return 0f; }
    public void setGovtStrength(float strength) {}
}
