package com.voidnur.client.modules;

import net.minecraft.client.Minecraft;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.InputEvent;

public class SpeedModule extends Module {
    private double speed = 0.3;

    public SpeedModule() {
        super("Speed", "Увеличивает скорость передвижения", 0x4B); // Клавиша K
    }

    @Override
    public void onEnable() {
        System.out.println("[Speed] Включён");
    }

    @Override
    public void onDisable() {
        if (Minecraft.getInstance().player != null) {
            Minecraft.getInstance().player.setSprinting(false);
        }
        System.out.println("[Speed] Выключен");
    }

    @Override
    public void onUpdate() {
        if (!isEnabled()) return;
        if (Minecraft.getInstance().player == null) return;

        // Увеличиваем скорость бега
        if (Minecraft.getInstance().player.isSprinting()) {
            double forward = Minecraft.getInstance().player.moveForward;
            double strafe = Minecraft.getInstance().player.moveStrafing;
            double yaw = Math.toRadians(Minecraft.getInstance().player.rotationYaw);

            if (forward != 0 || strafe != 0) {
                double motionX = (forward * Math.cos(yaw) + strafe * Math.sin(yaw)) * speed;
                double motionZ = (forward * Math.sin(yaw) - strafe * Math.cos(yaw)) * speed;

                Minecraft.getInstance().player.setMotion(motionX, Minecraft.getInstance().player.getMotion().y, motionZ);
            }
        }
    }
}
