package fleetconv;

import com.fs.starfarer.api.characters.PersonAPI;

import java.util.List;

/** Implemented by other mods to put their own people on the Fleet tab. Register it with {@link FleetConversations#register}. */
public interface ConversationProvider {

    /** Options to add to this channel right now. Called every time the channel is opened. May return null. */
    List<Conversation> getConversations(Channel channel);

    /** True for officers and administrators this mod has its own conversation for, so they don't also get the generic one. */
    default boolean handlesPerson(PersonAPI person) {
        return false;
    }
}
