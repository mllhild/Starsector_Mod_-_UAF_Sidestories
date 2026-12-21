package uafss.inari;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.OptionPanelAPI;
import com.fs.starfarer.api.campaign.PersonImportance;
import com.fs.starfarer.api.campaign.TextPanelAPI;
import com.fs.starfarer.api.campaign.comm.IntelInfoPlugin;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.impl.campaign.ids.Tags;
import com.fs.starfarer.api.impl.campaign.intel.contacts.ContactIntel;
import com.fs.starfarer.api.util.Misc;
import uafss.UAFSS_Util;

import java.util.ArrayList;
import java.util.List;

/**
 * Inari's "Connections" (0 and up, soft cap 500): how far her trade network reaches. It replaces contact importance and
 * fleet size as the scale of her jobs: more Connections means more offers at once, bigger and more valuable
 * cargo, and stronger raiders going after it. The upgrade chains open at fixed Connections.
 *
 * Sources: contract negotiations (+5/+6), escorted negotiations with her old friends (+12), normal jobs (+1),
 * one-time introductions through the player's trade contacts, and Hem Fayette (+10 for Phase 1, +25 restored).
 */
public final class Connections {
    private Connections() {}

    public static final String KEY = "uafss_inari_conn";
    /** Soft cap. Past 100 her network keeps growing, and so do the jobs and the raiders that go after them. */
    public static final int MAX = 500;
    public static final int CHAIN1 = 20, CHAIN2 = 45, CHAIN3 = 70, POWER = 100, BROKER = 150, SHADOW = 250;
    /** Her family's mansion on New Aurora: buy it back for her before it is demolished. */
    public static final int MANSION_CONNECTIONS = 60, MANSION_PRICE = 1500000, MANSION_DEMOLITION_CYCLE = 212;

    public static int get() {
        return UAFSS_Util.getInt(KEY);
    }

    public static void set(int v) {
        UAFSS_Util.setInt(KEY, Math.max(0, Math.min(MAX, v)));
    }

    /** Adds Connections and says so in the dialogue (or as story news when no dialogue is open). */
    public static void add(int points, String why, TextPanelAPI text) {
        int old = get();
        set(old + points);
        int now = get();
        if (now == old) return;
        String line = "Inari's Connections: " + old + " -> " + now + (why != null ? " (" + why + ")" : "") + ".";
        if (text != null) UAFSS_Util.info(text, line);
        else Global.getSector().getCampaignUI().addMessage(line, Misc.getHighlightColor());
        for (int t : new int[]{CHAIN1, CHAIN2, CHAIN3, POWER, BROKER, SHADOW}) {
            if (old < t && now >= t) {
                InariStory.news("Inari's network", "Inari's network now reaches further (" + tier(now).toLowerCase()
                        + "). She has bigger plans to talk about.", InariStory.currentMarket() != null ? InariStory.currentMarket().getPrimaryEntity() : null);
                break;
            }
        }
    }

    public static String tier(int c) {
        if (c >= SHADOW) return "A shadow ministry";
        if (c >= BROKER) return "Power broker of the Sector";
        if (c >= POWER) return "Sector-wide network, with enemies to match";
        if (c >= CHAIN3) return "Sector-wide network";
        if (c >= CHAIN2) return "Federation-wide network";
        if (c >= CHAIN1) return "Regional network";
        return "A few old friends";
    }

    /** Size of her jobs: 0.6 at no Connections, about 1.1 at 20, 1.7 at 45, 2.4 at 70, 3.1 at 100; slower past 100. */
    public static float scale() {
        int c = get();
        if (c <= POWER) return 0.6f + c / 40f;
        return 0.6f + POWER / 40f + (c - POWER) / 80f;
    }

    /** 0 up to 100 Connections, then 1 per 100 above it: past 100 her jobs get harder, not just bigger. */
    public static float danger() {
        return Math.max(0f, (get() - POWER) / 100f);
    }

    public static boolean hard() {
        return get() > POWER;
    }

    /** How many of her normal jobs can run at the same time (4 past 100, 5 past 200). */
    public static int jobSlots() {
        int c = get();
        if (c > 200) return 5;
        if (c > POWER) return 4;
        return Math.min(3, 1 + c / 35);
    }

    /** Chance that raiders go after a delivery (up to 60% at 100, up to 85% past it), and how strong they are. */
    public static float raidChance() {
        float base = Math.min(0.6f, 0.05f + Math.min(get(), POWER) / 150f);
        return Math.min(0.85f, base + danger() * 0.15f);
    }

    public static float raidStrength() {
        return 30f + get() * 1.5f;
    }

    /** Deadlines shrink past 100 Connections: her clients pay for speed. Never below 60%. */
    public static float deadlineMult() {
        return Math.max(0.6f, 1f - danger() * 0.2f);
    }

    // ------------------------------------------------------------------ her administrator skill (issue 25)

    /** +10% accessibility per 50 Connections. */
    public static float adminAccess() {
        return 0.10f * (get() / 50);
    }

    /** -1 stability per 50 Connections above 100: a network that big makes enemies at court. */
    public static int adminStabilityPenalty() {
        return Math.max(0, (get() - POWER) / 50);
    }

    // ------------------------------------------------------------------ relationship tiers (greetings)

    /** adoring, enamored, welcoming, favorable, neutral, suspicious, inhospitable, hostile, vengeful */
    public static String relTier(float rel) {
        if (rel >= 75) return "adoring";
        if (rel >= 50) return "enamored";
        if (rel >= 25) return "welcoming";
        if (rel >= 10) return "favorable";
        if (rel > -10) return "neutral";
        if (rel > -25) return "suspicious";
        if (rel > -50) return "inhospitable";
        if (rel > -75) return "hostile";
        return "vengeful";
    }

    // ------------------------------------------------------------------ introductions through trade contacts

    /** The player's developed trade contacts (not Inari) who have not introduced her yet and like the player enough. */
    public static List<PersonAPI> introCandidates() {
        List<PersonAPI> out = new ArrayList<>();
        PersonAPI inari = UAFSS_Util.inari();
        for (IntelInfoPlugin p : Global.getSector().getIntelManager().getIntel(ContactIntel.class)) {
            ContactIntel c = (ContactIntel) p;
            if (c.isEnded() || c.isEnding()) continue;
            if (c.getState() == ContactIntel.ContactState.POTENTIAL || c.getState() == ContactIntel.ContactState.LOST_CONTACT) continue;
            PersonAPI person = c.getPerson();
            if (person == null || person == inari || !person.hasTag(Tags.CONTACT_TRADE)) continue;
            if (person.getMemoryWithoutUpdate().getBoolean("$uafss_introducedInari")) continue;
            if (UAFSS_Util.rel(person) < 10) continue;
            out.add(person);
        }
        return out;
    }

    public static int introValue(PersonAPI p) {
        PersonImportance imp = p.getImportance() == null ? PersonImportance.VERY_LOW : p.getImportance();
        int v = 2 + 2 * imp.ordinal();                 // very low 2 ... very high 10
        if (UAFSS_Util.rel(p) >= 50) v += 2;
        return v;
    }

    public static void addIntroOptions(OptionPanelAPI o) {
        List<PersonAPI> list = introCandidates();
        for (int i = 0; i < list.size(); i++) {
            PersonAPI p = list.get(i);
            String where = p.getMarket() != null ? ", " + p.getMarket().getName() : "";
            o.addOption(p.getNameString() + " (" + p.getImportance().getDisplayName().toLowerCase() + " importance" + where + ")",
                    "uafss_intro_" + p.getId());
        }
    }

    public static void introduce(String personId, TextPanelAPI text) {
        PersonAPI p = null;
        for (PersonAPI c : introCandidates()) if (c.getId().equals(personId)) p = c;
        if (p == null) return;
        p.getMemoryWithoutUpdate().set("$uafss_introducedInari", true);
        if (text != null) {
            text.addPara("You open a three-way channel and introduce Inari to " + p.getNameString()
                    + (p.getMarket() != null ? " of " + p.getMarket().getName() : "") + ". "
                    + "Your word is worth something to " + p.getHimOrHer() + ". Within the hour the two of them are trading shipping schedules "
                    + "and comparing notes on customs officers, and Inari has a new name in her ledger.");
        }
        add(introValue(p), "introduced to " + p.getNameString(), text);
        UAFSS_Util.adjustPersonRel(UAFSS_Util.inari(), 2, text);
    }
}
