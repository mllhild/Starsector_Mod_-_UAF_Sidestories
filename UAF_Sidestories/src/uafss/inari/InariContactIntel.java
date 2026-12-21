package uafss.inari;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.TextPanelAPI;
import com.fs.starfarer.api.campaign.comm.IntelInfoPlugin;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.impl.campaign.intel.contacts.ContactIntel;
import com.fs.starfarer.api.ui.IntelUIAPI;
import uafss.UAFSS_Util;

/**
 * Inari as a vanilla contact. Two differences from ContactIntel: moving her between bars does not lower
 * her importance, and deleting her is remembered so Nia can comment and Inari can be reconnected.
 */
public class InariContactIntel extends ContactIntel {

    public InariContactIntel(PersonAPI person, MarketAPI market) {
        super(person, market);
    }

    public static InariContactIntel get() {
        for (IntelInfoPlugin p : Global.getSector().getIntelManager().getIntel(InariContactIntel.class)) {
            InariContactIntel c = (InariContactIntel) p;
            if (!c.isEnded() && !c.isEnding()) return c;
        }
        return null;
    }

    /**
     * Adds Inari as a contact at a market. The first time she shows up as a potential contact that the
     * player develops in the Contacts tab, like a vanilla contact; after that she comes back developed.
     */
    public static InariContactIntel ensure(MarketAPI market, TextPanelAPI text) {
        PersonAPI inari = UAFSS_Util.inari();
        if (inari == null || market == null) return null;
        InariContactIntel c = get();
        if (c != null) {
            c.moveTo(market);
            return c;
        }
        c = new InariContactIntel(inari, market);
        Global.getSector().getIntelManager().addIntel(c, false, text);
        if (UAFSS_Util.flag("uafss_inari_everContact")) c.develop(null);
        else c.ensureIsAddedToMarket();
        UAFSS_Util.setFlag("uafss_inari_everContact", true);
        UAFSS_Util.setFlag("uafss_inari_contactDeleted", false);
        return c;
    }

    public static void end(boolean silently) {
        InariContactIntel c = get();
        if (c == null) return;
        c.endedByStory = true;
        if (silently) c.endImmediately();
        else c.loseContact(null);
    }

    public boolean endedByStory = false;

    public void moveTo(MarketAPI other) {
        if (other == null || other == market) return;
        if (wasAddedToCommDirectory != null && wasAddedToCommDirectory && market != null && market.getCommDirectory() != null) {
            market.getCommDirectory().removePerson(person);
            wasAddedToCommDirectory = null;
        }
        if (market != null) market.removePerson(person);
        market = other;
        marketFaction = other.getFaction();
        person.setMarket(other);
        if (state != ContactState.POTENTIAL) ensureIsInCommDirectory();
        ensureIsAddedToMarket();
    }

    /** The vanilla contact page, plus her Connections. */
    @Override
    public void createSmallDescription(com.fs.starfarer.api.ui.TooltipMakerAPI info, float width, float height) {
        super.createSmallDescription(info, width, height);
        int c = Connections.get();
        info.addPara("Connections: %s (%s). More Connections mean more and bigger jobs at once, and more dangerous raiders; past 100 the jobs get harder.",
                10f, com.fs.starfarer.api.util.Misc.getHighlightColor(), "" + c, Connections.tier(c));
    }

    /** After she was dismissed as administrator she no longer offers missions. */
    @Override
    protected void ensureHasMissionHub() {
        if (UAFSS_Util.flag("uafss_inari_noMissions")) return;
        super.ensureHasMissionHub();
    }

    @Override
    public void buttonPressConfirmed(Object buttonId, IntelUIAPI ui) {
        if (BUTTON_DELETE.equals(buttonId)) {
            UAFSS_Util.setFlag("uafss_inari_contactDeleted", true);
            UAFSS_Util.setFlag("uafss_nia_sawDelete", false);
        }
        super.buttonPressConfirmed(buttonId, ui);
    }
}
