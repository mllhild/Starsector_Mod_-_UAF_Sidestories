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

    /** Adds Inari as a developed contact at a market (no "potential contact" step). */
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
        c.develop(null);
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
        ensureIsInCommDirectory();
        ensureIsAddedToMarket();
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
