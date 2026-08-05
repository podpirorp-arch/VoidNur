package com.voidnur.client.gui;

import com.voidnur.client.VoidNur;
import com.voidnur.client.modules.Module;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.util.text.StringTextComponent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.awt.Color;

@OnlyIn(Dist.CLIENT)
public class ClickGUI extends Screen {
    private int offsetX = 10;
    private int offsetY = 10;
    private int moduleHeight = 20;
    private int moduleWidth = 120;

    public ClickGUI() {
        super(new StringTextComponent("VoidNur - ClickGUI"));
    }

    @Override
    public void init() {
        super.init();
        int y = offsetY;

        // Создаём кнопки для каждого модуля
        for (Module module : VoidNur.moduleManager.getModules()) {
            Button button = new Button(
                    offsetX,
                    y,
                    moduleWidth,
                    moduleHeight,
                    new StringTextComponent(module.getName() + (module.isEnabled() ? " ✅" : " ❌")),
                    (btn) -> {
                        module.toggle();
                        // Обновляем текст кнопки после нажатия
                        btn.setMessage(new StringTextComponent(module.getName() + (module.isEnabled() ? " ✅" : " ❌")));
                    }
            );
            this.addButton(button);
            y += moduleHeight + 5;
        }
    }

    @Override
    public void render(com.mojang.blaze3d.matrix.MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        // Тёмный фон с прозрачностью
        this.fillGradient(matrixStack, 0, 0, this.width, this.height, new Color(10, 10, 10, 200).getRGB(), new Color(20, 20, 30, 200).getRGB());

        // Рисуем заголовок
        this.font.drawShadow(matrixStack, "VoidNur Client", offsetX, offsetY - 20, 0xE0C080);

        // Рисуем декоративную линию
        this.fill(matrixStack, offsetX, offsetY - 10, offsetX + moduleWidth, offsetY - 8, 0x8B3A1A);

        // Рисуем кнопки
        super.render(matrixStack, mouseX, mouseY, partialTicks);

        // Информация внизу экрана
        this.font.drawShadow(matrixStack, "Нажмите ESC для закрытия", 10, this.height - 20, 0x666666);
        this.font.drawShadow(matrixStack, "VoidNur v1.0.0", this.width - 100, this.height - 20, 0x666666);
    }

    @Override
    public boolean isPauseScreen() {
        return false; // Не ставим игру на паузу при открытии GUI
    }

    @Override
    public void onClose() {
        // Закрываем GUI
        super.onClose();
    }
}
