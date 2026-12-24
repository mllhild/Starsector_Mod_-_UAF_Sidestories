package uafss.exodus;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.*;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.characters.FullName;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.combat.ShipVariantAPI;
import com.fs.starfarer.api.fleet.FleetMemberAPI;
import com.fs.starfarer.api.fleet.FleetMemberType;
import com.fs.starfarer.api.impl.campaign.fleets.FleetFactoryV3;
import com.fs.starfarer.api.impl.campaign.ids.*;
import com.fs.starfarer.api.impl.campaign.rulecmd.AddRemoveCommodity;
import com.fs.starfarer.api.util.Misc;
import org.lwjgl.util.vector.Vector2f;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;
import uafss.intel.StoryLogIntel;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

/**
 * The Exodus side quests (Brainstorming/Exodus/Quests 01-05), the AER-1A rift mission and the crash survivors.
 * Dialogue is in rules.csv (tools/gen_exodus.py); this class holds the state, the fleets and the rewards.
 * Stage of quest q: $global.uafss_ex_[q] ("none" until offered, "done" at the end); ending: $global.uafss_ex_[q]_end.
 */
public final class ExodusQuests {
    private ExodusQuests() {}

    public static final String AER = "aer", COOK = "cook", CLOAK = "cloak", LAST = "lastMoment", AUDITOR = "auditor",
            EARS = "ears", SURV = "survivors";
    public static final String ROBOQUEEN = "uaf_roboqueen";
    public static final String KIT = "uafss_maintenance_kit";

    // ------------------------------------------------------------ state

    public static String stage(String q) {
        return UAFSS_Util.getStr("uafss_ex_" + q, "none");
    }

    public static void setStage(String q, String s) {
        UAFSS_Util.setStr("uafss_ex_" + q, s);
    }

    public static int num(String key) {
        return UAFSS_Util.getInt("uafss_ex_" + key);
    }

    public static void setNum(String key, int v) {
        UAFSS_Util.setInt("uafss_ex_" + key, v);
    }

    static ExodusQuestIntel intel(String q) {
        return ExodusQuestIntel.get(q);
    }

    static void end(String q, String ending, String outcome, boolean success, TextPanelAPI text) {
        setStage(q, "done");
        UAFSS_Util.setStr("uafss_ex_" + q + "_end", ending);
        UAFSS_Util.stamp("exEnd_" + q);
        ExodusQuestIntel i = intel(q);
        if (i != null) i.finish(outcome, success, text);
    }

    /** Testing (ss_exodus_start): puts quest q back to its start, with every flag, fleet, entity and intel entry gone. */
    public static void reset(ExodusManager mgr, String q) {
        if (Arrays.asList(WreckQuests.ALL).contains(q)) WreckQuests.reset(mgr, q); // first: it finds the wreck by its flag
        ExodusQuestIntel i = intel(q);
        if (i != null) {
            if (i.mapEntity() != null) Misc.makeUnimportant(i.mapEntity(), "uafss_ex_" + q);
            i.endImmediately();
        }
        String[] prefixes = {q}, roles = {}, entities = {};
        switch (q) {
            case AER:
                roles = new String[]{"aerTT"};
                entities = new String[]{"uafss_aer_post_1", "uafss_aer_post_2", "uafss_aer_post_3"};
                break;
            case COOK:
                roles = new String[]{"kestrela", "cookRaiders", "kestrelaPatrol"};
                break;
            case CLOAK:
                prefixes = new String[]{q, "teodor"};
                roles = new String[]{"repo"};
                break;
            case LAST:
                prefixes = new String[]{q, "lm_", "tarr"};
                roles = new String[]{"varga", "vargaTT"};
                break;
            case AUDITOR:
                prefixes = new String[]{"aud"};
                roles = new String[]{"auditorPath"};
                pf().getCargo().removeCommodity(KIT, pf().getCargo().getCommodityQuantity(KIT));
                break;
            case EARS:
                roles = new String[]{"halloran", "halloran2"};
                entities = new String[]{"uafss_ears_site"};
                break;
            default:
                break;
        }
        for (String key : new ArrayList<>(UAFSS_Util.mem().getKeys())) {
            for (String p : prefixes) if (key.startsWith("$uafss_ex_" + p)) UAFSS_Util.mem().unset(key);
        }
        UAFSS_Util.clearStamp("exEnd_" + q);
        for (String r : roles) mgr.forget(r, true);
        for (String id : entities) {
            SectorEntityToken e = entity(id);
            if (e != null) e.getContainingLocation().removeEntity(e);
            ExodusData.get().remove(id);
        }
        setStage(q, "none");
    }

    static CampaignFleetAPI pf() {
        return Global.getSector().getPlayerFleet();
    }

    public static void credits(int amount, TextPanelAPI text) {
        if (amount == 0) return;
        if (amount > 0) {
            pf().getCargo().getCredits().add(amount);
            if (text != null) AddRemoveCommodity.addCreditsGainText(amount, text);
        } else {
            pf().getCargo().getCredits().subtract(-amount);
            if (text != null) AddRemoveCommodity.addCreditsLossText(-amount, text);
        }
    }

    static void uafRep(float points, TextPanelAPI text) {
        UAFSS_Util.adjustFactionRep(UAFSS_Ids.UAF, points, text);
    }

    public static void news(String title, String body, SectorEntityToken where) {
        StoryLogIntel.add(title, body, where);
    }

    static SectorEntityToken entity(String id) {
        return Global.getSector().getEntityById(id);
    }

    static MarketAPI market(String... ids) {
        return UAFSS_Util.findMarket(ids);
    }

    static float scaledFP(float base) {
        return Math.min(base * 2.5f, base + UAFSS_Util.playerFleetPoints() * 0.35f);
    }

    static CampaignFleetAPI makeFleet(String faction, String type, String name, float fp, float quality) {
        CampaignFleetAPI f = UAFSS_Util.makeFleet(faction, type, name, fp, 0f, null, quality);
        if (f == null) return null;
        for (FleetMemberAPI m : f.getFleetData().getMembersListCopy()) m.getRepairTracker().setCR(m.getRepairTracker().getMaxCR());
        return f;
    }

    static void placeNear(CampaignFleetAPI f, SectorEntityToken near, float dist) {
        near.getContainingLocation().addEntity(f);
        Vector2f p = Misc.getPointAtRadius(near.getLocation(), dist);
        f.setLocation(p.x, p.y);
    }

    // ------------------------------------------------------------ people (scene portraits)

    /** People who only appear in Exodus scenes. Created on first use with a fixed portrait. */
    public static PersonAPI person(String key) {
        String id = "uafss_ex_" + key;
        if (UAFSS_Util.person(id) != null) return UAFSS_Util.person(id);
        String first = key, last = "", faction = UAFSS_Ids.UAF, portrait = null, rank = Ranks.CITIZEN, post = Ranks.POST_CITIZEN;
        FullName.Gender g = FullName.Gender.FEMALE;
        switch (key) {
            case "sumire": first = "Sumire"; portrait = "graphics/uafss/portraits/comms_crew.png"; rank = Ranks.SPACE_CAPTAIN; post = Ranks.POST_OFFICER; break;
            case "holt": first = "Dagny"; last = "Holt"; post = Ranks.POST_SPACER; break;
            case "ilse": first = "Ilse"; last = "Merrow"; post = Ranks.POST_ARISTOCRAT; break;
            case "lyora": first = "Lyora"; last = ""; rank = Ranks.SPACE_ADMIRAL; post = Ranks.POST_OFFICER; break;
            case "teodor": first = "Teodor"; last = "Lanning"; g = FullName.Gender.MALE; break;
            case "hana": first = "Hana"; portrait = "graphics/uafss/portraits/comms_officers.png"; break;
            case "corvine": first = "Madame"; last = "Corvine"; faction = Factions.INDEPENDENT; post = Ranks.POST_INVESTOR; break;
            case "tarr": first = "Oswin"; last = "Tarr"; g = FullName.Gender.MALE; rank = Ranks.SPACE_CAPTAIN; post = Ranks.POST_OFFICER; break;
            case "rin": first = "Rin"; last = "\"Bellflower\""; portrait = "graphics/uafss/portraits/comms_officers.png"; rank = Ranks.SPACE_COMMANDER; post = Ranks.POST_OFFICER; break;
            case "varga": first = "Varga"; g = FullName.Gender.MALE; faction = Factions.PIRATES; rank = Ranks.SPACE_CAPTAIN; post = Ranks.POST_GANGSTER; break;
            case "kael": first = "Bastien"; last = "Kael"; g = FullName.Gender.MALE; faction = Factions.INDEPENDENT; post = Ranks.POST_INVESTOR; break;
            case "pim": first = "Pim"; portrait = "graphics/uafss/portraits/comms_crew.png"; faction = Factions.INDEPENDENT; break;
            case "vosk": first = "Hadria"; last = "Vosk"; faction = Factions.HEGEMONY; rank = Ranks.SPACE_COMMANDER; post = Ranks.POST_OFFICER; break;
            case "rook": first = "Tamsin"; last = "Rook"; rank = Ranks.SPACE_LIEUTENANT; post = Ranks.POST_OFFICER; break;
            case "halloran": first = "\"Butcher\""; last = "Halloran"; g = FullName.Gender.MALE; faction = Factions.PIRATES; rank = Ranks.SPACE_CAPTAIN; post = Ranks.POST_GANGSTER; break;
            case "ashwin": first = "Ashwin"; last = "Dell"; post = Ranks.POST_CITIZEN; break;
            case "observer": first = "Observer"; last = "Seven"; faction = RiftSystem.AUTOMATA; post = Ranks.POST_OFFICER; break;
            case "survivor": first = "Mireille"; last = "Aoba"; post = Ranks.POST_CITIZEN; break;
        }
        return scenePerson(key, first, last, g, faction, rank, post, portrait);
    }

    /** The scene person with this key, created on first use; portrait null keeps a random one from the faction. */
    static PersonAPI scenePerson(String key, String first, String last, FullName.Gender g, String faction, String rank, String post, String portrait) {
        String id = "uafss_ex_" + key;
        if (UAFSS_Util.person(id) != null) return UAFSS_Util.person(id);
        if (Global.getSector().getFaction(faction) == null) faction = UAFSS_Ids.UAF;
        PersonAPI p = Global.getSector().getFaction(faction).createRandomPerson(g);
        p.setId(id);
        p.setName(new FullName(first, last, g));
        p.setRankId(rank);
        p.setPostId(post);
        if (portrait != null) p.setPortraitSprite(portrait);
        Global.getSector().getImportantPeople().addPerson(p);
        return p;
    }

    // ============================================================ daily tick

    static void dailyTick(ExodusManager mgr) {
        aerOfferCheck();
        cookTrigger(mgr);
        cookTick(mgr);
        lastMomentTick(mgr);
        cloakTick();
        guardTick();
        Aftermath.tick(mgr);
        NeukoRescue.tick(mgr);
        WreckQuests.tick();
    }

    private static void guardTick() {
        StarSystemAPI sys = RiftSystem.get();
        if (sys == null || RiftSystem.rift() == null) return;
        if (RiftSystem.findGuard() != null) {
            UAFSS_Util.clearStamp("riftGuardLost");
            return;
        }
        if (!UAFSS_Util.hasStamp("riftGuardLost")) UAFSS_Util.stamp("riftGuardLost");
        if (UAFSS_Util.daysSince("riftGuardLost") >= 90f && pf().getContainingLocation() != sys) {
            RiftSystem.spawnGuard(sys, RiftSystem.rift());
            UAFSS_Util.clearStamp("riftGuardLost");
        }
    }

    // ============================================================ AER-1A: Echoes at the Edge

    /** AER-1A has the request once the player is on good terms with her (relationship 25+). */
    public static boolean aerAvailable() {
        return "none".equals(stage(AER)) && UAFSS_Util.rel(UAFSS_Util.person(ROBOQUEEN)) >= 25f && RiftSystem.get() != null;
    }

    private static void aerOfferCheck() {
        if (!aerAvailable() || UAFSS_Util.flag("uafss_ex_aerNoted")) return;
        UAFSS_Util.setFlag("uafss_ex_aerNoted", true);
        news("A message from Lunamun", "AER-1A asks you to call on her at Lunamun when it suits you. \"A small favour, Captain. Nothing urgent. Almost nothing.\"",
                UAFSS_Util.findMarket(UAFSS_Ids.UAF_LUNAMUN_MARKET) != null ? UAFSS_Util.findMarket(UAFSS_Ids.UAF_LUNAMUN_MARKET).getPrimaryEntity() : null);
    }

    public static void aerStart(TextPanelAPI text) {
        setStage(AER, "observers");
        ExodusQuestIntel q = new ExodusQuestIntel(AER, "Echoes at the Edge",
                "AER-1A's Observers at the old Tri-Tachyon black site have reported something they won't put in a message. She wants a captain she trusts to hear it in person.");
        q.start(text);
        q.update("Talk to the Observers at the Black Site Ruins in " + RiftSystem.SYSTEM_NAME + ".", entity(RiftSystem.RUINS), text);
    }

    /** The Observers send the player to three listening posts just past the rim; a Tri-Tachyon team waits at one. */
    public static void aerPosts(ExodusManager mgr, TextPanelAPI text) {
        StarSystemAPI sys = RiftSystem.get();
        if (sys == null) return;
        setStage(AER, "posts");
        setNum("aer_posts", 0);
        LocationAPI hyper = Global.getSector().getHyperspace();
        Vector2f edge = LongMarch.nearestAbyssPoint(sys.getLocation());
        float base = edge == null ? 90f : Misc.getAngleInDegrees(sys.getLocation(), edge);
        float dist = edge == null ? 2500f : Misc.getDistance(sys.getLocation(), edge) + 800f;
        SectorEntityToken first = null;
        for (int i = 1; i <= 3; i++) {
            float a = base + (i - 2) * 25f;
            Vector2f p = Misc.getUnitVectorAtDegreeAngle(a);
            p.scale(dist + i * 300f);
            Vector2f.add(p, sys.getLocation(), p);
            SectorEntityToken post = hyper.addCustomEntity("uafss_aer_post_" + i, "Observer Listening Post " + i, Entities.GENERIC_PROBE, RiftSystem.AUTOMATA);
            post.setLocation(p.x, p.y);
            post.getMemoryWithoutUpdate().set("$uafss_aerPost", true);
            post.getMemoryWithoutUpdate().set("$uafss_aerPostNum", i);
            post.setDiscoverable(false);
            post.setSensorProfile(null);
            Misc.makeImportant(post, "uafss_ex_aer");
            ExodusData.get().add(post, "quest", "Observer Listening Post " + i, 0f);
            if (i == 1) first = post;
            if (i == 2) {
                CampaignFleetAPI tt = makeFleet(Factions.TRITACHYON, FleetTypes.PATROL_MEDIUM, "Recovery Team", scaledFP(70f), 1f);
                if (tt != null) {
                    hyper.addEntity(tt);
                    tt.setLocation(p.x + 200f, p.y);
                    UAFSS_Util.makeHostileQuestFleet(tt, "uafss_ex_aer");
                    tt.addAssignment(FleetAssignment.ORBIT_AGGRESSIVE, post, 1000000f, "salvaging a listening post");
                    mgr.track("aerTT", tt);
                }
            }
        }
        ExodusQuestIntel q = intel(AER);
        if (q != null) q.update("Check the three Observer listening posts just past the rim (0 of 3).", first, text);
    }

    public static void aerPostVisited(int n, TextPanelAPI text) {
        String key = "uafss_ex_aerPost" + n;
        if (UAFSS_Util.flag(key)) return;
        UAFSS_Util.setFlag(key, true);
        SectorEntityToken post = entity("uafss_aer_post_" + n);
        if (post != null) Misc.makeUnimportant(post, "uafss_ex_aer");
        int done = num("aer_posts") + 1;
        setNum("aer_posts", done);
        ExodusQuestIntel q = intel(AER);
        if (done >= 3) {
            setStage(AER, "report");
            if (q != null) q.update("Bring the readings back to the Observers at the Black Site Ruins.", entity(RiftSystem.RUINS), text);
        } else if (q != null) {
            SectorEntityToken next = null;
            for (int i = 1; i <= 3; i++) if (!UAFSS_Util.flag("uafss_ex_aerPost" + i)) { next = entity("uafss_aer_post_" + i); break; }
            q.update("Check the three Observer listening posts just past the rim (" + done + " of 3).", next, text);
        }
    }

    public static void aerComplete(ExodusManager mgr, TextPanelAPI text) {
        credits(150000, text);
        UAFSS_Util.adjustPersonRel(UAFSS_Util.person(ROBOQUEEN), 10, text);
        UAFSS_Util.adjustFactionRep(RiftSystem.AUTOMATA, 10, text);
        for (int i = 1; i <= 3; i++) {
            SectorEntityToken post = entity("uafss_aer_post_" + i);
            if (post != null) post.getContainingLocation().removeEntity(post);
        }
        mgr.forget("aerTT", false);
        end(AER, "A", "The Observers have their readings. Something in the deep dark answers when the rift pulses.", true, text);
    }

    // ============================================================ 01 The Cook's Command

    private static void cookTrigger(ExodusManager mgr) {
        if (!"none".equals(stage(COOK))) return;
        CampaignFleetAPI pf = pf();
        if (pf == null || pf.isInHyperspace() || pf.getStarSystem() == null) return;
        StarSystemAPI here = pf.getStarSystem();
        if (here != LongMarch.systemOf(UAFSS_Ids.UAF_NEW_AURORA) && here != LongMarch.systemOf("uaf_favonius_station")) return;
        if (UAFSS_Util.factionRel(UAFSS_Ids.UAF) < -10f) return;
        if (!UAFSS_Util.hasStamp("exStart")) UAFSS_Util.stamp("exStart");
        if (UAFSS_Util.daysSince("exStart") < 20f) return;
        if (new Random().nextFloat() > 0.12f) return;
        spawnKestrela(mgr);
    }

    public static void spawnKestrela(ExodusManager mgr) {
        CampaignFleetAPI pf = pf();
        CampaignFleetAPI f = FleetFactoryV3.createEmptyFleet(UAFSS_Ids.UAF, FleetTypes.PATROL_SMALL, null);
        String[] variants = {"uaf_m_seiichi_standard", "uaf_nakiha_standard", "uaf_nakiha_standard"};
        for (String v : variants) {
            if (!LongMarch.variantExists(v)) continue;
            FleetMemberAPI m = Global.getFactory().createFleetMember(FleetMemberType.SHIP, v);
            f.getFleetData().addFleetMember(m);
            m.getRepairTracker().setCR(0.3f);
        }
        if (f.getFleetData().getNumMembers() == 0) return;
        FleetMemberAPI flag = f.getFleetData().getMembersListCopy().get(0);
        flag.setShipName("UAFS Kestrela");
        f.getFleetData().setFlagship(flag);
        PersonAPI sumire = person("sumire");
        f.setCommander(sumire);
        flag.setCaptain(sumire);
        f.setName("Damaged Patrol");
        f.setNoFactionInName(false);
        f.getMemoryWithoutUpdate().set(MemFlags.MEMORY_KEY_MAKE_NON_AGGRESSIVE, true);
        f.getMemoryWithoutUpdate().set(MemFlags.FLEET_IGNORES_OTHER_FLEETS, true);
        placeNear(f, pf, 900f);
        SectorEntityToken spot = pf.getContainingLocation().createToken(f.getLocation().x, f.getLocation().y);
        f.addAssignment(FleetAssignment.ORBIT_PASSIVE, spot, 30f, "broadcasting a distress call");
        f.addAssignment(FleetAssignment.GO_TO_LOCATION_AND_DESPAWN, entity(UAFSS_Ids.UAF_NEW_AURORA), 60f, "limping home");
        Misc.makeImportant(f, "uafss_ex_cook");
        mgr.track("kestrela", f);
        setStage(COOK, "hail");
        news("Distress call: UAFS Kestrela", "An Auroran destroyer is broadcasting a distress call nearby. Open a comm link with her fleet.", f);
    }

    public static void cookAccept(ExodusManager mgr, String personality, boolean supplies, TextPanelAPI text) {
        CampaignFleetAPI f = mgr.fleet("kestrela");
        if (f == null) return;
        if (supplies) {
            pf().getCargo().removeSupplies(30);
            if (text != null) AddRemoveCommodity.addCommodityLossText(Commodities.SUPPLIES, 30, text);
            for (FleetMemberAPI m : f.getFleetData().getMembersListCopy()) m.getRepairTracker().setCR(0.7f);
            UAFSS_Util.setFlag("uafss_ex_cook_supplied", true);
        }
        UAFSS_Util.setStr("uafss_ex_cook_personality", personality);
        PersonAPI sumire = person("sumire");
        sumire.setPersonality(personality);
        FleetMemberAPI flag = f.getFlagship();
        if (flag != null) {
            flag.setCaptain(sumire);
            addNeukoMode(flag, personality);
        }
        f.clearAssignments();
        f.addAssignment(FleetAssignment.GO_TO_LOCATION, entity(UAFSS_Ids.UAF_NEW_AURORA), 120f, "heading home under escort");
        f.addAssignment(FleetAssignment.ORBIT_PASSIVE, entity(UAFSS_Ids.UAF_NEW_AURORA), 60f, "waiting for the hearing");
        setStage(COOK, "escort");
        UAFSS_Util.stamp("cookEscort");
        ExodusQuestIntel q = new ExodusQuestIntel(COOK, "The Cook's Command",
                "The UAFS Kestrela lost her captain and first officer to Remnants near the Abyss shore. The crew elected his Neuko cook, Sumire, to command. Get them home.");
        q.start(text);
        q.update("Escort the UAFS Kestrela to New Aurora. Stay close: she can barely fight.", f, text);
    }

    /** The UAF mod's Neuko Mode hullmods set an AI personality; add the matching one if it exists. */
    static void addNeukoMode(FleetMemberAPI m, String personality) {
        String mod = "uaf_neuko_personality_" + personality;
        try {
            if (Global.getSettings().getHullModSpec(mod) == null) return;
            ShipVariantAPI v = m.getVariant().clone();
            v.setSource(com.fs.starfarer.api.loading.VariantSource.REFIT);
            v.addMod(mod);
            m.setVariant(v, false, true);
        } catch (Throwable t) {
            UAFSS_Util.log.warn("UAFSS: could not add " + mod, t);
        }
    }

    public static void cookRefuse(ExodusManager mgr, TextPanelAPI text) {
        CampaignFleetAPI f = mgr.fleet("kestrela");
        if (f != null) Misc.makeUnimportant(f, "uafss_ex_cook");
        mgr.forget("kestrela", false);
        setStage(COOK, "done");
        UAFSS_Util.setStr("uafss_ex_cook_end", "refused");
    }

    private static void cookTick(ExodusManager mgr) {
        String s = stage(COOK);
        CampaignFleetAPI f = mgr.fleet("kestrela");
        if ("hail".equals(s) && f == null) {
            // nobody answered and she limped home on her own: the call can come again in 20 days
            setStage(COOK, "none");
            UAFSS_Util.stamp("exStart");
            return;
        }
        if (!"escort".equals(s)) return;
        if (f == null) {
            end(COOK, "C", "The Kestrela never reached New Aurora. In the bars they say a cook captained a destroyer for six days.", false, null);
            return;
        }
        if (UAFSS_Util.flag("uafss_ex_cook_raiders") && !UAFSS_Util.flag("uafss_ex_cook_raidersGone")
                && (UAFSS_Util.flag("uafss_ex_cook_won") || mgr.fleet("cookRaiders") == null)) {
            UAFSS_Util.setFlag("uafss_ex_cook_raidersGone", true);
            ExodusQuestIntel q = intel(COOK);
            if (q != null) q.update("The way is clear. See the Kestrela home to New Aurora.", f, null);
        }
        if (!UAFSS_Util.flag("uafss_ex_cook_raiders") && UAFSS_Util.daysSince("cookEscort") >= 1.5f) {
            UAFSS_Util.setFlag("uafss_ex_cook_raiders", true);
            CampaignFleetAPI r = makeFleet(Factions.PIRATES, FleetTypes.PATROL_MEDIUM, "Wreck Hunters", scaledFP(45f), 0.6f);
            if (r != null) {
                placeNear(r, f, 1400f);
                UAFSS_Util.makeHostileQuestFleet(r, "uafss_ex_cook");
                r.addAssignment(FleetAssignment.INTERCEPT, f, 30f, "hunting a wounded ship");
                r.addAssignment(FleetAssignment.GO_TO_LOCATION_AND_DESPAWN, f.getContainingLocation().createToken(0, 0), 30f);
                mgr.track("cookRaiders", r);
                ExodusQuestIntel q = intel(COOK);
                if (q != null) q.update("Raiders are closing on the Kestrela. Protect her, then see her to New Aurora.", r, null);
            }
        }
        SectorEntityToken na = entity(UAFSS_Ids.UAF_NEW_AURORA);
        if (na != null && f.getContainingLocation() == na.getContainingLocation() && Misc.getDistance(f.getLocation(), na.getLocation()) < 700f) {
            Misc.makeUnimportant(f, "uafss_ex_cook");
            mgr.forget("kestrela", true);
            setStage(COOK, "hearing");
            ExodusQuestIntel q = intel(COOK);
            if (q != null) q.update("The Kestrela made it home. Attend the Navy's hearing in the bar on New Aurora.",
                    UAFSS_Util.newAurora() != null ? UAFSS_Util.newAurora().getPrimaryEntity() : na, null);
        }
    }

    public static boolean cookCanKeep() {
        return UAFSS_Util.flag("uafss_ex_cook_won") || UAFSS_Util.factionRel(UAFSS_Ids.UAF) >= 25f;
    }

    /** Ilse decides after Sumire speaks: kind if the player was careful with her. */
    public static boolean cookIlseLetsHerStay() {
        String p = UAFSS_Util.getStr("uafss_ex_cook_personality", "steady");
        return UAFSS_Util.flag("uafss_ex_cook_supplied") || Personalities.CAUTIOUS.equals(p) || Personalities.STEADY.equals(p);
    }

    public static void cookEnd(String ending, TextPanelAPI text) {
        if ("A".equals(ending)) {
            uafRep(5, text);
            credits(40000, text);
            end(COOK, "A", "Sumire keeps the Kestrela until a new captain is appointed. The crew eats properly again.", true, text);
        } else if ("B".equals(ending)) {
            uafRep(5, text);
            if (Global.getSettings().getCommoditySpec(UAFSS_Ids.UAF_GIFT_PRETZELS) != null) {
                pf().getCargo().addCommodity(UAFSS_Ids.UAF_GIFT_PRETZELS, 20);
                if (text != null) AddRemoveCommodity.addCommodityGainText(UAFSS_Ids.UAF_GIFT_PRETZELS, 20, text);
            }
            end(COOK, "B", "Sumire went home to the Merrow household. Ilse sent you pastries and a hand-written recipe card.", true, text);
        } else if ("D".equals(ending)) {
            credits(-Aftermath.SUMIRE_PRICE, text);
            uafRep(2, text);
            Aftermath.recruitSumire(text);
            end(COOK, "D", "Sumire joined your fleet as the Kestrela's captain, with Ilse Merrow's blessing and the Merrow estate paid off.", true, text);
        }
    }

    // ============================================================ 02 Only the Clothes on His Back

    public static int cloakDebt() {
        return 150000;
    }

    public static boolean cloakCanNegotiate() {
        return UAFSS_Util.factionRel(UAFSS_Ids.UAF) >= 10f || UAFSS_Util.rel(UAFSS_Util.person(ROBOQUEEN)) >= 10f;
    }

    public static void cloakPay(boolean half, TextPanelAPI text) {
        UAFSS_Util.setFlag("uafss_ex_cloak_half", half);
        credits(-(half ? cloakDebt() / 2 : cloakDebt()), text);
        uafRep(3, text);
        if (intel(CLOAK) == null) new ExodusQuestIntel(CLOAK, "Only the Clothes on His Back",
                "Teodor Lanning went into debt for the Neuko he loves, and the collectors came for her.").start(text);
        end(CLOAK, "A", "You settled Teodor's debt. He and Hana stay on New Aurora.", true, text);
    }

    /** dest: vermilion, core or fleet. */
    public static void cloakTake(ExodusManager mgr, String dest, TextPanelAPI text) {
        UAFSS_Util.setStr("uafss_ex_cloak_dest", dest);
        ExodusQuestIntel q = new ExodusQuestIntel(CLOAK, "Only the Clothes on His Back",
                "Teodor Lanning went into debt for the Neuko he loves, Hana. The debt was sold to Corvine & Daughters, and under UAF law Hana can be seized and wiped to settle it.");
        q.start(text);
        if ("fleet".equals(dest)) {
            UAFSS_Util.addCrew(2, text);
            end(CLOAK, "C", "Teodor and Hana signed on with your crew. Corvine's warrant means nothing aboard a warship.", true, text);
            return;
        }
        MarketAPI target = "vermilion".equals(dest) ? market(UAFSS_Ids.UAF_VERMILION_MARKET) : nearestCoreWorld();
        if (target == null) target = market(UAFSS_Ids.UAF_VERMILION_MARKET);
        UAFSS_Util.setStr("uafss_ex_cloak_market", target.getId());
        setStage(CLOAK, "getaway");
        SectorEntityToken na = entity(UAFSS_Ids.UAF_NEW_AURORA);
        CampaignFleetAPI repo = makeFleet(Factions.INDEPENDENT, FleetTypes.MERC_PRIVATEER, "Corvine & Daughters Repossession", scaledFP(40f), 0.7f);
        if (repo != null && na != null) {
            placeNear(repo, na, 1500f);
            UAFSS_Util.makeHostileQuestFleet(repo, "uafss_ex_cloak");
            repo.addAssignment(FleetAssignment.INTERCEPT, pf(), 20f, "serving a repossession warrant");
            repo.addAssignment(FleetAssignment.GO_TO_LOCATION_AND_DESPAWN, na, 30f);
            mgr.track("repo", repo);
        }
        q.update("Take Teodor and Hana to " + target.getName() + ". Corvine's licensed repo ships are after you.", target.getPrimaryEntity(), text);
    }

    static MarketAPI nearestCoreWorld() {
        MarketAPI best = null;
        float bestD = Float.MAX_VALUE;
        for (MarketAPI m : Global.getSector().getEconomy().getMarketsCopy()) {
            if (m.isHidden() || m.getSize() < 4) continue;
            String f = m.getFactionId();
            if (!Factions.HEGEMONY.equals(f) && !Factions.LUDDIC_CHURCH.equals(f)) continue;
            float d = Misc.getDistanceLY(m.getLocationInHyperspace(), pf().getLocationInHyperspace());
            if (d < bestD) { bestD = d; best = m; }
        }
        return best;
    }

    public static boolean cloakAtDest(MarketAPI here) {
        return here != null && "getaway".equals(stage(CLOAK)) && here.getId().equals(UAFSS_Util.getStr("uafss_ex_cloak_market", ""));
    }

    public static void cloakRepoPaid(ExodusManager mgr, TextPanelAPI text) {
        credits(-30000, text);
        releaseRepo(mgr);
    }

    private static void releaseRepo(ExodusManager mgr) {
        mgr.release("repo", "uafss_ex_cloak");
    }

    public static void cloakHandOver(ExodusManager mgr, TextPanelAPI text) {
        releaseRepo(mgr);
        end(CLOAK, "E", "You handed Hana to the collectors. Teodor still sits at the bar on New Aurora.", false, text);
    }

    public static void cloakArrive(TextPanelAPI text) {
        String dest = UAFSS_Util.getStr("uafss_ex_cloak_dest", "vermilion");
        if ("vermilion".equals(dest)) {
            if (UAFSS_Util.flag("uafss_ex_cloak_fought")) uafRep(-2, text);
            end(CLOAK, "B", "Teodor and Hana settled on Vermilion. Teodor found clerk work at the UAF Embassy, of all places.", true, text);
        } else {
            UAFSS_Util.stamp("cloakCore");
            end(CLOAK, "D", "You left Teodor and Hana on a Core World.", false, text);
        }
    }

    private static void cloakTick() {
        if (!"D".equals(UAFSS_Util.getStr("uafss_ex_cloak_end", "")) || UAFSS_Util.flag("uafss_ex_cloak_news")) return;
        if (UAFSS_Util.daysSince("cloakCore") < 20f) return;
        UAFSS_Util.setFlag("uafss_ex_cloak_news", true);
        news("News: synthetic destroyed by mob", "A Core World newsfeed: a mob tore apart an \"illegal synthetic\" in a market street. Her owner, a Teodor Lanning, was arrested.", null);
        uafRep(-3, null);
    }

    // ============================================================ 03 Last Moment Protocol

    public static void lastMomentStart(ExodusManager mgr, TextPanelAPI text) {
        SectorEntityToken ganchab = entity("uaf_clotho_station");
        if (ganchab == null) ganchab = entity("uaf_favonius_station");
        if (ganchab == null) return;
        setStage(LAST, "hunt");
        CampaignFleetAPI varga = makeFleet(Factions.PIRATES, FleetTypes.PATROL_MEDIUM, "Varga's Crew", scaledFP(55f), 0.7f);
        if (varga != null) {
            placeNear(varga, ganchab, 2500f);
            UAFSS_Util.makeHostileQuestFleet(varga, "uafss_ex_lastMoment");
            varga.addAssignment(FleetAssignment.PATROL_SYSTEM, ganchab, 1000000f, "waiting for a buyer");
            varga.setCommander(person("varga"));
            if (varga.getFlagship() != null) varga.getFlagship().setCaptain(person("varga"));
            mgr.track("varga", varga);
        }
        ExodusQuestIntel q = new ExodusQuestIntel(LAST, "Last Moment Protocol",
                "Captain Oswin Tarr's Neuko, Lieutenant Commander Rin, was taken by pirates near the Caeli fringe. Military Neukos wipe themselves when captured. Rin is holding off, because she believes someone is coming. The pirates mean to sell her to Tri-Tachyon near Ganchab.");
        q.durationDays = 30f;
        q.start(text);
        q.update("Find Varga's pirates near Ganchab in Caeli. Rin's beacon: steady three-second pulses.", varga != null ? varga : ganchab, text);
    }

    public static float lastMomentDaysLeft() {
        ExodusQuestIntel q = intel(LAST);
        return q == null ? 0 : q.daysLeft();
    }

    private static void lastMomentTick(ExodusManager mgr) {
        if (!"hunt".equals(stage(LAST))) return;
        ExodusQuestIntel q = intel(LAST);
        if (q == null) return;
        float left = q.daysLeft();
        CampaignFleetAPI varga = mgr.fleet("varga");
        if (left <= 20f && !UAFSS_Util.flag("uafss_ex_lm_p20")) {
            UAFSS_Util.setFlag("uafss_ex_lm_p20", true);
            q.update("Find Varga's pirates near Ganchab. Rin's beacon: irregular two-second pulses. She is under diagnostics.", varga, null);
        }
        if (left <= 15f && !UAFSS_Util.flag("uafss_ex_lm_tt") && varga != null) {
            UAFSS_Util.setFlag("uafss_ex_lm_tt", true);
            CampaignFleetAPI tt = makeFleet(Factions.TRITACHYON, FleetTypes.PATROL_SMALL, "Research Escort", scaledFP(35f), 1f);
            if (tt != null) {
                placeNear(tt, varga, 300f);
                UAFSS_Util.makeHostileQuestFleet(tt, "uafss_ex_lastMoment");
                tt.addAssignment(FleetAssignment.ORBIT_AGGRESSIVE, varga, 1000000f, "escorting a purchase");
                mgr.track("vargaTT", tt);
            }
        }
        if (left <= 10f && !UAFSS_Util.flag("uafss_ex_lm_p10")) {
            UAFSS_Util.setFlag("uafss_ex_lm_p10", true);
            q.update("Find Varga's pirates near Ganchab. Rin's beacon: one-second pulses. The wipe is close.", varga, null);
        }
        if (left <= 0f) {
            mgr.forget("varga", true);
            mgr.forget("vargaTT", true);
            uafRep(-3, null);
            end(LAST, "C", "The beacon went silent. Varga made the hand-off; Tri-Tachyon has Rin, or what is left of her.", false, null);
        }
    }

    public static void lastMomentBuy(ExodusManager mgr, TextPanelAPI text) {
        credits(-120000, text);
        mgr.forget("varga", true);
        mgr.forget("vargaTT", true);
        setStage(LAST, "rig");
    }

    public static void lastMomentEnd(ExodusManager mgr, String ending, TextPanelAPI text) {
        mgr.forget("varga", false);
        mgr.forget("vargaTT", false);
        if ("A".equals(ending) || "Ad".equals(ending)) {
            credits(80000, text);
            uafRep(5, text);
            UAFSS_Util.adjustPersonRel(UAFSS_Util.person(ROBOQUEEN), 5, text);
            end(LAST, ending, "Ad".equals(ending) ? "Rin went home to Tarr, with gaps in her memory. She still told him she held."
                    : "Rin went home to Captain Tarr with her memory intact. \"Tell him I held.\"", true, text);
        } else {
            credits(30000, text);
            end(LAST, "B", "Rin went home blank. Tarr took her anyway, and is teaching her how he takes his coffee, again.", false, text);
        }
    }

    // ============================================================ 04 The Auditor's Assistant

    public static void auditorStart(ExodusManager mgr, TextPanelAPI text) {
        MarketAPI dest = auditorDestination();
        if (dest == null) return;
        UAFSS_Util.setStr("uafss_ex_auditor_market", dest.getId());
        setStage(AUDITOR, "deliver");
        setNum("aud_sup", 0);
        setNum("aud_sus", 0);
        if (Global.getSettings().getCommoditySpec(KIT) != null) {
            pf().getCargo().addCommodity(KIT, 1);
            if (text != null) AddRemoveCommodity.addCommodityGainText(KIT, 1, text);
        }
        CampaignFleetAPI path = makeFleet(Factions.LUDDIC_PATH, FleetTypes.PATROL_MEDIUM, "Sister Mael's Faithful", scaledFP(45f), 0.5f);
        if (path != null && dest.getStarSystem() != null) {
            placeNear(path, dest.getPrimaryEntity(), 3000f);
            UAFSS_Util.makeHostileQuestFleet(path, "uafss_ex_auditor");
            path.addAssignment(FleetAssignment.INTERCEPT, pf(), 60f, "hunting the witch's courier");
            path.addAssignment(FleetAssignment.GO_TO_LOCATION_AND_DESPAWN, dest.getPrimaryEntity(), 30f);
            mgr.track("auditorPath", path);
        }
        ExodusQuestIntel q = new ExodusQuestIntel(AUDITOR, "The Auditor's Assistant",
                "The UAF Embassy on Vermilion needs a sealed maintenance kit delivered to Senior Auditor Bastien Kael, whose export Neuko keeps his books. Word of the kit has reached people who hate Neukos.");
        q.start(text);
        q.update("Deliver the maintenance kit to Auditor Kael at " + dest.getName() + ".", dest.getPrimaryEntity(), text);
    }

    /** Iron Shell if installed, otherwise the largest Hegemony military market. */
    static MarketAPI auditorDestination() {
        MarketAPI best = null;
        for (MarketAPI m : Global.getSector().getEconomy().getMarketsCopy()) {
            if (m.isHidden()) continue;
            String f = m.getFactionId();
            if ("ironshell".equals(f) || "iron_shell".equals(f)) {
                if (best == null || !f.equals(best.getFactionId()) || m.getSize() > best.getSize()) best = m;
            }
        }
        if (best != null) return best;
        for (MarketAPI m : Global.getSector().getEconomy().getMarketsCopy()) {
            if (m.isHidden() || !Factions.HEGEMONY.equals(m.getFactionId())) continue;
            boolean mil = m.hasIndustry(Industries.MILITARYBASE) || m.hasIndustry(Industries.HIGHCOMMAND);
            if (best == null || (mil && m.getSize() >= best.getSize())) best = m;
        }
        return best;
    }

    public static boolean auditorHere(MarketAPI here) {
        return here != null && "deliver".equals(stage(AUDITOR)) && here.getId().equals(UAFSS_Util.getStr("uafss_ex_auditor_market", ""));
    }

    public static void auditorDeliver(TextPanelAPI text) {
        if (pf().getCargo().getCommodityQuantity(KIT) >= 1) {
            pf().getCargo().removeCommodity(KIT, 1);
            if (text != null) AddRemoveCommodity.addCommodityLossText(KIT, 1, text);
        }
        setStage(AUDITOR, "inspection");
    }

    public static void auditorEnd(String ending, boolean bribed, TextPanelAPI text) {
        String shell = Global.getSector().getFaction("ironshell") != null ? "ironshell" : Factions.HEGEMONY;
        if ("A".equals(ending)) {
            if (bribed) credits(-20000, text);
            credits(40000, text);
            uafRep(3, text);
            UAFSS_Util.adjustFactionRep(shell, 3, text);
            if (bribed) UAFSS_Util.setFlag("uafss_ex_auditor_bribed", true);
            end(AUDITOR, "A", "Pim was cleared and stays with Auditor Kael. The Colonel threw a party; Pim made the coffee.", true, text);
        } else if ("B".equals(ending)) {
            credits(20000, text);
            UAFSS_Util.adjustFactionRep(Factions.HEGEMONY, 3, text);
            end(AUDITOR, "B", "Pim was held for further testing. She came back a month later, a little quieter.", true, text);
        } else {
            UAFSS_Util.adjustFactionRep(Factions.HEGEMONY, 5, text);
            uafRep(-5, text);
            news("News: exchange program suspended", "\"Iron Shell-UAF exchange program suspended\" after a Hegemony inspector confiscated an export synthetic. Its owner, Senior Auditor Kael, resigned.", null);
            end(AUDITOR, "C", "Pim was taken to a Hegemony COMSEC lab. Auditor Kael resigned.", false, text);
        }
    }

    // ============================================================ 05 Ears, Tails and Bounties

    public static void earsStart(TextPanelAPI text) {
        setStage(EARS, "leads");
        ExodusQuestIntel q = new ExodusQuestIntel(EARS, "Ears, Tails and Bounties",
                "Eleven Aurorans with animal ears and tails, or futanari, were taken from Favonius's outer islands in six weeks. Inspector Tamsin Rook of Favonius Security wants them found before they are sold. The witness Kit heard a name: Halloran.");
        q.start(text);
        MarketAPI scrap = market("uaf_namnlos_station_market", "uaf_namnlos_station");
        q.update("Follow a lead: the brokers at Los Scrapyard, or Alexandra's security on Nur. Both are in Caeli.",
                scrap != null ? scrap.getPrimaryEntity() : null, text);
    }

    public static void earsReveal(ExodusManager mgr, TextPanelAPI text) {
        if (!"leads".equals(stage(EARS))) return;
        SectorEntityToken focus = entity("uaf_ayama");
        if (focus == null) focus = entity("uaf_ayama_gas_giant");
        if (focus == null && LongMarch.systemOf(UAFSS_Ids.UAF_NEW_AURORA) != null) focus = LongMarch.systemOf(UAFSS_Ids.UAF_NEW_AURORA).getStar();
        if (focus == null) return;
        SectorEntityToken site = focus.getContainingLocation().addCustomEntity("uafss_ears_site", "Hollow Mining Station", "station_mining00", Factions.PIRATES);
        site.setCircularOrbitPointingDown(focus, new Random().nextFloat() * 360f, focus.getRadius() + 700f, 60f);
        site.getMemoryWithoutUpdate().set("$uafss_earsSite", true);
        site.setDiscoverable(false);
        CampaignFleetAPI guard = makeFleet(Factions.PIRATES, FleetTypes.PATROL_MEDIUM, "Halloran's Crew", scaledFP(60f), 0.7f);
        if (guard != null) {
            placeNear(guard, site, 250f);
            UAFSS_Util.makeHostileQuestFleet(guard, "uafss_ex_ears");
            guard.addAssignment(FleetAssignment.ORBIT_AGGRESSIVE, site, 1000000f, "guarding the holding station");
            guard.setCommander(person("halloran"));
            if (guard.getFlagship() != null) guard.getFlagship().setCaptain(person("halloran"));
            mgr.track("halloran", guard);
        }
        setStage(EARS, "site");
        ExodusData.get().add(site, "quest", "Halloran's holding station", 0.98f);
        ExodusQuestIntel q = intel(EARS);
        if (q != null) q.update("Raid Halloran's holding station in " + site.getContainingLocation().getNameWithLowercaseType() + ".", site, text);
    }

    public static boolean earsGuardAlive(ExodusManager mgr) {
        return mgr.fleet("halloran") != null;
    }

    /** approach: assault, buyer or sneak. */
    public static int earsSaved(String approach) {
        ExodusQuestIntel q = intel(EARS);
        boolean fast = q != null && q.daysElapsed() <= 15f;
        switch (approach) {
            case "sneak": return 4;
            case "buyer": return 8;
            default: return fast ? 8 : 5;
        }
    }

    public static void earsCells(ExodusManager mgr, String approach, TextPanelAPI text) {
        int saved = earsSaved(approach);
        setNum("ears_saved", saved);
        UAFSS_Util.setStr("uafss_ex_ears_approach", approach);
        if ("assault".equals(approach)) {
            int lost = 3 + new Random().nextInt(8);
            int have = pf().getCargo().getMarines();
            pf().getCargo().removeMarines(Math.min(lost, have));
            if (text != null) AddRemoveCommodity.addCommodityLossText(Commodities.MARINES, Math.min(lost, have), text);
        }
        if ("buyer".equals(approach)) Global.getSector().getPlayerStats().addStoryPoints(-1);
        boolean caught = "assault".equals(approach) || ("buyer".equals(approach) && new Random().nextBoolean());
        UAFSS_Util.setFlag("uafss_ex_ears_caught", caught);
        if (!caught) mgr.forget("halloran", true);
        setStage(EARS, "cells");
        if (text != null) text.addPara("Captives saved: " + saved + " of 8.", Misc.getHighlightColor(), "" + saved);
    }

    public static void earsEnd(ExodusManager mgr, String fate, TextPanelAPI text) {
        int saved = Math.max(1, num("ears_saved"));
        credits(8000 * saved, text);
        String ending = "A";
        switch (fate) {
            case "tried": uafRep(5, text); break;
            case "freed": ending = "B"; UAFSS_Util.setFlag("uafss_ex_ears_hasBuyerList", true); uafRep(3, text); break;
            case "executed": uafRep(3, text); UAFSS_Util.adjustFactionRep(Factions.PIRATES, -5, text); break;
            case "sold": uafRep(3, text); credits(30000, text); break;
            default: uafRep(3, text); break;
        }
        UAFSS_Util.setStr("uafss_ex_ears_halloran", fate);
        SectorEntityToken site = entity("uafss_ears_site");
        if (site != null) Misc.makeUnimportant(site, "uafss_ex_ears");
        mgr.forget("halloran", true);
        end(EARS, ending, saved + " captives brought home to Favonius." + ("B".equals(ending) ? " Halloran is free, but you have his list of Core World buyers." : ""), true, text);
    }

    // ============================================================ crash survivors

    public static void survivorsTake(String how, TextPanelAPI text) {
        SectorEntityToken p = entity(ExodusData.get().survivorPlanetId);
        if (p != null) p.getMemoryWithoutUpdate().unset("$uafss_survivors");
        UAFSS_Util.addCrew(40, text);
        switch (how) {
            case "crew":
                setStage(SURV, "done");
                UAFSS_Util.setStr("uafss_ex_survivors_end", "crew");
                UAFSS_Util.stamp("exEnd_" + SURV);
                break;
            case "uaf":
            case "colony": {
                setStage(SURV, how);
                ExodusQuestIntel q = new ExodusQuestIntel(SURV, "The Sleepers Under the Nexus",
                        "Forty Aurorans woke from a crashed sealed ship and hid from the Remnants for years. They are aboard your fleet now.");
                q.start(text);
                q.update("uaf".equals(how) ? "Bring the survivors to New Aurora or Lunamun." : "Bring the survivors to one of your colonies.",
                        "uaf".equals(how) && UAFSS_Util.newAurora() != null ? UAFSS_Util.newAurora().getPrimaryEntity() : null, text);
                break;
            }
        }
    }

    public static boolean survivorsCanDeliver(MarketAPI here) {
        if (here == null) return false;
        String s = stage(SURV);
        if ("uaf".equals(s)) return here == UAFSS_Util.newAurora() || here == UAFSS_Util.findMarket(UAFSS_Ids.UAF_LUNAMUN_MARKET);
        if ("colony".equals(s)) return here.isPlayerOwned();
        return false;
    }

    public static boolean survivorsCanSell(MarketAPI here) {
        return here != null && ("uaf".equals(stage(SURV)) || "colony".equals(stage(SURV))) && Factions.PIRATES.equals(here.getFactionId());
    }

    public static void survivorsDeliver(String how, TextPanelAPI text) {
        int have = Math.min(40, pf().getCargo().getCrew());
        pf().getCargo().removeCrew(have);
        if (text != null) AddRemoveCommodity.addCommodityLossText(Commodities.CREW, have, text);
        switch (how) {
            case "uaf":
                uafRep(8, text);
                credits(20000, text);
                end(SURV, "uaf", "The survivors are home. The Navy asked them a great many questions about the march.", true, text);
                break;
            case "colony":
                end(SURV, "colony", "The survivors settled on your colony.", true, text);
                break;
            case "sold":
                credits(40000, text);
                if (UAFSS_Util.factionRel(UAFSS_Ids.UAF) > -50f) uafRep(-10, text);
                end(SURV, "sold", "You sold the survivors to a labour broker. Word travels.", false, text);
                break;
        }
    }

    // ============================================================ sealed ships

    /** Pirate-commissioned captains and anyone who has saturation-bombed a world may take organs instead of sleepers. */
    public static boolean darkPath() {
        if (Factions.PIRATES.equals(Misc.getCommissionFactionId())) return true;
        return Global.getSector().getCharacterData().getMemoryWithoutUpdate().getFloat(MemFlags.PLAYER_ATROCITIES) > 0;
    }

    public static void arkOrgans(SectorEntityToken ark, TextPanelAPI text) {
        if (ark == null) return;
        Misc.setSalvageSpecial(ark, null);
        int n = 15 + new Random().nextInt(20);
        pf().getCargo().addCommodity(Commodities.ORGANS, n);
        if (text != null) AddRemoveCommodity.addCommodityGainText(Commodities.ORGANS, n, text);
        ark.getMemoryWithoutUpdate().set("$uafss_arkHarvested", true);
    }

    // ============================================================ battles

    static void onBattle(ExodusManager mgr, String role, CampaignFleetAPI fleet, CampaignFleetAPI winner, BattleAPI battle) {
        if ("kestrela".equals(role) && "escort".equals(stage(COOK))) {
            boolean alive = false;
            for (FleetMemberAPI m : fleet.getFleetData().getMembersListCopy()) if ("UAFS Kestrela".equals(m.getShipName())) alive = true;
            if (!alive) {
                mgr.forget("kestrela", false);
                uafRep(-2, null);
                end(COOK, "C", "The Kestrela was lost on the way home. In the bars they say a cook captained a destroyer for six days.", false, null);
            }
        }
    }

    static void onDefeated(ExodusManager mgr, String role, CampaignFleetAPI fleet) {
        if (role.startsWith("rs")) {
            NeukoRescue.onDefeated(mgr, role, fleet);
            return;
        }
        switch (role) {
            case "kestrela":
                if ("escort".equals(stage(COOK)) || "hail".equals(stage(COOK))) {
                    uafRep(-2, null);
                    end(COOK, "C", "The Kestrela was lost. In the bars they say a cook captained a destroyer for six days.", false, null);
                }
                break;
            case "cookRaiders":
                UAFSS_Util.setFlag("uafss_ex_cook_won", true);
                break;
            case "repo":
                UAFSS_Util.setFlag("uafss_ex_cloak_fought", true);
                uafRep(-5, null);
                break;
            case "varga":
                if ("hunt".equals(stage(LAST))) {
                    setStage(LAST, "rig");
                    mgr.queueDialog("UAFSSExRinRig");
                }
                break;
            case "vargaTT":
                UAFSS_Util.adjustFactionRep(Factions.TRITACHYON, -5, null);
                break;
            case "halloran":
                break;
            case "halloran2":
                Aftermath.halloranBeaten();
                break;
            case "aerTT":
                UAFSS_Util.setFlag("uafss_ex_aer_ttBeaten", true);
                break;
            default:
                WreckQuests.onDefeated(role);
                break;
        }
    }
}
