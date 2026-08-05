package com.voidnur.client;

import com.voidnur.client.modules.ModuleManager;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod("voidnur")
public class VoidNur {
    public static final String MOD_ID = "voidnur";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    public static ModuleManager moduleManager;

    public VoidNur() {
        LOGGER.info("[VoidNur] Инициализация...");
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::clientSetup);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void setup(final FMLCommonSetupEvent event) {
        LOGGER.info("[VoidNur] Common setup...");
        moduleManager = new ModuleManager();
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        LOGGER.info("[VoidNur] Client setup...");
        // Здесь будет инициализация GUI и клиентских модулей
    }

    @SubscribeEvent
    public void onClientSetup(FMLClientSetupEvent event) {
        // Дополнительная инициализация, если нужна
    }
}
