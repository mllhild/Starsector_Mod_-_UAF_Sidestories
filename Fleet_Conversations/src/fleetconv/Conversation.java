package fleetconv;

/** One extra option on a channel. The mod that adds it handles optionId in its own rules.csv (DialogOptionSelected). */
public class Conversation {

    public final String optionId;
    public final String label;
    /** Optional sentence added to the channel's opening text, or null. */
    public final String intro;

    public Conversation(String optionId, String label) {
        this(optionId, label, null);
    }

    public Conversation(String optionId, String label, String intro) {
        this.optionId = optionId;
        this.label = label;
        this.intro = intro;
    }
}
