package uafss.fleetcomms;

import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.characters.PersonAPI;
import fleetconv.Channel;
import fleetconv.Conversation;
import fleetconv.ConversationProvider;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;
import uafss.exodus.Aftermath;
import uafss.inari.InariStory;
import uafss.inari.Negotiations;

import java.util.ArrayList;
import java.util.List;

/** Puts Inari and the people from the Exodus quests on the Fleet tab. Their dialogue is in rules.csv (uafss_comms_*). */
public class SidestoryConversations implements ConversationProvider {

    @Override
    public List<Conversation> getConversations(Channel channel) {
        List<Conversation> c = new ArrayList<>();
        String inari = InariStory.state();
        switch (channel) {
            case OFFICERS:
                if ("officer".equals(inari) || "partner".equals(inari)) c.add(new Conversation("uafss_comms_inari", "Call Inari LaFayette"));
                if (Aftermath.sumireInFleet()) c.add(new Conversation("uafss_comms_sumire", "Call Sumire on the Kestrela"));
                break;
            case ADMINS:
                if ("admin".equals(inari)) {
                    MarketAPI m = InariStory.adminMarket();
                    c.add(new Conversation("uafss_comms_inari", "Call Inari LaFayette" + (m != null ? " (" + m.getName() + ")" : " (unassigned)")));
                }
                break;
            case CREW:
                if ("crew".equals(inari)) c.add(new Conversation("uafss_comms_inariCrew", "Ask the bosun about the fox-eared spacer on second shift"));
                if ("C".equals(UAFSS_Util.getStr("uafss_ex_cloak_end", ""))) c.add(new Conversation("uafss_comms_teodor", "Look in on Teodor and Hana in the purser's office"));
                if ("crew".equals(UAFSS_Util.getStr("uafss_ex_survivors_end", ""))) c.add(new Conversation("uafss_comms_survivors", "Talk to the march survivors on the lower decks"));
                break;
            case PASSENGERS:
                if (Negotiations.aboard()) c.add(new Conversation("uafss_comms_inari", "Visit Inari LaFayette in the guest cabin",
                        "Your guest cabin has its do-not-disturb light off."));
                break;
        }
        return c;
    }

    @Override
    public boolean handlesPerson(PersonAPI person) {
        return UAFSS_Ids.INARI.equals(person.getId());
    }
}
