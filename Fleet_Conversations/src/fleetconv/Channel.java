package fleetconv;

/** The four groups of people the player can talk to from the Fleet tab. */
public enum Channel {
    OFFICERS("Officers"),
    CREW("Ship Crew"),
    PASSENGERS("Passengers"),
    ADMINS("Administrators");

    public final String label;

    Channel(String label) {
        this.label = label;
    }
}
