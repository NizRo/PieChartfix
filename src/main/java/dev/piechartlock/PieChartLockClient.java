package dev.piechartlock;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PieChartLockClient implements ClientModInitializer {
    public static final String MOD_ID = "piechartlock";
    private static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("Pie Chart Lock loaded. Profiler navigation is locked at tick.blockEntities and tick.entities.");
    }
}
