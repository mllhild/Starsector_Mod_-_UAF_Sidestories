package uafss.world;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.*;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.campaign.econ.SubmarketAPI;
import com.fs.starfarer.api.fleet.FleetMemberAPI;
import com.fs.starfarer.api.impl.campaign.ids.*;
import com.fs.starfarer.api.impl.campaign.submarkets.StoragePlugin;
import com.fs.starfarer.api.util.Misc;
import uafss.UAFSS_Ids;
import uafss.UAFSS_Util;

/**
 * Hem Fayette: the half-built House LaFayette station above New Aurora.
 * Replaces the UAF mod's "Decommissioned Space Habitat" at game start (design question 3.1).
 */
public final class HemFayette {
    private HemFayette() {}

    public static SectorEntityToken get() {
        return Global.getSector().getEntityById(UAFSS_Ids.HEM_FAYETTE);
    }

    /** Removes the UAF habitat and spawns Hem Fayette in its orbit. Safe to call more than once. */
    public static void generate(boolean newGame) {
        if (get() != null) return;
        SectorEntityToken old = Global.getSector().getEntityById(UAFSS_Ids.UAF_OLD_STATION);
        SectorEntityToken newAurora = Global.getSector().getEntityById(UAFSS_Ids.UAF_NEW_AURORA);
        if (newAurora == null) {
            UAFSS_Util.log.error("UAFSS: New Aurora not found; is the UAF mod enabled? Hem Fayette not created.");
            return;
        }
        LocationAPI loc = newAurora.getContainingLocation();

        SectorEntityToken focus = newAurora;
        float angle = 45f, radius = newAurora.getRadius() + 450f, period = 40f;
        if (old != null) {
            if (old.getOrbitFocus() != null) {
                focus = old.getOrbitFocus();
                radius = Misc.getDistance(old.getLocation(), focus.getLocation());
                angle = Misc.getAngleInDegrees(focus.getLocation(), old.getLocation());
                if (old.getOrbit() != null && old.getOrbit().getOrbitalPeriod() > 0) period = old.getOrbit().getOrbitalPeriod();
            }
            if (!newGame) moveOldStorageToNewAurora(old);
            if (old.getMarket() != null) {
                Global.getSector().getEconomy().removeMarket(old.getMarket());
            }
            old.getContainingLocation().removeEntity(old);
            UAFSS_Util.log.info("UAFSS: removed UAF entity " + UAFSS_Ids.UAF_OLD_STATION);
        }
        // Keep it near New Aurora even if the UAF habitat orbited something else.
        if (focus != newAurora && Misc.getDistance(focus.getLocation(), newAurora.getLocation()) > 2000f) {
            focus = newAurora;
            radius = newAurora.getRadius() + 450f;
        }

        SectorEntityToken station = loc.addCustomEntity(UAFSS_Ids.HEM_FAYETTE, "Hem Fayette", "station_side06", Factions.NEUTRAL);
        station.setCircularOrbitPointingDown(focus, angle, radius, period);
        station.setCustomDescriptionId(UAFSS_Ids.HEM_FAYETTE);
        station.setInteractionImage("illustrations", "uafss_hf_unfinished");
        station.getMemoryWithoutUpdate().set("$uafss_hemFayette", true);
        station.setDiscoverable(false);
        station.setSensorProfile(null);   // no sensor profile: always shown on the map, like other stations
        UAFSS_Util.log.info("UAFSS: Hem Fayette created");
    }

    /** Existing save: anything the player kept in the old habitat goes to New Aurora's storage, not into the void. */
    private static void moveOldStorageToNewAurora(SectorEntityToken old) {
        if (old.getMarket() == null) return;
        CargoAPI oldCargo = Misc.getStorageCargo(old.getMarket());
        if (oldCargo == null) return;
        MarketAPI na = UAFSS_Util.newAurora();
        if (na == null || na.getSubmarket(Submarkets.SUBMARKET_STORAGE) == null) return;
        SubmarketAPI storage = na.getSubmarket(Submarkets.SUBMARKET_STORAGE);
        ((StoragePlugin) storage.getPlugin()).setPlayerPaidToUnlock(true);
        CargoAPI dest = storage.getCargo();
        dest.addAll(oldCargo);
        if (oldCargo.getMothballedShips() != null) {
            dest.initMothballedShips(Factions.PLAYER);
            for (FleetMemberAPI m : oldCargo.getMothballedShips().getMembersListCopy()) {
                if (UAFSS_Ids.UAF_SHUTTLE_NAME.equals(m.getShipName())) continue; // she is still Inari's
                dest.getMothballedShips().addFleetMember(m);
            }
        }
        UAFSS_Util.log.info("UAFSS: moved the old habitat's storage to New Aurora");
    }

    // ------------------------------------------------------------ reconstruction (file 12)

    /** Charter acquired: the vaults take cargo again (Phase 1). */
    public static void openVaults() {
        SectorEntityToken station = get();
        if (station == null || station.getMarket() != null) return;
        Misc.setAbandonedStationMarket(UAFSS_Ids.HEM_FAYETTE_MARKET, station);
        station.getMarket().setName("Hem Fayette");
    }

    public static CargoAPI vaultCargo() {
        SectorEntityToken station = get();
        if (station == null || station.getMarket() == null) return null;
        return Misc.getStorageCargo(station.getMarket());
    }

    /** Phase 2 complete: Hem Fayette becomes a player colony, size capped at 4, no claim penalty (starts at 4). */
    public static MarketAPI makeColony() {
        SectorEntityToken station = get();
        if (station == null) return null;
        CargoAPI kept = null;
        if (station.getMarket() != null) {
            kept = Misc.getStorageCargo(station.getMarket());
            if (station.getMarket().isInEconomy()) return station.getMarket();
        }
        MarketAPI market = Global.getFactory().createMarket(UAFSS_Ids.HEM_FAYETTE_MARKET + "_colony", "Hem Fayette", 2);
        market.setFactionId(Factions.PLAYER);
        market.setPrimaryEntity(station);
        market.setSurveyLevel(MarketAPI.SurveyLevel.FULL);
        market.setPlanetConditionMarketOnly(false);
        market.addCondition(Conditions.POPULATION_2);
        market.addCondition(UAFSS_Ids.COND_HEM_FAYETTE);
        market.addIndustry(Industries.POPULATION);
        market.addIndustry(Industries.SPACEPORT);
        market.addIndustry(Industries.WAYSTATION);
        market.addSubmarket(Submarkets.LOCAL_RESOURCES);
        market.addSubmarket(Submarkets.SUBMARKET_STORAGE);
        market.setPlayerOwned(true);
        market.setAdmin(Global.getSector().getPlayerPerson());
        market.getTariff().modifyFlat("default_tariff", market.getFaction().getTariffFraction());
        station.setMarket(market);
        station.setFaction(Factions.PLAYER);
        station.setInteractionImage("illustrations", "uafss_hf_completed");
        Global.getSector().getEconomy().addMarket(market, true);
        if (kept != null) {
            ((StoragePlugin) market.getSubmarket(Submarkets.SUBMARKET_STORAGE).getPlugin()).setPlayerPaidToUnlock(true);
            market.getSubmarket(Submarkets.SUBMARKET_STORAGE).getCargo().addAll(kept, true); // stored ships too
        }
        market.reapplyConditions();
        market.reapplyIndustries();
        return market;
    }
}
