package com.voidnur.client.modules;

import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class FullBrightModule extends Module {
    private float oldGamma = 0.0f;

    public FullBrightModule() {
        super("FullBright", "Увеличивает яркость до максимума", 0x47); // Клавиша G
    }

    @Override
    public void onEnable() {
        oldGamma = Minecraft.getInstance().gameSettings.gamma;
        Minecraft.getInstance().gameSettings.gamma = 100.0f;
        System.out.println("[FullBright] Включён");
    }

    @Override
    public void onDisable() {
        Minecraft.getInstance().gameSettings.gamma = oldGamma;
        System.out.println("[FullBright] Выключен");
    }

    @Override
    public void onUpdate() {
        // Ничего не делаем, так как гамма меняется только при включении/выключении
    }

    @SubscribeEvent
    public void onGammaUpdate(EntityViewRenderEvent event) {
        // Этот метод вызывается при рендеринге, но нам не нужен
        // Оставлен для демонстрации
    }
}
