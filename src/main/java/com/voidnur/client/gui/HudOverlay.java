package com.voidnur.client.gui;

import com.voidnur.client.VoidNur;
import com.voidnur.client.modules.Module;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.awt.Color;
import java.util.List;

@Mod.EventBusSubscriber(modid = VoidNur.MOD_ID, value = Dist.CLIENT)
public class HudOverlay {

    @SubscribeEvent
    public static void onRenderOverlay(RenderGameOverlayEvent.Post event) {
        if (event.getType() != RenderGameOverlayEvent.ElementType.TEXT) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.world == null) return;

        List<Module> modules = VoidNur.moduleManager.getModules();
        int y = 10;

        // Заголовок HUD
        mc.fontRenderer.drawString(
            event.getMatrixStack(),
            "§7[§eVoidNur§7]",
            10,
            5,
            Color.WHITE.getRGB()
        );

        // Отображаем включённые модули
        for (Module module : modules) {
            if (module.isEnabled()) {
                String text = "§a§l" + module.getName();
                mc.fontRenderer.drawString(
                    event.getMatrixStack(),
                    text,
                    10,
                    y,
                    Color.WHITE.getRGB()
                );
                y += 12;
            }
        }
    }
}
