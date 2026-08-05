package com.voidnur.client.modules;

import net.minecraft.client.Minecraft;

public class FlightModule extends Module {
    private float oldFlySpeed = 0.05f;

    public FlightModule() {
        super("Flight", "Позволяет летать в режиме выживания", 0x4C); // Клавиша L
    }

    @Override
    public void onEnable() {
        if (Minecraft.getInstance().player != null) {
            Minecraft.getInstance().player.abilities.allowFlying = true;
            Minecraft.getInstance().player.abilities.isFlying = true;
            oldFlySpeed = Minecraft.getInstance().player.abilities.getFlySpeed();
            Minecraft.getInstance().player.abilities.setFlySpeed(0.1f);
            System.out.println("[Flight] Включён");
        }
    }

    @Override
    public void onDisable() {
        if (Minecraft.getInstance().player != null) {
            Minecraft.getInstance().player.abilities.allowFlying = false;
            Minecraft.getInstance().player.abilities.isFlying = false;
            Minecraft.getInstance().player.abilities.setFlySpeed(oldFlySpeed);
            System.out.println("[Flight] Выключен");
        }
    }

    @Override
    public void onUpdate() {
        // Дополнительная логика, если нужна
    }
}
