package uafss.exodus;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.*;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.campaign.rules.MemoryAPI;
import com.fs.starfarer.api.characters.FullName;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.fleet.FleetMemberAPI;
import com.fs.starfarer.api.impl.campaign.ids.*;
import com.fs.starfarer.api.impl.campaign.rulecmd.AddRemoveCommodity;
import com.fs.starfarer.api.util.Misc;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * AER-1A's rescue quests: Neukos captured by the Hegemony, Tri-Tachyon and the Luddic Church, two quests each.
 * She offers them one at a time. In the first of each pair a prison convoy can be caught on its way to a holding
 * station (if it arrives, it guards the station instead); in the second they are already at the station.
 *
 * Stage of quest q ($global.uafss_ex_[q]): none, convoy, site, aboard, done. Ending: A all home, B some home, C lost.
 * A lost rescue wrecks the relationship between the UAF and the captors (see {@link #crisis}).
 * Dialogue is in tools/gen_rescue.py, rule command uafss.rulecmd.UAFSSRescue.
 */
public final class NeukoRescue {
    private NeukoRescue() {}

    /** What the captors accept to hand the Neukos over without a fight. */
    public enum Quiet { STORY_POINT, CREDITS, COMMODITY }

    public static final class Spec {
        public final String id, title, faction;
        boolean convoy;
        float days, fleetPoints;
        int total, reward, marines, quietAmount;
        Quiet quiet;
        String quietCommodity;
        String fleetName, siteName, siteType, captorPerson;
        String description, failTitle, failNews;

        Spec(String id, String title, String faction) {
            this.id = id;
            this.title = title;
            this.faction = faction;
        }

        Spec fleet(boolean convoy, String name, float fp, String captor) {
            this.convoy = convoy;
            this.fleetName = name;
            this.fleetPoints = fp;
            this.captorPerson = captor;
            return this;
        }

        Spec site(String name, String type, int marines) {
            this.siteName = name;
            this.siteType = type;
            this.marines = marines;
            return this;
        }

        Spec terms(float days, int total, int reward) {
            this.days = days;
            this.total = total;
            this.reward = reward;
            return this;
        }

        Spec quiet(Quiet kind, String commodity, int amount) {
            this.quiet = kind;
            this.quietCommodity = commodity;
            this.quietAmount = amount;
            return this;
        }

        Spec story(String description, String failTitle, String failNews) {
            this.description = description;
            this.failTitle = failTitle;
            this.failNews = failNews;
            return this;
        }
    }

    /** In the order AER-1A offers them. */
    public static final Map<String, Spec> SPECS = new LinkedHashMap<>();

    private static void add(Spec s) {
        SPECS.put(s.id, s);
    }

    static {
        add(new Spec("rescueHeg1", "Chain of Custody", Factions.HEGEMONY)
                .fleet(true, "COMSEC Prisoner Transport", 75f, "kroll")
                .site("COMSEC Evidence Annex", "station_side05", 40)
                .terms(45f, 6, 120000).quiet(Quiet.STORY_POINT, null, 1)
                .story("A Hegemony patrol took an Automata survey ship and the six Neukos aboard. On paper they are delta-class and legal. COMSEC wants to open them and check.",
                        "COMSEC opens six Neukos",
                        "The Hegemony broadcast the teardown on every channel it owns. \"Delta-class is a lie. The Aurorans have been smuggling thinking machines into the Sector under a clerk's label.\""));
        add(new Spec("rescueTT1", "Finders, Keepers", Factions.TRITACHYON)
                .fleet(true, "Asset Recovery Convoy", 70f, "venn")
                .site("Tri-Tachyon Intake Platform", "station_side03", 40)
                .terms(45f, 5, 120000).quiet(Quiet.CREDITS, null, 150000)
                .story("Tri-Tachyon found a crippled Auroran courier, claimed it under salvage law and booked its five Neukos as recovered assets. A laboratory is waiting for them.",
                        "Tri-Tachyon patents a Neuko",
                        "Tri-Tachyon filed forty-one patents this morning, each with an exploded view of something that used to have a name. The Auroran Navy found its own fleet codes in the appendix."));
        add(new Spec("rescueLud1", "The Pyre Ship", Factions.LUDDIC_CHURCH)
                .fleet(true, "Knights' Pilgrim Convoy", 65f, "brandt")
                .site("Chapel of the Unmade", "station_side02", 40)
                .terms(45f, 8, 120000).quiet(Quiet.COMMODITY, Commodities.FOOD, 500)
                .story("Church knights took eight household Neukos from an Auroran trade delegation. They mean to burn them at a shrine, in front of a crowd.",
                        "Eight Neukos burned",
                        "The Church burned eight Neukos before a crowd of thousands and sent the recording to New Aurora. One of them can be heard asking whether anyone in the crowd is cold."));
        add(new Spec("rescueHeg2", "Exhibit A", Factions.HEGEMONY)
                .fleet(false, "Tribunal Guard Detachment", 105f, "adeyemi")
                .site("Tribunal Holding Station", "station_side05", 80)
                .terms(60f, 4, 180000).quiet(Quiet.COMMODITY, Commodities.GAMMA_CORE, 1)
                .story("The Hegemony arrested four Neuko secretaries of an Auroran trade mission. An open tribunal will use them to prove that the UAF is run by machines.",
                        "The tribunal finds against the UAF",
                        "The tribunal needed eleven minutes. The four secretaries were destroyed as Exhibit A, and the verdict names the United Aurora Federation a state governed by AI."));
        add(new Spec("rescueTT2", "Reverse Engineering", Factions.TRITACHYON)
                .fleet(false, "Laboratory Security Group", 100f, "solace")
                .site("Solace Research Platform", "station_side03", 80)
                .terms(60f, 4, 180000).quiet(Quiet.COMMODITY, Commodities.BETA_CORE, 1)
                .story("Dr. Imre Solace of Tri-Tachyon has four military Neukos on a private research platform and is learning how to stop them from wiping themselves.",
                        "Tri-Tachyon unveils its own Neuko",
                        "Tri-Tachyon showed its investors a \"companion platform\" with a familiar face and no will of its own. Dr. Solace thanked four anonymous donors."));
        add(new Spec("rescueLud2", "The Drowned Choir", Factions.LUDDIC_CHURCH)
                .fleet(false, "Shrine Guard", 95f, "fenn")
                .site("Reliquary of Still Waters", "station_side02", 80)
                .terms(60f, 3, 180000).quiet(Quiet.STORY_POINT, null, 1)
                .story("Three Neuko nurses treated the wounded of both sides after a border skirmish. The Church took them with their patients, and will drown them in a reliquary tank as a public penance.",
                        "Three nurses drowned",
                        "The Church drowned the three nurses during evening service. Two of the soldiers they had treated stood up to object, and were arrested. New Aurora has recalled its last envoy to the Church."));
    }

    static final String CONVOY = "rsConvoy", GUARD = "rsGuard", REPRISAL = "rsReprisal_";
    static final float DEPART_DAYS = 12f, OFFER_GAP_DAYS = 20f, FIRST_OFFER_DAYS = 10f;
    /** With less than this part of the time left, some of the Neukos have already wiped themselves. */
    static final float LATE = 0.35f;

    // ------------------------------------------------------------ state

    public static Spec spec(String id) {
        return id == null ? null : SPECS.get(id);
    }

    /** The rescue under way, or null. */
    public static Spec active() {
        for (Spec s : SPECS.values()) {
            String st = ExodusQuests.stage(s.id);
            if ("convoy".equals(st) || "site".equals(st) || "aboard".equals(st)) return s;
        }
        return null;
    }

    /** The next rescue AER-1A has; a faction without worlds of its own is skipped. */
    static Spec next() {
        for (Spec s : SPECS.values()) {
            if ("none".equals(ExodusQuests.stage(s.id)) && !worlds(s.faction).isEmpty()) return s;
        }
        return null;
    }

    /** The rescue she can offer now, or null: relationship 25+ for the first, 10+ later, with a pause in between. */
    public static Spec offer() {
        if (active() != null) return null;
        float rel = UAFSS_Util.rel(UAFSS_Util.person(ExodusQuests.ROBOQUEEN));
        if (UAFSS_Util.hasStamp("rescueLast")) {
            if (rel < 10f || UAFSS_Util.daysSince("rescueLast") < OFFER_GAP_DAYS) return null;
        } else if (rel < 25f || !UAFSS_Util.hasStamp("rescueReady") || UAFSS_Util.daysSince("rescueReady") < FIRST_OFFER_DAYS) {
            return null;
        }
        return next();
    }

    public static String saved(Spec s) {
        int n = ExodusQuests.num(s.id + "_saved");
        return n + " of " + s.total;
    }

    static ExodusQuestIntel intel(Spec s) {
        return ExodusQuestIntel.get(s.id);
    }

    static SectorEntityToken site(Spec s) {
        return Global.getSector().getEntityById("uafss_site_" + s.id);
    }

    static List<MarketAPI> worlds(String faction) {
        List<MarketAPI> out = new ArrayList<>();
        for (MarketAPI m : Global.getSector().getEconomy().getMarketsCopy()) {
            if (m.isHidden() || m.getSize() < 3 || m.getStarSystem() == null || m.getPrimaryEntity() == null) continue;
            if (faction.equals(m.getFactionId())) out.add(m);
        }
        return out;
    }

    // ------------------------------------------------------------ start

    /** False if the captors no longer hold any world. */
    public static boolean start(ExodusManager mgr, String id, TextPanelAPI text) {
        Spec s = spec(id);
        if (s == null) return false;
        List<MarketAPI> worlds = worlds(s.faction);
        if (worlds.isEmpty()) return false;
        Random r = new Random();
        MarketAPI dest = worlds.get(r.nextInt(worlds.size()));
        List<MarketAPI> away = new ArrayList<>();
        for (MarketAPI m : worlds) if (m.getStarSystem() != dest.getStarSystem()) away.add(m);
        MarketAPI origin = away.isEmpty() ? dest : away.get(r.nextInt(away.size()));

        SectorEntityToken site = placeSite(s, dest, r);
        UAFSS_Util.setFlag("uafss_ex_rs_loud", false);
        UAFSS_Util.setFlag("uafss_ex_rs_departed", false);
        UAFSS_Util.stamp("rescueStart");

        ExodusQuestIntel q = new ExodusQuestIntel(s.id, s.title, s.description
                + " If they are lost, the UAF will not forgive " + factionName(s.faction) + ", and neither side will back down.");
        q.durationDays = s.days;
        q.start(text);
        CampaignFleetAPI f = null;
        if (s.convoy) f = spawnFleet(s, CONVOY, origin.getPrimaryEntity(), mgr);
        if (f != null) {
            ExodusQuests.setStage(s.id, "convoy");
            f.addAssignment(FleetAssignment.ORBIT_PASSIVE, origin.getPrimaryEntity(), DEPART_DAYS, "loading prisoners");
            f.addAssignment(FleetAssignment.GO_TO_LOCATION, site, 200f, "transporting prisoners");
            f.addAssignment(FleetAssignment.ORBIT_PASSIVE, site, 1000000f, "guarding prisoners");
            q.update("Catch the " + s.fleetName + ". It leaves " + origin.getName() + " in " + (int) DEPART_DAYS + " days for the "
                    + s.siteName + " in " + dest.getStarSystem().getNameWithLowercaseType() + ".", f, text);
        } else {
            ExodusQuests.setStage(s.id, "site");
            spawnGuard(s, site, mgr);
            q.update("Get the Neukos out of the " + s.siteName + " in " + dest.getStarSystem().getNameWithLowercaseType()
                    + ". Deal with its guards, by force or over the comms.", site, text);
        }
        return true;
    }

    /** The holding station orbits the system's centre, on the far side from the captors' world and its patrols. */
    private static SectorEntityToken placeSite(Spec s, MarketAPI near, Random r) {
        StarSystemAPI sys = near.getStarSystem();
        SectorEntityToken old = site(s);
        if (old != null) old.getContainingLocation().removeEntity(old);
        SectorEntityToken centre = sys.getCenter();
        SectorEntityToken world = near.getPrimaryEntity();
        float angle = Misc.getAngleInDegrees(centre.getLocation(), world.getLocation()) + 150f + r.nextFloat() * 60f;
        float radius = Math.max(centre.getRadius() + 2000f, Misc.getDistance(centre.getLocation(), world.getLocation()) + 900f);
        SectorEntityToken site = sys.addCustomEntity("uafss_site_" + s.id, s.siteName, s.siteType, s.faction);
        site.setCircularOrbitPointingDown(centre, angle, radius, radius / 10f);
        site.getMemoryWithoutUpdate().set("$uafss_rescueSite", true);
        site.setDiscoverable(false);
        return site;
    }

    private static CampaignFleetAPI spawnFleet(Spec s, String role, SectorEntityToken at, ExodusManager mgr) {
        CampaignFleetAPI f = UAFSS_Util.makeFleet(s.faction, FleetTypes.PATROL_LARGE, s.fleetName,
                ExodusQuests.scaledFP(s.fleetPoints), s.convoy ? 20f : 0f, null, 1f);
        if (f == null) return null;
        for (FleetMemberAPI m : f.getFleetData().getMembersListCopy()) m.getRepairTracker().setCR(m.getRepairTracker().getMaxCR());
        ExodusQuests.placeNear(f, at, at.getRadius() + 250f);
        // Not hostile by default, so that the player can hail them; the rescue has its own reputation cost.
        MemoryAPI mem = f.getMemoryWithoutUpdate();
        mem.set(MemFlags.MEMORY_KEY_NO_REP_IMPACT, true);
        mem.set(MemFlags.MEMORY_KEY_LOW_REP_IMPACT, true);
        mem.set(MemFlags.FLEET_IGNORES_OTHER_FLEETS, true);
        mem.set(MemFlags.FLEET_IGNORED_BY_OTHER_FLEETS, true);
        mem.set(MemFlags.MEMORY_KEY_MISSION_IMPORTANT, true);
        mem.set("$uafss_rsFleet", true);
        Misc.makeImportant(f, "uafss_ex_" + s.id);
        PersonAPI p = person(s.captorPerson);
        f.setCommander(p);
        if (f.getFlagship() != null) f.getFlagship().setCaptain(p);
        mgr.track(role, f);
        return f;
    }

    private static void spawnGuard(Spec s, SectorEntityToken site, ExodusManager mgr) {
        CampaignFleetAPI g = spawnFleet(s, GUARD, site, mgr);
        if (g != null) g.addAssignment(FleetAssignment.ORBIT_PASSIVE, site, 1000000f, "guarding prisoners");
    }

    // ------------------------------------------------------------ daily tick

    static void tick(ExodusManager mgr) {
        Spec s = active();
        if (s == null) {
            cleanUp();
            offerNews();
            return;
        }
        String stage = ExodusQuests.stage(s.id);
        if ("aboard".equals(stage)) return;
        ExodusQuestIntel q = intel(s);
        if (q == null || q.daysLeft() <= 0f) {
            fail(mgr, s, null);
            return;
        }
        if (!"convoy".equals(stage)) return;
        SectorEntityToken site = site(s);
        CampaignFleetAPI f = mgr.fleet(CONVOY);
        if (f == null || site == null) {
            arrive(mgr, s, null);
        } else if (f.getContainingLocation() == site.getContainingLocation() && Misc.getDistance(f.getLocation(), site.getLocation()) < 700f) {
            arrive(mgr, s, f);
        } else if (!UAFSS_Util.flag("uafss_ex_rs_departed") && UAFSS_Util.daysSince("rescueStart") >= DEPART_DAYS) {
            UAFSS_Util.setFlag("uafss_ex_rs_departed", true);
            q.update("The " + s.fleetName + " is under way. Catch it before it reaches the " + s.siteName + " in "
                    + site.getContainingLocation().getNameWithLowercaseType() + ".", f, null);
        }
    }

    /** The convoy reached the station (f guards it from now on), or was lost to someone else (a new guard holds the prisoners). */
    private static void arrive(ExodusManager mgr, Spec s, CampaignFleetAPI f) {
        ExodusQuests.setStage(s.id, "site");
        mgr.forget(CONVOY, false);
        SectorEntityToken site = site(s);
        if (site == null) return;
        if (f != null) {
            f.getMemoryWithoutUpdate().unset("$uafss_" + CONVOY);
            mgr.track(GUARD, f);
        } else {
            spawnGuard(s, site, mgr);
        }
        ExodusQuestIntel q = intel(s);
        if (q == null) return;
        q.durationDays = Math.max(q.durationDays, q.daysElapsed() + 20f);
        q.update("The Neukos have reached the " + s.siteName + " in " + site.getContainingLocation().getNameWithLowercaseType()
                + ". Deal with the guards, by force or over the comms, before it is too late.", site, null);
    }

    private static void offerNews() {
        if (!UAFSS_Util.hasStamp("rescueReady") && UAFSS_Util.rel(UAFSS_Util.person(ExodusQuests.ROBOQUEEN)) >= 25f) UAFSS_Util.stamp("rescueReady");
        Spec s = offer();
        if (s == null || UAFSS_Util.flag("uafss_ex_rsNoted_" + s.id)) return;
        UAFSS_Util.setFlag("uafss_ex_rsNoted_" + s.id, true);
        MarketAPI lunamun = UAFSS_Util.findMarket(UAFSS_Ids.UAF_LUNAMUN_MARKET);
        ExodusQuests.news("A message from Lunamun", "AER-1A asks you to call on her. \"Some of my Neukos are late coming home, starfarer. "
                + capital(factionName(s.faction)) + " can explain why.\"", lunamun == null ? null : lunamun.getPrimaryEntity());
    }

    /** Removes the holding stations of finished rescues once the player is elsewhere. */
    private static void cleanUp() {
        for (Spec s : SPECS.values()) {
            SectorEntityToken e = site(s);
            if (e != null && e.getContainingLocation() != ExodusQuests.pf().getContainingLocation()) e.getContainingLocation().removeEntity(e);
        }
    }

    // ------------------------------------------------------------ the rescue

    public static CampaignFleetAPI captors(ExodusManager mgr) {
        CampaignFleetAPI f = mgr.fleet(CONVOY);
        return f != null ? f : mgr.fleet(GUARD);
    }

    public static boolean canAffordQuiet() {
        Spec s = active();
        if (s == null) return false;
        switch (s.quiet) {
            case STORY_POINT: return Global.getSector().getPlayerStats().getStoryPoints() >= s.quietAmount;
            case CREDITS: return ExodusQuests.pf().getCargo().getCredits().get() >= s.quietAmount;
            default: return ExodusQuests.pf().getCargo().getCommodityQuantity(s.quietCommodity) >= s.quietAmount;
        }
    }

    /** They give in to a threat only when clearly outgunned. */
    public static boolean canDemand(ExodusManager mgr) {
        CampaignFleetAPI f = captors(mgr);
        return f != null && UAFSS_Util.playerFleetPoints() >= f.getFleetPoints() * 1.5f;
    }

    public static boolean canRaid() {
        Spec s = active();
        return s != null && ExodusQuests.pf().getCargo().getMarines() >= s.marines;
    }

    /** The talk is over: the captors attack. */
    public static void provoke(ExodusManager mgr) {
        CampaignFleetAPI f = captors(mgr);
        if (f == null) return;
        f.getMemoryWithoutUpdate().set(MemFlags.MEMORY_KEY_MAKE_HOSTILE, true);
        f.getMemoryWithoutUpdate().set(MemFlags.MEMORY_KEY_MAKE_AGGRESSIVE, true);
        f.getMemoryWithoutUpdate().set(MemFlags.FLEET_DO_NOT_IGNORE_PLAYER, true);
    }

    public static void demand(ExodusManager mgr, TextPanelAPI text) {
        noteLoud();
        recover(mgr, text);
    }

    public static void quiet(ExodusManager mgr, TextPanelAPI text) {
        Spec s = active();
        if (s == null || !canAffordQuiet()) return;
        switch (s.quiet) {
            case STORY_POINT:
                Global.getSector().getPlayerStats().addStoryPoints(-s.quietAmount);
                UAFSS_Util.info(text, "Spent " + s.quietAmount + " story point.");
                break;
            case CREDITS:
                ExodusQuests.credits(-s.quietAmount, text);
                break;
            default:
                ExodusQuests.pf().getCargo().removeCommodity(s.quietCommodity, s.quietAmount);
                if (text != null) AddRemoveCommodity.addCommodityLossText(s.quietCommodity, s.quietAmount, text);
        }
        recover(mgr, text);
    }

    public static void raid(ExodusManager mgr, TextPanelAPI text) {
        Spec s = active();
        if (s == null || !canRaid()) return;
        int lost = s.marines / 10 + new Random().nextInt(s.marines / 5 + 1);
        ExodusQuests.pf().getCargo().removeMarines(lost);
        if (text != null) AddRemoveCommodity.addCommodityLossText(Commodities.MARINES, lost, text);
        noteLoud();
        recover(mgr, text);
    }

    /** Violence with the transponder on: everybody knows who did it, and who the player's friends are. */
    private static void noteLoud() {
        if (ExodusQuests.pf().isTransponderOn()) UAFSS_Util.setFlag("uafss_ex_rs_loud", true);
    }

    private static void recover(ExodusManager mgr, TextPanelAPI text) {
        Spec s = active();
        if (s == null || "aboard".equals(ExodusQuests.stage(s.id))) return;
        ExodusQuestIntel q = intel(s);
        boolean late = q != null && q.daysLeft() < q.durationDays * LATE;
        ExodusQuests.setNum(s.id + "_saved", late ? (s.total + 1) / 2 : s.total);
        ExodusQuests.setStage(s.id, "aboard");
        releaseCaptors(mgr, s);
        if (UAFSS_Util.flag("uafss_ex_rs_loud")) {
            UAFSS_Util.adjustFactionRep(s.faction, -8, text);
            // a grudge, but not a war: a rescue that worked never makes the two hostile (-50)
            float rel = Global.getSector().getFaction(UAFSS_Ids.UAF).getRelationship(s.faction);
            if (rel > -0.49f) shiftUafRelation(s.faction, Math.max(-0.05f, -0.49f - rel), 1f);
        }
        if (q == null) return;
        q.durationDays = 0f;
        MarketAPI lunamun = UAFSS_Util.findMarket(UAFSS_Ids.UAF_LUNAMUN_MARKET);
        q.update("Bring the Neukos (" + saved(s) + ") home to AER-1A on Lunamun.", lunamun == null ? null : lunamun.getPrimaryEntity(), text);
    }

    private static void releaseCaptors(ExodusManager mgr, Spec s) {
        for (String role : new String[]{CONVOY, GUARD}) {
            CampaignFleetAPI f = mgr.fleet(role);
            mgr.forget(role, false);
            if (f == null) continue;
            MemoryAPI mem = f.getMemoryWithoutUpdate();
            mem.unset("$uafss_rsFleet");
            mem.unset(MemFlags.MEMORY_KEY_MAKE_HOSTILE);
            mem.unset(MemFlags.MEMORY_KEY_MAKE_AGGRESSIVE);
            mem.unset(MemFlags.MEMORY_KEY_MISSION_IMPORTANT);
            Misc.makeUnimportant(f, "uafss_ex_" + s.id);
            f.clearAssignments();
            List<MarketAPI> worlds = worlds(s.faction);
            SectorEntityToken home = worlds.isEmpty() ? site(s) : nearest(worlds, f);
            if (home != null) f.addAssignment(FleetAssignment.GO_TO_LOCATION_AND_DESPAWN, home, 200f, "returning home");
        }
    }

    private static SectorEntityToken nearest(List<MarketAPI> worlds, CampaignFleetAPI f) {
        MarketAPI best = null;
        float bestD = Float.MAX_VALUE;
        for (MarketAPI m : worlds) {
            float d = Misc.getDistanceLY(m.getLocationInHyperspace(), f.getLocationInHyperspace());
            if (d < bestD) { bestD = d; best = m; }
        }
        return best == null ? null : best.getPrimaryEntity();
    }

    /** Called by ExodusQuests when a tracked fleet was beaten. */
    static void onDefeated(ExodusManager mgr, String role, CampaignFleetAPI fleet) {
        boolean byPlayer = playerNear(fleet);
        if (role.startsWith(REPRISAL)) {
            if (byPlayer) {
                ExodusQuests.credits(60000, null);
                ExodusQuests.uafRep(5, null);
                ExodusQuests.news("The expedition is broken", "You helped to stop the fleet that came to punish the UAF. The Navy paid you 60,000 credits. The quarrel is not over.", null);
            }
            return;
        }
        Spec s = active();
        if (s == null || !(CONVOY.equals(role) || GUARD.equals(role))) return;
        if (byPlayer) noteLoud();
        if (CONVOY.equals(role)) {
            if (byPlayer) {
                recover(mgr, null);
                mgr.queueDialog("UAFSSRescueCells");
            } else {
                arrive(mgr, s, null);
            }
        } else {
            releaseCaptors(mgr, s);
            ExodusQuestIntel q = intel(s);
            if (q != null) q.update("The guards are gone. Send at least " + s.marines + " marines into the " + s.siteName + ".", site(s), null);
        }
    }

    private static boolean playerNear(CampaignFleetAPI fleet) {
        CampaignFleetAPI pf = ExodusQuests.pf();
        return pf != null && pf.getContainingLocation() == fleet.getContainingLocation()
                && Misc.getDistance(pf.getLocation(), fleet.getLocation()) < 2000f;
    }

    // ------------------------------------------------------------ endings

    public static void deliver(TextPanelAPI text) {
        Spec s = active();
        if (s == null || !"aboard".equals(ExodusQuests.stage(s.id))) return;
        int n = ExodusQuests.num(s.id + "_saved");
        boolean all = n >= s.total;
        ExodusQuests.credits(s.reward * n / s.total, text);
        UAFSS_Util.adjustPersonRel(UAFSS_Util.person(ExodusQuests.ROBOQUEEN), all ? 6 : 3, text);
        ExodusQuests.uafRep(3, text);
        UAFSS_Util.stamp("rescueLast");
        ExodusQuests.end(s.id, all ? "A" : "B", all ? "All " + s.total + " Neukos are home on Lunamun."
                : saved(s) + " Neukos are home on Lunamun. The others wiped themselves before you came.", true, text);
        if (allHome()) Aftermath.give("uaf_princess_core", 1, text);
    }

    /** Every rescue finished and none of them lost: one of the Neukos asks to serve with the player. */
    public static boolean allHome() {
        for (Spec s : SPECS.values()) {
            String e = Aftermath.end(s.id);
            if (!"A".equals(e) && !"B".equals(e)) return false;
        }
        return true;
    }

    public static void abandon(ExodusManager mgr, TextPanelAPI text) {
        Spec s = active();
        if (s != null && !"aboard".equals(ExodusQuests.stage(s.id))) fail(mgr, s, text);
    }

    static void fail(ExodusManager mgr, Spec s, TextPanelAPI text) {
        releaseCaptors(mgr, s);
        UAFSS_Util.stamp("rescueLast");
        ExodusQuests.end(s.id, "C", "The Neukos are lost, and relations between the UAF and " + factionName(s.faction) + " have collapsed.", false, text);
        UAFSS_Util.adjustPersonRel(UAFSS_Util.person(ExodusQuests.ROBOQUEEN), -12, text);
        ExodusQuests.uafRep(-5, text);
        crisis(mgr, s);
    }

    /**
     * The price of a lost rescue: the UAF and the captors lose 50 points of relationship and end up at -75 or worse
     * (open hostility), and the captors send an expedition against New Aurora.
     */
    private static void crisis(ExodusManager mgr, Spec s) {
        float now = shiftUafRelation(s.faction, -0.5f, -0.75f);
        List<MarketAPI> worlds = worlds(s.faction);
        SectorEntityToken na = Global.getSector().getEntityById(UAFSS_Ids.UAF_NEW_AURORA);
        CampaignFleetAPI f = null;
        String role = REPRISAL + s.faction;
        if (!worlds.isEmpty() && na != null && mgr.fleet(role) == null) {
            MarketAPI from = worlds.get(0);
            for (MarketAPI m : worlds) if (m.getSize() > from.getSize()) from = m;
            f = UAFSS_Util.makeFleet(s.faction, FleetTypes.TASK_FORCE, "Punitive Expedition", 180f, 10f, null, 1f);
            if (f != null) {
                f.setNoFactionInName(false);
                f.getMemoryWithoutUpdate().set(MemFlags.MEMORY_KEY_WAR_FLEET, true);
                ExodusQuests.placeNear(f, from.getPrimaryEntity(), from.getPrimaryEntity().getRadius() + 300f);
                f.addAssignment(FleetAssignment.GO_TO_LOCATION, na, 200f, "sailing against New Aurora");
                f.addAssignment(FleetAssignment.PATROL_SYSTEM, na, 45f, "raiding Auroran shipping");
                f.addAssignment(FleetAssignment.GO_TO_LOCATION_AND_DESPAWN, from.getPrimaryEntity(), 200f, "returning home");
                mgr.track(role, f);
            }
        }
        ExodusQuests.news("News: " + s.failTitle, s.failNews + " Relations between the UAF and " + factionName(s.faction) + " are now at "
                + Math.round(now * 100f) + "." + (f != null ? " A punitive expedition is on its way to New Aurora." : ""), f);
    }

    /** Changes the UAF's relationship with a faction by delta and at most to cap; returns the new value (-1 to 1). */
    private static float shiftUafRelation(String faction, float delta, float cap) {
        FactionAPI uaf = Global.getSector().getFaction(UAFSS_Ids.UAF);
        if (uaf == null || Global.getSector().getFaction(faction) == null) return 0f;
        float v = Math.max(-1f, Math.min(cap, uaf.getRelationship(faction) + delta));
        uaf.setRelationship(faction, v);
        return v;
    }

    // ------------------------------------------------------------ talking about a loss

    /** A lost rescue AER-1A has not spoken about yet, or null. */
    public static Spec untoldLoss() {
        for (Spec s : SPECS.values()) {
            if ("C".equals(Aftermath.end(s.id)) && !UAFSS_Util.flag("uafss_ex_rsTold_" + s.id)) return s;
        }
        return null;
    }

    public static void lossTold() {
        for (Spec s : SPECS.values()) if ("C".equals(Aftermath.end(s.id))) UAFSS_Util.setFlag("uafss_ex_rsTold_" + s.id, true);
    }

    // ------------------------------------------------------------ console

    /** Forgets a rescue (any other one under way is dropped without consequences), so that it can start again. */
    public static void reset(ExodusManager mgr, String id) {
        Spec a = active();
        for (Spec s : new Spec[]{a, spec(id)}) {
            if (s == null) continue;
            releaseCaptors(mgr, s);
            ExodusQuestIntel q = intel(s);
            if (q != null) q.finish("Reset from the console.", false, null);
            ExodusQuests.setStage(s.id, "none");
            for (String k : new String[]{"uafss_ex_" + s.id + "_end", "uafss_ex_" + s.id + "_saved", "uafss_ex_rsTold_" + s.id, "uafss_ex_rsNoted_" + s.id}) {
                UAFSS_Util.setFlag(k, false);
            }
        }
    }

    /** Console: takes the Neukos aboard at once, without a fight. */
    public static void forceRecover(ExodusManager mgr) {
        recover(mgr, null);
    }

    // ------------------------------------------------------------ people and names

    static String factionName(String id) {
        return Global.getSector().getFaction(id).getDisplayNameWithArticle();
    }

    private static String capital(String s) {
        return s.isEmpty() ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    /** People of the rescue scenes, created on first use. The Neukos use the Automata faction's portraits. */
    public static PersonAPI person(String key) {
        if (key == null) return null;
        String id = "uafss_rs_" + key;
        if (Global.getSector().getImportantPeople().getData(id) != null) return Global.getSector().getImportantPeople().getPerson(id);
        String first, last = "", faction = RiftSystem.AUTOMATA, rank = Ranks.SPACE_LIEUTENANT, post = Ranks.POST_OFFICER;
        FullName.Gender g = FullName.Gender.FEMALE;
        switch (key) {
            case "kroll": first = "Ismene"; last = "Kroll"; faction = Factions.HEGEMONY; rank = Ranks.SPACE_COMMANDER; post = Ranks.POST_FLEET_COMMANDER; break;
            case "adeyemi": first = "Ruan"; last = "Adeyemi"; g = FullName.Gender.MALE; faction = Factions.HEGEMONY; rank = Ranks.SPACE_CAPTAIN; post = Ranks.POST_FLEET_COMMANDER; break;
            case "venn": first = "Lio"; last = "Venn"; faction = Factions.TRITACHYON; rank = Ranks.SPACE_CAPTAIN; post = Ranks.POST_FLEET_COMMANDER; break;
            case "solace": first = "Imre"; last = "Solace"; g = FullName.Gender.MALE; faction = Factions.TRITACHYON; rank = Ranks.CITIZEN; post = Ranks.POST_SCIENTIST; break;
            case "brandt": first = "Oda"; last = "Brandt"; faction = Factions.LUDDIC_CHURCH; rank = Ranks.KNIGHT_CAPTAIN; post = Ranks.POST_FLEET_COMMANDER; break;
            case "fenn": first = "Elior"; last = "Fenn"; g = FullName.Gender.MALE; faction = Factions.LUDDIC_CHURCH; rank = Ranks.BROTHER; post = Ranks.POST_CURATE; break;
            case "rescueHeg1": first = "Marigold"; break;
            case "rescueHeg2": first = "Primrose"; break;
            case "rescueTT1": first = "Foxglove"; break;
            case "rescueTT2": first = "Oleander"; break;
            case "rescueLud1": first = "Snowdrop"; break;
            case "rescueLud2": first = "Camellia"; break;
            default: return null;
        }
        if (Global.getSector().getFaction(faction) == null) faction = UAFSS_Ids.UAF;
        PersonAPI p = Global.getSector().getFaction(faction).createRandomPerson(g);
        p.setId(id);
        p.setName(new FullName(first, last, g));
        p.setRankId(rank);
        p.setPostId(post);
        Global.getSector().getImportantPeople().addPerson(p);
        return p;
    }
}
