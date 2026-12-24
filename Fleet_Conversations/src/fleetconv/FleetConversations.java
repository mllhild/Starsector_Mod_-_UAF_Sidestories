package fleetconv;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.rules.MemoryAPI;
import com.fs.starfarer.api.characters.PersonAPI;
import org.apache.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

/** Entry point for other mods: register a provider, ask for attention, offer the shared back and close options. */
public final class FleetConversations {
    private FleetConversations() {}

    /** Dialog options other mods can offer at the end of their own conversations. Handled by this mod's rules.csv. */
    public static final String OPTION_BACK = "fleetconv_back";
    public static final String OPTION_CLOSE = "fleetconv_close";

    private static final String KEY_CHANNEL = "$fleetconv_channel";
    private static final String KEY_ATTENTION = "$fleetconv_attention";
    private static final Logger log = Global.getLogger(FleetConversations.class);

    /** Lives as long as the application, never in a save. */
    private static final List<ConversationProvider> PROVIDERS = new ArrayList<>();

    /** Call once from your mod plugin's onApplicationLoad(). */
    public static void register(ConversationProvider provider) {
        if (!PROVIDERS.contains(provider)) PROVIDERS.add(provider);
    }

    /** Shows "Someone in your fleet asked for a word" on the Fleet tab until the player opens a channel. */
    public static void requestAttention() {
        mem().set(KEY_ATTENTION, true);
    }

    public static boolean needsAttention() {
        return mem().getBoolean(KEY_ATTENTION);
    }

    public static void clearAttention() {
        mem().unset(KEY_ATTENTION);
    }

    /** The channel the player opened last. */
    public static Channel getChannel() {
        String s = mem().getString(KEY_CHANNEL);
        for (Channel c : Channel.values()) if (c.name().equals(s)) return c;
        return Channel.OFFICERS;
    }

    static void setChannel(Channel channel) {
        mem().set(KEY_CHANNEL, channel.name());
    }

    /** Every registered mod's options for a channel. A mod that throws is logged and skipped. */
    public static List<Conversation> collect(Channel channel) {
        List<Conversation> all = new ArrayList<>();
        for (ConversationProvider p : PROVIDERS) {
            try {
                List<Conversation> c = p.getConversations(channel);
                if (c != null) all.addAll(c);
            } catch (Throwable t) {
                log.error("Fleet Conversations: " + p.getClass().getName() + " failed on " + channel, t);
            }
        }
        return all;
    }

    public static boolean isHandled(PersonAPI person) {
        for (ConversationProvider p : PROVIDERS) {
            try {
                if (p.handlesPerson(person)) return true;
            } catch (Throwable t) {
                log.error("Fleet Conversations: " + p.getClass().getName() + " failed on " + person.getId(), t);
            }
        }
        return false;
    }

    private static MemoryAPI mem() {
        return Global.getSector().getMemoryWithoutUpdate();
    }
}
