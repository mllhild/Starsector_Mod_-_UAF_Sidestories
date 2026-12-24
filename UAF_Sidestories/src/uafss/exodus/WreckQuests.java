package uafss.exodus;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.*;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.characters.FullName;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.combat.ShipVariantAPI;
import com.fs.starfarer.api.fleet.FleetMemberAPI;
import com.fs.starfarer.api.fleet.FleetMemberType;
import com.fs.starfarer.api.impl.campaign.DModManager;
import com.fs.starfarer.api.impl.campaign.ids.*;
import com.fs.starfarer.api.impl.campaign.rulecmd.AddRemoveCommodity;
import com.fs.starfarer.api.impl.campaign.rulecmd.salvage.special.ShipRecoverySpecial;
import com.fs.starfarer.api.loading.VariantSource;
import com.fs.starfarer.api.util.Misc;
import org.lwjgl.util.vector.Vector2f;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * The wreck quests: people who want something back from the ships the Long March left behind (relatives of the
 * lost, looters, the Return). Every quest puts a named wreck on the march and a hostile fleet beside it, so it can
 * start in any save: bar, wreck site ("site" stage), fight, boarding, a choice, and a follow-up weeks later.
 * Dialogue is in rules.csv (tools/gen_exodus_wrecks.py). Stages and endings are kept like the other Exodus quests
 * (see ExodusQuests); the wreck's entity id is in $global.uafss_ex_[q]_site.
 */
public final class WreckQuests {
    private WreckQuests() {}

    public static final String LARK = "lark", SEALED = "sealed", HOARD = "hoard", SONG = "song", RETURN = "return";
    public static final String[] ALL = {LARK, SEALED, HOARD, SONG, RETURN};

    /** Memory key on the wreck of a quest, holding the quest id. */
    public static final String SITE_KEY = "$uafss_wreckQuest";
    /** Looters this close to the wreck keep the player from boarding it. */
    static final float GUARD_RANGE = 1500f;

    public static final int LARK_REWARD = 30000, HALDEN_PRICE = 100000, SEALED_REWARD = 60000,
            HOARD_PAGE = 40000, TAGS_PRICE = 25000, SONG_REWARD = 60000, RETURN_REWARD = 100000, OBSERVER_REWARD = 60000,
            TT_STAND_ASIDE = 60000, TT_PRICE = 150000;
    public static final int SLEEPERS = 31, SONG_MARINES = 40;

    static final String[] TT_WRECKS = {"aurora_Balanced", "medusa_Attack", "wolf_Strike"};

    // ------------------------------------------------------------ people

    /** People who only appear in the wreck quests' scenes. */
    public static PersonAPI person(String key) {
        FullName.Gender f = FullName.Gender.FEMALE, m = FullName.Gender.MALE;
        switch (key) {
            case "kotone": return ExodusQuests.scenePerson(key, "Kotone", "Hayashi", f, UAFSS_Ids.UAF, Ranks.CITIZEN, Ranks.POST_CITIZEN, null);
            case "halden": return ExodusQuests.scenePerson(key, "Jiro", "Halden", m, UAFSS_Ids.UAF, Ranks.SPACE_ADMIRAL, Ranks.POST_OFFICER, null);
            case "ardell": return ExodusQuests.scenePerson(key, "Tomas", "Ardell", m, UAFSS_Ids.UAF, Ranks.CITIZEN, Ranks.POST_CITIZEN, null);
            case "vess": return ExodusQuests.scenePerson(key, "Vess", "", f, Factions.PIRATES, Ranks.SPACE_CAPTAIN, Ranks.POST_GANGSTER, null);
            case "quill": return ExodusQuests.scenePerson(key, "Yara", "Quill", f, Factions.INDEPENDENT, Ranks.SPACE_CAPTAIN, Ranks.POST_SPACER, null);
            case "grel": return ExodusQuests.scenePerson(key, "Grel", "", m, Factions.PIRATES, Ranks.SPACE_CAPTAIN, Ranks.POST_GANGSTER, null);
            case "mio": return ExodusQuests.scenePerson(key, "Mio", "Tachibana", f, UAFSS_Ids.UAF, Ranks.SPACE_LIEUTENANT, Ranks.POST_OFFICER, null);
            case "suzu": return ExodusQuests.scenePerson(key, "Suzu", "", f, UAFSS_Ids.UAF, Ranks.SPACE_LIEUTENANT, Ranks.POST_OFFICER,
                    "graphics/uafss/portraits/comms_officers.png");
            case "farrow": return ExodusQuests.scenePerson(key, "Isolde", "Farrow", f, UAFSS_Ids.UAF, Ranks.SPACE_COMMANDER, Ranks.POST_OFFICER, null);
            case "ttcaptain": return ExodusQuests.scenePerson(key, "Corin", "Vale", m, Factions.TRITACHYON, Ranks.SPACE_CAPTAIN, Ranks.POST_OFFICER, null);
        }
        return null;
    }

    // ------------------------------------------------------------ availability and state

    /** Days into the game before the quest is offered; finding any march log makes all of them available. */
    static float offerDay(String q) {
        switch (q) {
            case HOARD: return 15f;
            case LARK: return 30f;
            case SEALED: return 45f;
            case SONG: return 60f;
            default: return 90f;
        }
    }

    public static boolean available(String q) {
        if (!"none".equals(ExodusQuests.stage(q)) || RiftSystem.get() == null) return false;
        return LongMarchIntel.get() != null || UAFSS_Util.daysSince("exStart") >= offerDay(q);
    }

    static String role(String q) {
        return "wq_" + q;
    }

    public static SectorEntityToken site(String q) {
        return ExodusQuests.entity(UAFSS_Util.getStr("uafss_ex_" + q + "_site", ""));
    }

    /** True while the quest's hostile fleet is close enough to the wreck to keep the player off it. */
    public static boolean guarded(ExodusManager mgr, String q) {
        CampaignFleetAPI f = mgr.fleet(role(q));
        SectorEntityToken s = site(q);
        if (f == null || s == null || f.getMemoryWithoutUpdate().getBoolean("$uafss_exBeaten")) return false;
        return f.getContainingLocation() == s.getContainingLocation() && Misc.getDistance(f.getLocation(), s.getLocation()) < GUARD_RANGE;
    }

    // ------------------------------------------------------------ start

    /** Starts a quest: its intel, its wreck and the fleet beside it. "mode" is "paid" or "half" for the hoard. */
    public static void start(ExodusManager mgr, String q, String mode, TextPanelAPI text) {
        ExodusQuestIntel i;
        SectorEntityToken site;
        switch (q) {
            case LARK:
                site = wreckInSystem(q, 0.45f, 0.7f, LongMarch.SCOUTS, "UAFS Lark");
                guard(mgr, q, site, Factions.REMNANTS, "Scavenging Ordo", 60f, 1f, "circling a wreck", null);
                i = new ExodusQuestIntel(q, "No Scout Left Behind",
                        "Scout Group Lark never came back from the Long March, and the fleet moved on without it. Kotone Hayashi's son Ren led the group. She has worked out where his ship must have stopped.");
                i.start(text);
                i.update("Find the wreck of the UAFS Lark " + where(site) + " and recover her recorder.", site, text);
                break;
            case SEALED:
                site = wreckInSystem(q, 0.3f, 0.9f, LongMarch.ARKS, "UAFS Nemuri (sealed ship)");
                guard(mgr, q, site, Factions.PIRATES, "Cold Cargo Traders", 55f, 0.7f, "cutting into a sealed ship", "vess");
                i = new ExodusQuestIntel(q, "Row Nine",
                        "Tomas Ardell woke from cryosleep on New Aurora. His wife Selka was on another sealed ship, the UAFS Nemuri, listed as lost. Now scrappers are selling pieces of her hull.");
                i.start(text);
                i.update("Reach the UAFS Nemuri " + where(site) + " before the organ traders empty her.", site, text);
                break;
            case HOARD: {
                boolean paid = "paid".equals(mode);
                UAFSS_Util.setFlag("uafss_ex_hoard_paid", paid);
                if (paid) ExodusQuests.credits(-HOARD_PAGE, text);
                site = wreckInSystem(q, 0.2f, 0.8f, new String[]{"uaf_miyo_juliet_standard", "uaf_supolev_alpha_standard"}, "UAFS Minori");
                // Quill sells the page twice when she has no share in the outcome
                guard(mgr, q, site, Factions.PIRATES, "Kanta's Pickers", paid ? 85f : 60f, 0.6f, "stripping a supply ship", "grel");
                i = new ExodusQuestIntel(q, "The Quartermaster's Hoard",
                        "While the fleet starved on the Long March, a supply ship with full holds and a dry tank was left behind. Yara Quill, a salvage boss at Los Scrapyard, has the page of the ledger that says where.");
                i.start(text);
                i.update("Loot the UAFS Minori " + where(site) + (paid ? "." : ". Quill gets half."), site, text);
                break;
            }
            case SONG:
                site = wreckInSystem(q, 0.55f, 0.95f, new String[]{"uaf_inazuma_standard", "uaf_akatsuzuma_support"}, "UAFS Utagoe");
                guard(mgr, q, site, Factions.PIRATES, "Hull Breakers", 75f, 0.7f, "besieging a wreck", null);
                i = new ExodusQuestIntel(q, "The Singing Ship",
                        "Looters talk about an Auroran wreck that sings on an open channel and shoots at anyone who comes close. Lieutenant Mio Tachibana knows the song: her father's Neukos sang it on watch.");
                i.start(text);
                i.update("Break the siege of the UAFS Utagoe " + where(site) + " and go aboard.", site, text);
                break;
            case RETURN:
                site = halcyon();
                guard(mgr, q, site, Factions.TRITACHYON, "Asset Recovery", 80f, 1f, "recovering company property", "ttcaptain");
                i = new ExodusQuestIntel(q, "The Long Way Back",
                        "Some Aurorans want to go home. Their own drives tear the rift, Tri-Tachyon's don't. Commander Farrow has found a Tri-Tachyon cruiser that fled the first battle at the rift and died at the edge of the Abyss with her drive core intact.");
                i.start(text);
                i.update("Recover the drive core of the TTS Halcyon, adrift in hyperspace near " + RiftSystem.SYSTEM_NAME + ".", site, text);
                break;
            default:
                return;
        }
        ExodusQuests.setStage(q, "site");
    }

    private static String where(SectorEntityToken site) {
        return site == null ? "" : "in " + site.getContainingLocation().getNameWithLowercaseTypeShort();
    }

    private static SectorEntityToken register(String q, SectorEntityToken w, String name, float t) {
        LongMarch.name(w, name);
        w.setDiscoverable(false);
        w.setSensorProfile(null);
        w.getMemoryWithoutUpdate().set(SITE_KEY, q);
        UAFSS_Util.setStr("uafss_ex_" + q + "_site", w.getId());
        ExodusData.get().add(w, "quest", "Wreck of the " + name, t);
        return w;
    }

    private static SectorEntityToken wreckInSystem(String q, float tMin, float tMax, String[] variants, String name) {
        Random r = new Random();
        StarSystemAPI s = marchSystem(tMin, tMax, r);
        SectorEntityToken w = RiftSystem.wreck(s, LongMarch.pick(variants, r), ShipRecoverySpecial.ShipCondition.WRECKED, false);
        SectorEntityToken focus = LongMarch.randomPlanet(s, r);
        if (focus == null) focus = s.getStar() != null ? s.getStar() : s.getCenter();
        w.setCircularOrbit(focus, r.nextFloat() * 360f, focus.getRadius() + 500f, 90f);
        return register(q, w, name, (tMin + tMax) / 2f);
    }

    /** The Tri-Tachyon cruiser that fled the battle at the rift: in hyperspace, where the Abyss begins. */
    private static SectorEntityToken halcyon() {
        Vector2f rift = RiftSystem.get().getLocation();
        Vector2f at = LongMarch.nearestAbyssPoint(rift);
        if (at == null) at = new Vector2f(rift.x + 2500f, rift.y);
        SectorEntityToken w = RiftSystem.wreck(Global.getSector().getHyperspace(), LongMarch.pick(TT_WRECKS, new Random()),
                ShipRecoverySpecial.ShipCondition.WRECKED, false);
        w.setLocation(at.x, at.y);
        LongMarch.showInHyperspace(w);
        return register(RETURN, w, "TTS Halcyon", 0f);
    }

    /**
     * A system along the march for a quest wreck: uninhabited, without a Remnant station and without another quest
     * wreck, as close as possible to the wanted stretch of the march.
     */
    private static StarSystemAPI marchSystem(float tMin, float tMax, Random r) {
        StarSystemAPI rift = RiftSystem.get();
        float riftA = Rim.angleOf(rift.getLocation());
        SectorEntityToken na = ExodusQuests.entity(UAFSS_Ids.UAF_NEW_AURORA);
        float aoiA = na == null ? riftA : Rim.angleOf(na.getLocationInHyperspace());
        List<StarSystemAPI> free = new ArrayList<>();
        for (StarSystemAPI s : Global.getSector().getStarSystems()) {
            if (s == rift || s.getHyperspaceAnchor() == null) continue;
            if (s.hasTag(Tags.THEME_CORE) || s.hasTag(Tags.SYSTEM_ABYSSAL) || s.hasTag(Tags.THEME_HIDDEN)
                    || s.hasTag(Tags.THEME_SPECIAL) || s.hasTag(Tags.SYSTEM_CUT_OFF_FROM_HYPER)) continue;
            if (LongMarch.inhabited(s) || LongMarch.hasRemnantStation(s) || hasQuestWreck(s)) continue;
            free.add(s);
        }
        List<StarSystemAPI> fits = new ArrayList<>();
        for (StarSystemAPI s : Rim.rimSystems(free).keySet()) {
            float t = Rim.marchT(s.getLocation(), riftA, aoiA);
            if (t >= tMin && t <= tMax) fits.add(s);
        }
        if (!fits.isEmpty()) return fits.get(r.nextInt(fits.size()));
        StarSystemAPI best = null;
        float bestOff = Float.MAX_VALUE;
        for (StarSystemAPI s : free) {
            float t = Rim.marchT(s.getLocation(), riftA, aoiA);
            float off = t < 0 ? 2f : Math.abs(t - (tMin + tMax) / 2f);
            if (off < bestOff) { bestOff = off; best = s; }
        }
        return best != null ? best : rift;
    }

    private static boolean hasQuestWreck(StarSystemAPI s) {
        for (String q : ALL) {
            SectorEntityToken w = site(q);
            if (w != null && w.getContainingLocation() == s) return true;
        }
        return false;
    }

    private static void guard(ExodusManager mgr, String q, SectorEntityToken site, String faction, String name, float fp, float quality,
                              String action, String commander) {
        CampaignFleetAPI f = ExodusQuests.makeFleet(faction, FleetTypes.PATROL_MEDIUM, name, ExodusQuests.scaledFP(fp), quality);
        if (f == null) return;
        ExodusQuests.placeNear(f, site, 300f);
        UAFSS_Util.makeHostileQuestFleet(f, "uafss_ex_" + q);
        f.addAssignment(FleetAssignment.ORBIT_AGGRESSIVE, site, 1000000f, action);
        if (commander != null) {
            f.setCommander(person(commander));
            if (f.getFlagship() != null) f.getFlagship().setCaptain(person(commander));
        }
        mgr.track(role(q), f);
    }

    static void onDefeated(String role) {
        for (String q : ALL) {
            if (!role(q).equals(role) || !"site".equals(ExodusQuests.stage(q))) continue;
            SectorEntityToken s = site(q);
            ExodusQuestIntel i = ExodusQuests.intel(q);
            if (i != null && s != null) i.update("The way is clear. Board the " + wreckName(q) + ".", s, null);
        }
    }

    private static String wreckName(String q) {
        switch (q) {
            case LARK: return "UAFS Lark";
            case SEALED: return "UAFS Nemuri";
            case HOARD: return "UAFS Minori";
            case SONG: return "UAFS Utagoe";
            default: return "TTS Halcyon";
        }
    }

    /** Pays or frightens the looters away from the wreck; they fly off and are no longer hostile. */
    public static void looters(ExodusManager mgr, String q, int price, TextPanelAPI text) {
        ExodusQuests.credits(-price, text);
        mgr.release(role(q), "uafss_ex_" + q);
        onDefeated(role(q));
    }

    // ------------------------------------------------------------ aboard

    private static void next(String q, String stage, String objective, MarketAPI where, TextPanelAPI text) {
        ExodusQuests.setStage(q, stage);
        ExodusQuestIntel i = ExodusQuests.intel(q);
        if (i != null) i.update(objective, where == null ? null : where.getPrimaryEntity(), text);
    }

    public static void larkBoarded(TextPanelAPI text) {
        next(LARK, "report", "Bring the Lark's recorder to Kotone Hayashi in the bar on New Aurora. Admiral Halden, whose name is on it, serves there too.",
                UAFSS_Util.newAurora(), text);
    }

    public static void sealedBoarded(TextPanelAPI text) {
        UAFSS_Util.addCrew(SLEEPERS, text);
        next(SEALED, "report", "Bring the " + SLEEPERS + " sleepers to Nur, and tell Tomas Ardell about his wife.",
                ExodusQuests.market(UAFSS_Ids.UAF_NUR_MARKET), text);
    }

    public static void sealedHarvest(ExodusManager mgr, TextPanelAPI text) {
        mgr.release(role(SEALED), "uafss_ex_" + SEALED);
        gain(Commodities.ORGANS, 40, text);
        ExodusQuests.end(SEALED, "D", "You split the Nemuri's sleepers with the organ traders. Nobody on Nur knows it was you.", false, text);
    }

    public static void hoardBoarded(TextPanelAPI text) {
        boolean paid = UAFSS_Util.flag("uafss_ex_hoard_paid");
        int div = paid ? 1 : 2;
        gain(Commodities.SUPPLIES, 200 / div, text);
        gain(Commodities.HEAVY_MACHINERY, 60 / div, text);
        gain(Commodities.HAND_WEAPONS, 120 / div, text);
        gain(Commodities.FOOD, 200 / div, text);
        next(HOARD, "tags", "Take the 212 identity discs home to New Aurora, or sell them to Yara Quill at Los Scrapyard.", UAFSS_Util.newAurora(), text);
    }

    /** The watch stands down and the Utagoe comes along under tow. */
    public static void songRelieved(TextPanelAPI text) {
        SectorEntityToken s = site(SONG);
        if (s != null) Misc.fadeAndExpire(s, 1f);
        next(SONG, "report", "Bring the UAFS Utagoe, her captain and his watch to Mio Tachibana on Vermilion.",
                ExodusQuests.market(UAFSS_Ids.UAF_VERMILION_MARKET), text);
    }

    public static void songStripped(ExodusManager mgr, TextPanelAPI text) {
        mgr.release(role(SONG), "uafss_ex_" + SONG);
        int lost = 8 + new Random().nextInt(10);
        ExodusQuests.pf().getCargo().removeMarines(lost);
        if (text != null) AddRemoveCommodity.addCommodityLossText(Commodities.MARINES, lost, text);
        gain(Commodities.BETA_CORE, 1, text);
        gain(Commodities.GAMMA_CORE, 2, text);
        ExodusQuests.uafRep(-10, text);
        UAFSS_Util.adjustPersonRel(UAFSS_Util.person(ExodusQuests.ROBOQUEEN), -15, text);
        ExodusQuests.end(SONG, "C", "Your marines took the Utagoe's bridge and pulled the cores from her watch. The song has stopped.", false, text);
    }

    public static void returnBoarded(TextPanelAPI text) {
        next(RETURN, "core", "Bring the Halcyon's drive core to Commander Farrow on Lunamun. The Observers in " + RiftSystem.SYSTEM_NAME
                + " or any Tri-Tachyon market would take it too.", ExodusQuests.market(UAFSS_Ids.UAF_LUNAMUN_MARKET), text);
    }

    // ------------------------------------------------------------ endings

    public static void finish(ExodusManager mgr, String q, String ending, TextPanelAPI text) {
        mgr.release(role(q), "uafss_ex_" + q);     // whoever is still waiting at the wreck goes home
        switch (q + " " + ending) {
            case "lark A":
                ExodusQuests.uafRep(-2, text);
                ExodusQuests.end(q, ending, "Kotone has the whole recorder. She is taking it to the Admiralty, with her son's name on the first page.", true, text);
                break;
            case "lark B":
                ExodusQuests.credits(LARK_REWARD, text);
                ExodusQuests.uafRep(3, text);
                ExodusQuests.end(q, ending, "Kotone has her son's last words. You kept the flagship's answer to yourself.", true, text);
                break;
            case "lark C":
                ExodusQuests.credits(HALDEN_PRICE, text);
                ExodusQuests.end(q, ending, "Admiral Halden bought the recorder. Kotone is still waiting for news.", false, text);
                break;
            case "sealed A":
                sleepersAshore(text);
                ExodusQuests.uafRep(3, text);
                ExodusQuests.end(q, ending, "The sleepers are on Nur. Tomas Ardell knows what the fleet surgeon did, and he has found a lawyer.", true, text);
                break;
            case "sealed B":
                sleepersAshore(text);
                ExodusQuests.uafRep(5, text);
                ExodusQuests.end(q, ending, "The sleepers are on Nur. Tomas Ardell believes his wife's pod failed in the night.", true, text);
                break;
            case "sealed C":
                sleepersAshore(text);
                ExodusQuests.credits(SEALED_REWARD, text);
                ExodusQuests.uafRep(5, text);
                ExodusQuests.end(q, ending, "The sleepers are on Nur. The surgeon's tag went into a Navy safe, and Tomas Ardell was told nothing.", true, text);
                break;
            case "hoard A":
                ExodusQuests.uafRep(6, text);
                ExodusQuests.end(q, ending, "The Minori's crew is home, 212 names on a wall on New Aurora.", true, text);
                break;
            case "hoard B":
                ExodusQuests.credits(TAGS_PRICE, text);
                ExodusQuests.end(q, ending, "Quill has a collector for the Minori's identity discs. You didn't ask who.", true, text);
                break;
            case "song A":
                ExodusQuests.credits(SONG_REWARD, text);
                ExodusQuests.uafRep(5, text);
                ExodusQuests.end(q, ending, "Captain Tachibana was buried on New Aurora. His watch went home with his daughter.", true, text);
                break;
            case "song B":
                giveUtagoe(text);
                ExodusQuests.uafRep(5, text);
                ExodusQuests.end(q, ending, "Captain Tachibana was buried on New Aurora. Mio gave you his ship.", true, text);
                break;
            case "return A":
                ExodusQuests.credits(RETURN_REWARD, text);
                ExodusQuests.uafRep(3, text);
                UAFSS_Util.adjustFactionRep(RiftSystem.AUTOMATA, -5, text);
                ExodusQuests.end(q, ending, "The Return has its drive core. Commander Farrow has started counting days.", true, text);
                break;
            case "return B":
                ExodusQuests.credits(OBSERVER_REWARD, text);
                UAFSS_Util.adjustFactionRep(RiftSystem.AUTOMATA, 8, text);
                UAFSS_Util.adjustPersonRel(UAFSS_Util.person(ExodusQuests.ROBOQUEEN), 5, text);
                ExodusQuests.end(q, ending, "The Observers have the drive core and will keep it safe from everyone.", true, text);
                break;
            case "return C":
                ExodusQuests.credits("core".equals(ExodusQuests.stage(q)) ? TT_PRICE : TT_STAND_ASIDE, text);
                UAFSS_Util.adjustFactionRep(Factions.TRITACHYON, 5, text);
                ExodusQuests.uafRep(-4, text);
                ExodusQuests.end(q, ending, "Tri-Tachyon has its drive core back, and with it everything the Halcyon recorded at the rift.", false, text);
                break;
        }
    }

    private static void sleepersAshore(TextPanelAPI text) {
        int n = Math.min(SLEEPERS, ExodusQuests.pf().getCargo().getCrew());
        ExodusQuests.pf().getCargo().removeCrew(n);
        if (text != null) AddRemoveCommodity.addCommodityLossText(Commodities.CREW, n, text);
    }

    private static void giveUtagoe(TextPanelAPI text) {
        Random r = new Random();
        FleetMemberAPI m = Global.getFactory().createFleetMember(FleetMemberType.SHIP,
                LongMarch.pick(new String[]{"uaf_inazuma_standard", "uaf_akatsuzuma_support"}, r));
        ShipVariantAPI v = m.getVariant().clone();
        v.setSource(VariantSource.REFIT);
        DModManager.setDHull(v);
        DModManager.addDMods(v, false, 2, r);
        m.setVariant(v, false, true);
        m.setShipName("UAFS Utagoe");
        ExodusQuests.pf().getFleetData().addFleetMember(m);
        m.getRepairTracker().setCR(Math.min(0.4f, m.getRepairTracker().getMaxCR()));
        if (text != null) AddRemoveCommodity.addFleetMemberGainText(m, text);
    }

    private static void gain(String commodity, int qty, TextPanelAPI text) {
        Aftermath.give(commodity, qty, text);
    }

    // ------------------------------------------------------------ weeks later

    /** One follow-up per quest, called once a day (see Aftermath for the other Exodus quests). */
    static void tick() {
        for (String q : ALL) {
            String e = Aftermath.end(q);
            if (e.isEmpty() || Aftermath.marks(q) > 0 || Aftermath.since(q) < 30f) continue;
            Aftermath.mark(q);
            later(q + " " + e);
        }
    }

    private static String found(int n) {
        return n > 0 ? " (" + n + " sites added to your Fleet log.)" : "";
    }

    private static void later(String key) {
        switch (key) {
            case "lark A":
                ExodusQuests.uafRep(5, null);
                ExodusQuests.news("Halden resigns", "Admiral Jiro Halden has resigned over a message he never passed on during the Long March. "
                        + "Eleven names were added to the Crossing roll. Kotone Hayashi read them aloud.", null);
                break;
            case "lark B":
                ExodusQuests.news("A chart from Kotone Hayashi", "\"I have finished my son's chart, so it is yours.\" She has marked wrecks the Navy never went back for."
                        + found(Aftermath.revealSites(2, "hasLog")), null);
                break;
            case "lark C":
                ExodusQuests.uafRep(-3, null);
                ExodusQuests.news("Talk on New Aurora", "Kotone Hayashi has been asking who boarded the Lark. Somebody told her. She doesn't sit in that bar any more.", null);
                break;
            case "sealed A":
                ExodusQuests.uafRep(3, null);
                ExodusQuests.news("Ardell v. the Navy", "A New Aurora court has ordered the Navy to open its medical records of the Long March. The first families have learned what happened to their sleepers. "
                        + "The records also list where other sealed ships were abandoned." + found(Aftermath.revealSites(2, "ark")), null);
                break;
            case "sealed B":
                ExodusQuests.news("A letter from Nur", "Tomas Ardell writes that he put up a stone for Selka where the ground is soft enough to dig. \"It helps to know she never woke.\"", null);
                break;
            case "sealed C":
                ExodusQuests.news("A question from Nur", "Tomas Ardell has written to every ship that ever docked at Nur, asking about row nine. Your copy arrived today.", null);
                break;
            case "sealed D":
                ExodusQuests.uafRep(-5, null);
                ExodusQuests.news("Organ ring broken up", "The Navy caught two Cold Cargo Traders near Caeli. They talked about a captain who took a share.", null);
                break;
            case "hoard A":
                Aftermath.give(UAFSS_Ids.UAF_GIFT_PRETZELS, 10, null);
                ExodusQuests.news("Letters from the Minori families", "Three families wrote, and one sent ten boxes of pastries. The youngest never met her grandfather. She wants to know what his ship looked like.", null);
                break;
            case "hoard B":
                ExodusQuests.uafRep(-4, null);
                ExodusQuests.news("Auction of march relics", "Identity discs from the UAFS Minori were auctioned in the Core as \"authentic Auroran exodus relics\". A New Aurora newsfeed is asking who sold them.", null);
                break;
            case "song A":
                ExodusQuests.news("A recording from Mio Tachibana", "Five voices and one human, slightly off-key, singing the watch song. \"They let me take the late watch,\" Mio writes.", null);
                break;
            case "song B":
                ExodusQuests.news("A note for the Utagoe", "Mio Tachibana asks after her father's ship. Your night crew admits that they have started humming the song.", null);
                break;
            case "song C":
                ExodusQuests.news("Silence on the open channel", "Looters say the singing ship has gone quiet. Mio Tachibana listened to the empty channel for a week before she stopped.", null);
                break;
            case "return A":
                ExodusQuests.news("A courier at the rift", "The Return fitted the Halcyon's core to a courier and flew to " + RiftSystem.SYSTEM_NAME
                        + ". The Rift Watch turned her back without a shot. \"But the rift didn't so much as shiver,\" Farrow writes. \"We'll ask again.\"", RiftSystem.rift());
                break;
            case "return B":
                ExodusQuests.news("A note from Lunamun", "AER-1A thanks you for thinking of her Observers. \"Some doors are best left exactly as they are, Captain. For now.\"", null);
                break;
            case "return C":
                ExodusQuests.news("Tri-Tachyon funds a survey", "Tri-Tachyon has announced a \"routine stellar survey\" of the northern rim. The Automata have doubled their buoys.", null);
                break;
        }
    }

    // ------------------------------------------------------------ console

    /** Clears a quest so it can start again (ss_exodus_start). */
    public static void reset(ExodusManager mgr, String q) {
        mgr.forget(role(q), true);
        SectorEntityToken s = site(q);
        if (s != null) s.getContainingLocation().removeEntity(s);
        ExodusQuestIntel i = ExodusQuests.intel(q);
        if (i != null) i.endImmediately();
        for (String k : new String[]{"_site", "_end", "_marks"}) UAFSS_Util.setFlag("uafss_ex_" + q + k, false);
        UAFSS_Util.clearStamp("exEnd_" + q);
        ExodusQuests.setStage(q, "none");
    }
}
