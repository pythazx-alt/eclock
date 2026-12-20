package com.enderlock;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableTextContent;

public class EnderLockClient implements ClientModInitializer {
    public static boolean locked = true;

    public static boolean isEnderChest(Screen screen) {
        if (!(screen instanceof GenericContainerScreen)) return false;
        Text title = screen.getTitle();
        if (title.getContent() instanceof TranslatableTextContent t
                && t.getKey().equals("container.enderchest")) return true;
        return title.getString().toLowerCase().contains("ender chest");
    }

    private static Text label() {
        return Text.literal(locked ? "Ender Chest: LOCKED" : "Ender Chest: UNLOCKED");
    }

    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (!isEnderChest(screen)) return;
            int rows = ((GenericContainerScreen) screen).getScreenHandler().getRows();
            int bgW = 176;
            int bgH = 114 + rows * 18;
            int x = (width - bgW) / 2;
            int y = Math.max(2, (height - bgH) / 2 - 24);
            ButtonWidget button = ButtonWidget.builder(label(), b -> {
                locked = !locked;
                b.setMessage(label());
            }).dimensions(x, y, 120, 20).build();
            Screens.getButtons(screen).add(button);
        });
    }
}
