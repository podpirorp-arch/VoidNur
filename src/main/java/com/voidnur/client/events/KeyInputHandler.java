package com.voidnur.client.events;

import com.voidnur.client.VoidNur;
import com.voidnur.client.modules.Module;
import com.voidnur.client.modules.ModuleManager;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = VoidNur.MOD_ID, value = Dist.CLIENT)
public class KeyInputHandler {

    @SubscribeEvent
    public static void onKeyInput(InputEvent.KeyInputEvent event) {
        // Проверяем, что нажатие произошло в игре (не в GUI чата или меню)
        // В реальном проекте здесь нужна более сложная проверка,
        // но для старта сойдёт
        int keyCode = event.getKey();
        if (keyCode == -1) return; // -1 значит, что клавиша не была нажата

        ModuleManager moduleManager = VoidNur.moduleManager;
        if (moduleManager == null) return;

        // Ищем модуль, который использует эту клавишу
        for (Module module : moduleManager.getModules()) {
            if (module.getKey() == keyCode) {
                module.toggle();
                // Здесь можно добавить вывод сообщения в чат или GUI
                System.out.println("[VoidNur] Модуль " + module.getName() + " переключён на " + module.isEnabled());
            }
        }
    }
}
