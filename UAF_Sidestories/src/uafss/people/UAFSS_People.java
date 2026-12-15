package uafss.people;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.characters.FullName;
import com.fs.starfarer.api.characters.ImportantPeopleAPI;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.impl.campaign.ids.Factions;
import com.fs.starfarer.api.impl.campaign.ids.Ranks;
import com.fs.starfarer.api.campaign.PersonImportance;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;

/**
 * Creates this mod's named characters. Inari is our own instance with her own id, so the UAF mod's
 * older uaf_inari rows never touch her.
 */
public final class UAFSS_People {
    private UAFSS_People() {}

    public static final String P = "graphics/uafss/portraits/";

    public static void createAll() {
        ImportantPeopleAPI ip = Global.getSector().getImportantPeople();

        PersonAPI inari = make(UAFSS_Ids.INARI, "Inari", "LaFayette", FullName.Gender.FEMALE, UAFSS_Ids.UAF,
                Ranks.SPACE_LIEUTENANT, Ranks.POST_OFFICER, P + "inari_normal.png", PersonImportance.VERY_LOW);
        inari.getName().setFirst("Inari");
        inari.getMemoryWithoutUpdate().set("$uafss_nickname", "Masoko");
        inari.getStats().setLevel(1);

        make(UAFSS_Ids.COUNT_JACKAL, "Zor", "Jac-Kal", FullName.Gender.MALE, UAFSS_Ids.UAF,
                Ranks.SPACE_ADMIRAL, Ranks.POST_ARISTOCRAT, P + "count_jackal.png", PersonImportance.HIGH);
        make(UAFSS_Ids.COUNTESS_JACKAL, "Seraphine", "Jac-Kal", FullName.Gender.FEMALE, UAFSS_Ids.UAF,
                Ranks.ARISTOCRAT, Ranks.POST_ARISTOCRAT, P + "countess_jackal.png", PersonImportance.HIGH);
        make(UAFSS_Ids.COMMODORE, "Reika", "Vesna", FullName.Gender.FEMALE, UAFSS_Ids.UAF,
                Ranks.SPACE_CAPTAIN, Ranks.POST_OFFICER, P + "commodore.png", PersonImportance.MEDIUM);
        make(UAFSS_Ids.QUARTERMASTER, "Tamsin", "Rhee", FullName.Gender.FEMALE, UAFSS_Ids.UAF,
                Ranks.SPACE_COMMANDER, Ranks.POST_OFFICER, P + "quartermaster.png", PersonImportance.LOW);
        make(UAFSS_Ids.CUSTOMS_OFFICER, "Kiri", "Aomine", FullName.Gender.FEMALE, UAFSS_Ids.UAF,
                Ranks.SPACE_LIEUTENANT, Ranks.POST_PORTMASTER, P + "customs_officer.png", PersonImportance.LOW);
        make(UAFSS_Ids.PIRATE_BROKER, "Yue", "Shan", FullName.Gender.FEMALE, Factions.PIRATES,
                Ranks.CITIZEN, Ranks.POST_FENCE, P + "pirate_broker.png", PersonImportance.LOW);
        make(UAFSS_Ids.MERC_CAPTAIN, "Noa", "Kestrel", FullName.Gender.FEMALE, Factions.MERCENARY,
                Ranks.SPACE_CAPTAIN, Ranks.POST_MERCENARY, P + "merc_captain.png", PersonImportance.LOW);
        make(UAFSS_Ids.COURIER_THIEF, "Brant", "Okonkwo", FullName.Gender.MALE, Factions.INDEPENDENT,
                Ranks.SPACE_CAPTAIN, Ranks.POST_SMUGGLER, P + "courier_thief.png", PersonImportance.VERY_LOW);
        make(UAFSS_Ids.PRISON_WARDEN, "Grisk", "", FullName.Gender.MALE, Factions.PIRATES,
                Ranks.CITIZEN, Ranks.POST_GANGSTER, P + "prison_warden.png", PersonImportance.VERY_LOW);
        make(UAFSS_Ids.CREDITOR_ENVOY, "Ilse", "Vantablack", FullName.Gender.FEMALE, Factions.INDEPENDENT,
                Ranks.CITIZEN, Ranks.POST_INVESTOR, P + "creditor_envoy.png", PersonImportance.MEDIUM);
        make(UAFSS_Ids.RENA, "Rena", "Jac-Al", FullName.Gender.FEMALE, UAFSS_Ids.UAF,
                Ranks.CITIZEN, Ranks.POST_ADMINISTRATOR, P + "rena_jacal.png", PersonImportance.HIGH)
                .getMemoryWithoutUpdate().set("$uafss_nickname", "Miss Choco Lava");
        make(UAFSS_Ids.SURVEY_PILOT, "Dace", "Morrow", FullName.Gender.FEMALE, UAFSS_Ids.UAF,
                Ranks.SPACE_ENSIGN, Ranks.POST_SPACER, P + "survey_pilot.png", PersonImportance.VERY_LOW);

        // Fleet dialogue "contacts": they live on the player's flagship and are opened from the Fleet Comms intel.
        make(UAFSS_Ids.COMMS_OFFICERS, "Officers'", "Wardroom", FullName.Gender.FEMALE, Factions.PLAYER,
                Ranks.CITIZEN, Ranks.POST_OFFICER, P + "comms_officers.png", PersonImportance.VERY_LOW);
        make(UAFSS_Ids.COMMS_CREW, "Ship's", "Crew", FullName.Gender.MALE, Factions.PLAYER,
                Ranks.CITIZEN, Ranks.POST_SPACER, P + "comms_crew.png", PersonImportance.VERY_LOW);
        make(UAFSS_Ids.COMMS_PASSENGERS, "Passenger", "Quarters", FullName.Gender.FEMALE, Factions.PLAYER,
                Ranks.CITIZEN, Ranks.POST_CITIZEN, "graphics/uafss/placeholders/comms_passengers.png", PersonImportance.VERY_LOW);
        make(UAFSS_Ids.COMMS_ADMINS, "Colonial", "Office", FullName.Gender.FEMALE, Factions.PLAYER,
                Ranks.CITIZEN, Ranks.POST_ADMINISTRATOR, "graphics/uafss/placeholders/comms_admins.png", PersonImportance.VERY_LOW);

        UAFSS_Util.log.info("UAFSS: people created, " + ip.getPeopleCopy().size() + " important people in sector");
    }

    private static PersonAPI make(String id, String first, String last, FullName.Gender g, String faction,
                                  String rank, String post, String portrait, PersonImportance imp) {
        ImportantPeopleAPI ip = Global.getSector().getImportantPeople();
        if (ip.getData(id) != null) return ip.getPerson(id);
        PersonAPI p = Global.getFactory().createPerson();
        p.setId(id);
        p.setName(new FullName(first, last, g));
        p.setGender(g);
        p.setFaction(faction);
        p.setRankId(rank);
        p.setPostId(post);
        p.setPortraitSprite(portrait);
        p.setImportance(imp);
        ip.addPerson(p);
        return p;
    }

    /** Puts a person in a market's people list and comm directory (used for scene NPCs). */
    public static void placeAt(String personId, MarketAPI market, boolean commDirectory) {
        PersonAPI p = UAFSS_Util.person(personId);
        if (p == null || market == null) return;
        MarketAPI old = p.getMarket();
        if (old != null && old != market) {
            old.removePerson(p);
            if (old.getCommDirectory() != null) old.getCommDirectory().removePerson(p);
        }
        if (!market.getPeopleCopy().contains(p)) market.addPerson(p);
        p.setMarket(market);
        if (commDirectory && market.getCommDirectory() != null && market.getCommDirectory().getEntryForPerson(p) == null) {
            market.getCommDirectory().addPerson(p);
        }
    }

    public static void removeFromMarket(String personId) {
        PersonAPI p = UAFSS_Util.person(personId);
        if (p == null || p.getMarket() == null) return;
        MarketAPI m = p.getMarket();
        m.removePerson(p);
        if (m.getCommDirectory() != null) m.getCommDirectory().removePerson(p);
        p.setMarket(null);
    }
}
