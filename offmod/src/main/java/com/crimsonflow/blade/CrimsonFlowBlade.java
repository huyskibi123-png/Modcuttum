package com.crimsonflow.blade;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
public class CrimsonFlowBlade implements ClientModInitializer {
    public static final String MOD_ID = "crimsonflowblade";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    @Override
    public void onInitializeClient() {
        ModuleManager.init();
        LOGGER.info("CrimsonFlowBlade loaded");
    }
}
