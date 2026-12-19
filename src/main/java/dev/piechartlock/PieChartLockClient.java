package dev.piechartlock;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PieChartLockClient implements ClientModInitializer {
    public static final String MOD_ID = "piechartlock";
    private static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("Pie Chart Lock loaded. Number keys 1-5 are disabled inside tick.entities and tick.blockEntities.");
    }
}
