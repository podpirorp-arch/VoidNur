package com.voidnur.client.modules;

import net.minecraft.client.Minecraft;
import net.minecraft.network.play.client.CPlayerPacket;

public class NoFallModule extends Module {
    public NoFallModule() {
        super("NoFall", "Отключает урон от падения", 0x46); // Клавиша F
    }

    @Override
    public void onEnable() {
        System.out.println("[NoFall] Включён");
    }

    @Override
    public void onDisable() {
        System.out.println("[NoFall] Выключен");
    }

    @Override
    public void onUpdate() {
        if (!isEnabled()) return;
        if (Minecraft.getInstance().player == null) return;

        // Если игрок падает, отменяем урон
        if (Minecraft.getInstance().player.fallDistance > 3.0f) {
            Minecraft.getInstance().player.sendMessage(
                new net.minecraft.util.text.StringTextComponent("§a[NoFall] Сброс урона от падения!"),
                Minecraft.getInstance().player.getUniqueID()
            );
            // Сброс урона от падения
            Minecraft.getInstance().player.fallDistance = 0.0f;
        }
    }
}
