package uafss.exodus;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.AICoreOfficerPlugin;
import com.fs.starfarer.api.campaign.CampaignFleetAPI;
import com.fs.starfarer.api.campaign.FleetAssignment;
import com.fs.starfarer.api.campaign.SectorEntityToken;
import com.fs.starfarer.api.campaign.TextPanelAPI;
import com.fs.starfarer.api.characters.FullName;
import com.fs.starfarer.api.characters.MutableCharacterStatsAPI;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.fleet.FleetMemberAPI;
import com.fs.starfarer.api.fleet.FleetMemberType;
import com.fs.starfarer.api.impl.campaign.ids.Commodities;
import com.fs.starfarer.api.impl.campaign.ids.Factions;
import com.fs.starfarer.api.impl.campaign.ids.FleetTypes;
import com.fs.starfarer.api.impl.campaign.ids.MemFlags;
import com.fs.starfarer.api.impl.campaign.ids.Ranks;
import com.fs.starfarer.api.impl.campaign.ids.Skills;
import com.fs.starfarer.api.impl.campaign.rulecmd.AddRemoveCommodity;
import com.fs.starfarer.api.util.Misc;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Issue 25: every Exodus side quest leaves a small, noticeable mark that depends on how it ended. Most marks are
 * a follow-up some weeks later (a letter, a repayment, a patrol, a revealed wreck, a returning enemy); a few are bar
 * scenes or Fleet Comms lines in rules.csv. Ending of quest q: $global.uafss_ex_[q]_end; the ending is stamped as
 * "exEnd_[q]" and the follow-ups already given are counted in $global.uafss_ex_[q]_marks.
 *
 * Also the Cook's Command officer ending: Sumire joins the player's fleet as a level 1 Neuko AI core aboard the Kestrela.
 */
public final class Aftermath {
    private Aftermath() {}

    public static final String SUMIRE_FLAG = "$uafss_sumire";
    public static final int SUMIRE_PRICE = 50000;

    static String end(String q) {
        return UAFSS_Util.getStr("uafss_ex_" + q + "_end", "");
    }

    static int marks(String q) {
        return UAFSS_Util.getInt("uafss_ex_" + q + "_marks");
    }

    static void mark(String q) {
        UAFSS_Util.addInt("uafss_ex_" + q + "_marks", 1);
    }

    /** Days since quest q ended, or -1 if it has no ending stamp (ended before 0.6.0: stamp it now). */
    static float since(String q) {
        if (end(q).isEmpty()) return -1f;
        if (!UAFSS_Util.hasStamp("exEnd_" + q)) UAFSS_Util.stamp("exEnd_" + q);
        return UAFSS_Util.daysSince("exEnd_" + q);
    }

    /** Called once a day from ExodusQuests.dailyTick. */
    static void tick(ExodusManager mgr) {
        cook(mgr);
        cloak();
        lastMoment();
        auditor();
        ears(mgr);
        survivors();
    }

    // ------------------------------------------------------------ 01 The Cook's Command

    private static void cook(ExodusManager mgr) {
        String e = end(ExodusQuests.COOK);
        float d = since(ExodusQuests.COOK);
        if (d < 0 || marks(ExodusQuests.COOK) > 0) return;
        if ("A".equals(e) && d >= 30) {
            mark(ExodusQuests.COOK);
            spawnKestrelaPatrol(mgr);
            ExodusQuests.news("The Kestrela on patrol", "The UAFS Kestrela is back on the Aoi patrol roster, Sumire still in acting command. "
                    + "Her crew is said to be the best-fed in the Navy. Hail her if you pass New Aurora.", mgr.fleet("kestrelaPatrol"));
        } else if ("B".equals(e) && d >= 45) {
            mark(ExodusQuests.COOK);
            give(UAFSS_Ids.UAF_GIFT_PRETZELS, 10, null);
            ExodusQuests.news("A parcel from the Merrow house", "Ilse Merrow writes: \"Sumire insisted.\" Inside: ten boxes of pastries, still warm "
                    + "when they left New Aurora, and a second recipe card in very careful handwriting.", null);
        } else if ("C".equals(e) && d >= 20) {
            mark(ExodusQuests.COOK);
            ExodusQuests.news("A cook remembered", "The Navy held a short service for the crew of the UAFS Kestrela. Someone left a rice ball, badly shaped, "
                    + "on the memorial plaque.", null);
        } else if ("D".equals(e) && d >= 30) {
            mark(ExodusQuests.COOK);
            ExodusQuests.news("A letter for Sumire", "Ilse Merrow writes to your flagship: \"Feed them well, and come home when you are tired.\" "
                    + "Sumire has pinned it above the Kestrela's galley stove.", null);
        }
    }

    static void spawnKestrelaPatrol(ExodusManager mgr) {
        SectorEntityToken na = Global.getSector().getEntityById(UAFSS_Ids.UAF_NEW_AURORA);
        if (na == null) return;
        CampaignFleetAPI f = ExodusQuests.makeFleet(UAFSS_Ids.UAF, FleetTypes.PATROL_SMALL, "Kestrela Patrol", 40f, 0.8f);
        if (f == null) return;
        PersonAPI sumire = ExodusQuests.person("sumire");
        f.setCommander(sumire);
        if (f.getFlagship() != null) {
            f.getFlagship().setCaptain(sumire);
            f.getFlagship().setShipName("UAFS Kestrela");
        }
        f.setNoFactionInName(false);
        f.getMemoryWithoutUpdate().set(MemFlags.MEMORY_KEY_PATROL_FLEET, true);
        ExodusQuests.placeNear(f, na, 800f);
        f.addAssignment(FleetAssignment.PATROL_SYSTEM, na, 1000000f, "patrolling Aoi");
        mgr.track("kestrelaPatrol", f);
    }

    // ------------------------------------------------------------ the Neuko captain joins (Cook's Command, ending D)

    public static boolean sumireInFleet() {
        CampaignFleetAPI pf = Global.getSector().getPlayerFleet();
        if (pf == null) return false;
        for (FleetMemberAPI m : pf.getFleetData().getMembersListCopy()) {
            if (m.getCaptain() != null && m.getCaptain().getMemoryWithoutUpdate().getBoolean(SUMIRE_FLAG)) return true;
        }
        return false;
    }

    /** Sumire as a level 1 Neuko AI core (UAF Courtesan core, or a gamma core without it), bonded to the Kestrela. */
    public static void recruitSumire(TextPanelAPI text) {
        CampaignFleetAPI pf = Global.getSector().getPlayerFleet();
        if (pf == null) return;
        String core = "uaf_courtesan_core";
        PersonAPI p = null;
        try {
            if (Global.getSettings().getCommoditySpec(core) != null) {
                AICoreOfficerPlugin plugin = Misc.getAICoreOfficerPlugin(core);
                if (plugin != null) p = plugin.createPerson(core, Factions.PLAYER, new Random());
            }
        } catch (Throwable t) {
            UAFSS_Util.log.warn("UAFSS: no UAF Courtesan core plugin, Sumire falls back to a gamma core", t);
        }
        if (p == null) {
            core = Commodities.GAMMA_CORE;
            p = Misc.getAICoreOfficerPlugin(core).createPerson(core, Factions.PLAYER, new Random());
        }
        PersonAPI scene = ExodusQuests.person("sumire");
        p.setName(new FullName("Sumire", "", FullName.Gender.FEMALE));
        if (scene != null) p.setPortraitSprite(scene.getPortraitSprite());
        p.setFaction(Factions.PLAYER);
        p.setRankId(Ranks.SPACE_CAPTAIN);
        p.setPersonality(UAFSS_Util.getStr("uafss_ex_cook_personality", "steady"));
        MutableCharacterStatsAPI st = p.getStats();
        st.setSkipRefresh(true);
        List<String> skills = new ArrayList<>();
        for (MutableCharacterStatsAPI.SkillLevelAPI sk : st.getSkillsCopy()) skills.add(sk.getSkill().getId());
        for (String id : skills) st.setSkillLevel(id, 0);
        st.setLevel(1);
        st.setSkillLevel(Skills.HELMSMANSHIP, 1);
        st.setSkipRefresh(false);
        p.getMemoryWithoutUpdate().set(SUMIRE_FLAG, true);
        Misc.setUnremovable(p, true);

        String variant = LongMarch.variantExists("uaf_m_seiichi_standard") ? "uaf_m_seiichi_standard" : LongMarch.pick(LongMarch.UAF_SHIPS, new Random());
        FleetMemberAPI m = Global.getFactory().createFleetMember(FleetMemberType.SHIP, variant);
        m.setShipName("UAFS Kestrela");
        pf.getFleetData().addFleetMember(m);
        m.setCaptain(p);
        m.getRepairTracker().setCR(Math.min(0.5f, m.getRepairTracker().getMaxCR()));
        ExodusQuests.addNeukoMode(m, p.getPersonalityAPI().getId());
        if (text != null) {
            AddRemoveCommodity.addFleetMemberGainText(m, text);
            text.setFontSmallInsignia();
            text.addPara("Sumire joins your fleet as the Kestrela's captain: a level 1 Neuko AI core. She will not leave her ship.",
                    Misc.getPositiveHighlightColor());
            text.setFontInsignia();
        }
    }

    // ------------------------------------------------------------ 02 Only the Clothes on His Back

    private static void cloak() {
        String e = end(ExodusQuests.CLOAK);
        float d = since(ExodusQuests.CLOAK);
        if (d < 0) return;
        int n = marks(ExodusQuests.CLOAK);
        if ("A".equals(e)) {
            boolean half = UAFSS_Util.flag("uafss_ex_cloak_half");
            if (half && n == 0 && d >= 45) {
                mark(ExodusQuests.CLOAK);
                ExodusQuests.credits(15000, null);
                ExodusQuests.news("A transfer from Teodor Lanning", "Teodor sends 15,000 credits with a note: \"Half of what you saved us. Hana insisted on the other half "
                        + "going to the tea house that introduced us.\"", null);
            } else if (!half && n < 3 && d >= 30 * (n + 1)) {
                mark(ExodusQuests.CLOAK);
                ExodusQuests.credits(20000, null);
                ExodusQuests.news("A transfer from Teodor Lanning", "Teodor sends 20,000 credits, instalment " + (n + 1) + " of 3. "
                        + (n == 2 ? "\"Paid in full. Hana says you are welcome to tea any time you are on New Aurora.\"" : "\"Hana keeps the ledger now. She is stricter than the bank.\""), null);
            }
        } else if ("B".equals(e) && n < 3 && d >= 60 * (n + 1)) {
            mark(ExodusQuests.CLOAK);
            if (n == 0) ExodusQuests.news("A letter from Vermilion", "Hana writes, as promised: Teodor files visas at the UAF Embassy, and she has learned to make "
                    + "Vermilion coffee badly on purpose so he will keep making it for her.", null);
            else if (n == 1) ExodusQuests.news("Another letter from Vermilion", "Hana writes again. They have a window with a view of the docks. She counts your ship "
                    + "every time it is in port, and asks you to wave.", null);
            else {
                int found = revealSites(2, "hasLog");
                ExodusQuests.news("A last letter from Vermilion", "Hana writes: the Embassy keeps old march records nobody reads. She copied the coordinates of "
                        + "wrecks from the Long March for you." + (found > 0 ? " (" + found + " sites added to your Fleet log.)" : ""), null);
            }
        } else if ("C".equals(e) && n < 6 && d >= 30 * (n + 1)) {
            mark(ExodusQuests.CLOAK);
            int c = 2000 + new Random().nextInt(4) * 1000;
            ExodusQuests.credits(c, null);
            ExodusQuests.news("Teodor's ledger", "Teodor found " + Misc.getDGSCredits(c) + " of double-billed repairs in the purser's books and got it back. "
                    + "Hana stood behind him while he made the call.", null);
        }
    }

    // ------------------------------------------------------------ 03 Last Moment Protocol

    private static void lastMoment() {
        String e = end(ExodusQuests.LAST);
        float d = since(ExodusQuests.LAST);
        if (d < 0 || marks(ExodusQuests.LAST) > 0) return;
        if (("A".equals(e) || "Ad".equals(e)) && d >= 30) {
            mark(ExodusQuests.LAST);
            int found = revealSites(2, "hasLog");
            ExodusQuests.news("A message from Bellflower", "Lieutenant Commander Rin, back on Captain Tarr's bridge: \"I held. Thank you.\" Attached are wreck "
                    + "positions she logged on old patrols past the rim." + (found > 0 ? " (" + found + " sites added to your Fleet log.)" : ""), null);
        }
    }

    // ------------------------------------------------------------ 04 The Auditor's Assistant

    private static void auditor() {
        String e = end(ExodusQuests.AUDITOR);
        float d = since(ExodusQuests.AUDITOR);
        if (d < 0 || marks(ExodusQuests.AUDITOR) > 0) return;
        if ("A".equals(e) && d >= 30) {
            mark(ExodusQuests.AUDITOR);
            ExodusQuests.credits(15000, null);
            ExodusQuests.news("Pim checks your books", "Auditor Kael's Pim went through your fleet's port fees as a thank-you and found 15,000 credits "
                    + "of overcharges." + (UAFSS_Util.flag("uafss_ex_auditor_bribed") ? " She also found the bribe you paid Vosk, and filed it under \"coffee\"." : ""), null);
        } else if ("B".equals(e) && d >= 35) {
            mark(ExodusQuests.AUDITOR);
            ExodusQuests.uafRep(2, null);
            ExodusQuests.news("Pim is back", "After a month of tests Pim is back at Auditor Kael's desk, a little quieter. The Colonel sent you a bottle and a note: "
                    + "\"She asked who brought the kit.\"", null);
        }
    }

    // ------------------------------------------------------------ 05 Ears, Tails and Bounties

    private static void ears(ExodusManager mgr) {
        String fate = UAFSS_Util.getStr("uafss_ex_ears_halloran", "");
        float d = since(ExodusQuests.EARS);
        if (d < 0 || marks(ExodusQuests.EARS) > 0) return;
        switch (fate) {
            case "tried":
                if (d >= 25) {
                    mark(ExodusQuests.EARS);
                    ExodusQuests.news("Halloran sentenced", "A Favonius court sentenced \"Butcher\" Halloran to life on a penal moon. Inspector Rook sent you a copy of the verdict, "
                            + "signed by eleven families.", null);
                }
                break;
            case "executed":
                if (d >= 15) {
                    mark(ExodusQuests.EARS);
                    ExodusQuests.news("Quiet on the outer islands", "Since Halloran's death, the pirate brokers who bought from him have stopped coming to Favonius. "
                            + "Nobody on the outer islands has gone missing.", null);
                }
                break;
            case "sold":
                if (d >= 20) {
                    mark(ExodusQuests.EARS);
                    ExodusQuests.news("Halloran hanged", "A Hegemony tribunal hanged a pirate named Halloran for crimes in Hegemony space. Favonius was not mentioned.", null);
                }
                break;
            case "freed":
                if (d >= 40) {
                    mark(ExodusQuests.EARS);
                    SectorEntityToken fav = Global.getSector().getEntityById("uaf_favonius_station");
                    if (fav == null) fav = Global.getSector().getEntityById(UAFSS_Ids.UAF_NEW_AURORA);
                    CampaignFleetAPI f = fav == null ? null : ExodusQuests.makeFleet(Factions.PIRATES, FleetTypes.PATROL_MEDIUM, "Halloran's New Crew", ExodusQuests.scaledFP(65f), 0.7f);
                    if (f != null) {
                        ExodusQuests.placeNear(f, fav, 2500f);
                        UAFSS_Util.makeHostileQuestFleet(f, "uafss_ex_ears2");
                        f.setCommander(ExodusQuests.person("halloran"));
                        if (f.getFlagship() != null) f.getFlagship().setCaptain(ExodusQuests.person("halloran"));
                        f.addAssignment(FleetAssignment.PATROL_SYSTEM, fav, 120f, "hunting the outer islands again");
                        f.addAssignment(FleetAssignment.GO_TO_LOCATION_AND_DESPAWN, fav, 30f);
                        mgr.track("halloran2", f);
                    }
                    ExodusQuests.news("Halloran is back", "Inspector Rook: \"Three girls taken from the outer islands last night. The ship that took them flies Halloran's colours.\" "
                            + "His new crew is near Favonius. Favonius Security pays 50,000 credits if you finish what you started.", f);
                }
                break;
        }
    }

    /** The freed Halloran's second crew was destroyed. */
    static void halloranBeaten() {
        ExodusQuests.credits(50000, null);
        ExodusQuests.uafRep(3, null);
        ExodusQuests.news("Halloran's last run", "Halloran's new crew is broken. Rook paid the bounty and said nothing about the first time.", null);
    }

    // ------------------------------------------------------------ crash survivors

    private static void survivors() {
        String e = end(ExodusQuests.SURV);
        float d = since(ExodusQuests.SURV);
        if (d < 0 || marks(ExodusQuests.SURV) > 0) return;
        if ("uaf".equals(e) && d >= 30) {
            mark(ExodusQuests.SURV);
            int found = revealSites(2, "ark");
            ExodusQuests.news("The sleepers remember", "Mireille Aoba and the other survivors told the Navy where their sister ships went down on the march. "
                    + "A copy came to you." + (found > 0 ? " (" + found + " sealed ships added to your Fleet log.)" : ""), null);
        } else if ("colony".equals(e) && d >= 30) {
            mark(ExodusQuests.SURV);
            ExodusQuests.news("A new farm co-op", "The march survivors on your colony started a farm co-op. They named the first field after the sealed ship that carried them.", null);
        } else if ("sold".equals(e) && d >= 20) {
            mark(ExodusQuests.SURV);
            ExodusQuests.news("Rumours in Aurora", "Spacers in UAF bars talk about forty march survivors sold to a labour broker. Your name comes up.", null);
        }
    }

    // ------------------------------------------------------------ helpers

    /** Puts up to n unrevealed Exodus sites in the Fleet log: "hasLog" for log carriers, otherwise a site kind. */
    static int revealSites(int n, String what) {
        if (!ExodusData.exists()) return 0;
        List<ExodusData.Site> pool = new ArrayList<>();
        for (ExodusData.Site s : ExodusData.get().sites) {
            SectorEntityToken e = s.entity();
            if (e == null || ExodusSiteIntel.has(e.getId())) continue;
            boolean ok = "hasLog".equals(what) ? e.getMemoryWithoutUpdate().getBoolean("$uafss_hasLog") && !e.getMemoryWithoutUpdate().getBoolean("$uafss_logRead")
                    : what.equals(s.kind);
            if (ok) pool.add(s);
        }
        Random r = new Random();
        int added = 0;
        while (added < n && !pool.isEmpty()) {
            ExodusData.Site s = pool.remove(r.nextInt(pool.size()));
            SectorEntityToken e = s.entity();
            if (!(e instanceof CampaignFleetAPI)) e.setDiscoverable(false);
            Global.getSector().getIntelManager().addIntel(new ExodusSiteIntel(e.getId(), s.kind, s.label), true);
            added++;
        }
        return added;
    }

    static void give(String commodity, int qty, TextPanelAPI text) {
        try {
            if (Global.getSettings().getCommoditySpec(commodity) == null) return;
        } catch (Throwable t) {
            return;
        }
        CampaignFleetAPI pf = Global.getSector().getPlayerFleet();
        if (pf == null) return;
        pf.getCargo().addCommodity(commodity, qty);
        if (text != null) AddRemoveCommodity.addCommodityGainText(commodity, qty, text);
    }

}
