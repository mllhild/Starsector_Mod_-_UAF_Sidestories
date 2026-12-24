package uafss.fleetcomms;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.comm.IntelInfoPlugin;
import com.fs.starfarer.api.characters.ImportantPeopleAPI;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.impl.campaign.intel.BaseIntelPlugin;
import fleetconv.FleetConversations;
import uafss.UAFSS_Util;

import java.util.ArrayList;

/**
 * The Fleet Comms intel of 0.6.0 and older, now the Fleet Conversations mod. The class has to stay, or saves that
 * contain it no longer load.
 */
public class FleetCommsIntel extends BaseIntelPlugin {

    /** Removes what 0.6.0 and older put in the save. */
    public static void removeOld() {
        for (IntelInfoPlugin p : new ArrayList<>(Global.getSector().getIntelManager().getIntel(FleetCommsIntel.class))) {
            Global.getSector().getIntelManager().removeIntel(p);
        }
        ImportantPeopleAPI ip = Global.getSector().getImportantPeople();
        for (String id : new String[]{"uafss_comms_officers", "uafss_comms_crew", "uafss_comms_passengers", "uafss_comms_admins"}) {
            PersonAPI p = UAFSS_Util.person(id);
            if (p != null) ip.removePerson(p);
        }
        if (UAFSS_Util.flag("uafss_commsAttention")) FleetConversations.requestAttention();
        UAFSS_Util.mem().unset("$uafss_commsAttention");
        UAFSS_Util.mem().unset("$uafss_commsChannel");
    }
}
