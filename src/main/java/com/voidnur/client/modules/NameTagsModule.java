package com.voidnur.client.modules;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.PlayerRenderer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class NameTagsModule extends Module {
    private boolean oldShowNames = true;

    public NameTagsModule() {
        super("NameTags", "Показывает имена игроков даже через стены", 0x4E); // Клавиша N
    }

    @Override
    public void onEnable() {
        oldShowNames = Minecraft.getInstance().gameSettings.showPlayerNames;
        Minecraft.getInstance().gameSettings.showPlayerNames = true;
        System.out.println("[NameTags] Включён");
    }

    @Override
    public void onDisable() {
        Minecraft.getInstance().gameSettings.showPlayerNames = oldShowNames;
        System.out.println("[NameTags] Выключен");
    }

    @Override
    public void onUpdate() {
        // Дополнительная логика
    }
}
