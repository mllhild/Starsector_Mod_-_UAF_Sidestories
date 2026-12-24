package fleetconv;

import com.fs.starfarer.api.BaseModPlugin;

public class FleetConvModPlugin extends BaseModPlugin {

    @Override
    public void onGameLoad(boolean newGame) {
        FleetIntel.ensure();
    }
}
