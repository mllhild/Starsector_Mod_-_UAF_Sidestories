package uafss;

/**
 * Every id this mod uses in one place. Ids that belong to the UAF mod or vanilla are marked.
 */
public final class UAFSS_Ids {
    private UAFSS_Ids() {}

    public static final String MOD_ID = "uaf_sidestories";

    // ---- UAF mod ids (read-only references) ----
    public static final String UAF = "uaf";
    public static final String UAF_OLD_STATION = "uaf_decom_space_habitat";            // entity removed at game start
    public static final String UAF_OLD_STATION_MARKET = "uaf_decom_space_habitat_market";
    public static final String UAF_NEW_AURORA = "uaf_new_auroria";                    // planet entity
    // Markets are looked up by market id first, then by the entity id (see UAFSS_Util.findMarket).
    public static final String[] UAF_NEW_AURORA_MARKET = {"uaf_eva_station_market", "uaf_new_auroria"};
    public static final String[] UAF_VERMILION_MARKET = {"uaf_station_vermilion"};
    public static final String[] UAF_LUNAMUN_MARKET = {"uaf_lunamun_market", "uaf_lunamun"};
    public static final String[] UAF_NUR_MARKET = {"uaf_nur_station_market", "uaf_stjarna_nur"};
    public static final String[] UAF_NDY_MARKET = {"uaf_nova_drive_yards_market", "uaf_nova_drive_yards"};
    public static final String[] UAF_FAVONIUS_MARKET = {"uaf_favonius_station_market", "uaf_favonius_station"};
    public static final String[] UAF_ENTIARIS_MARKET = {"uaf_ryoko_market", "uaf_ryoko"};
    public static final String UAF_ENTIARIS = "uaf_ryoko";                            // planet entity
    public static final String UAF_SHUTTLE_VARIANT = "uaf_m_perwira_standard";
    public static final String UAF_SHUTTLE_HULL = "uaf_m_perwira";
    public static final String UAF_SHUTTLE_NAME = "UAFS Wisteria";
    public static final String UAF_NIA = "uaf_niaauroria";
    public static final String UAF_ALEXANDRA = "uaf_alexandra";
    public static final String UAF_QUEEN = "uaf_queen";
    public static final String UAF_GIFT_PRETZELS = "uaf_bakery_product_3";
    public static final String UAF_GIFT_CHOCO_LAVA = "uaf_bakery_choco_lava";
    public static final String UAF_QUEEN_FLAGSHIP_VARIANT = "uaf_yrn_aeria_charlotte"; // hull id from the design; variant resolved at runtime

    // ---- this mod's entities ----
    public static final String HEM_FAYETTE = "uafss_hem_fayette";
    public static final String HEM_FAYETTE_MARKET = "uafss_hem_fayette_market";
    public static final String LIMEN_ABYSSI = "uafss_limen_abyssi";

    // ---- people ----
    public static final String INARI = "uafss_inari";
    public static final String COUNT_JACKAL = "uafss_count_jackal";
    public static final String COUNTESS_JACKAL = "uafss_countess_jackal";
    public static final String COMMODORE = "uafss_commodore_vesna";
    public static final String QUARTERMASTER = "uafss_quartermaster_rhee";
    public static final String CUSTOMS_OFFICER = "uafss_customs_officer";
    public static final String PIRATE_BROKER = "uafss_pirate_broker";
    public static final String MERC_CAPTAIN = "uafss_merc_captain";
    public static final String COURIER_THIEF = "uafss_courier_thief";
    public static final String PRISON_WARDEN = "uafss_prison_warden";
    public static final String CREDITOR_ENVOY = "uafss_creditor_envoy";
    public static final String SURVEY_PILOT = "uafss_survey_pilot";
    public static final String RENA = "uafss_rena_jacal";                   // "Miss Choco Lava", governor of Favonius
    public static final String COMMS_OFFICERS = "uafss_comms_officers";
    public static final String COMMS_CREW = "uafss_comms_crew";
    public static final String COMMS_PASSENGERS = "uafss_comms_passengers";

    // ---- commodities (nonecon quest items) ----
    public static final String C_DOMAIN_PARTS = "parts";
    public static final String COND_NEX_REBELLION = "nex_rebellion_condition";
    public static final String COMMS_ADMINS = "uafss_comms_admins";
    public static final String W_SEMIBREVE = "uaf_semibreve_base";
    public static final String C_NAMEPLATE = "uafss_brass_nameplate";
    public static final String C_MANTLE = "uafss_fox_pelt_mantle";

    // ---- skills ----
    public static final String SKILL_LOGISTICS = "uafss_inari_logistics";   // Access +10, Production +1
    public static final String SKILL_STEADY = "uafss_inari_steady_hand";    // Stability +1
    public static final String SKILL_SULTRY_FOX = "uafss_sultry_fox";       // +15% max CR, her ship only

    // ---- market conditions ----
    public static final String COND_GOVERNANCE = "uafss_inari_governance";
    public static final String COND_HEM_FAYETTE = "uafss_hem_fayette_station";
    public static final String COND_BLOCKADE = "uafss_rival_blockade";

    // ---- portraits / illustrations (settings.json "graphics" -> category uafss) ----
    public static final String GFX = "uafss";
}
