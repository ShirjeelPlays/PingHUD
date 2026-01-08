package com.example.pinghud;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class PingHudScreen extends Screen {

    public PingHudScreen() {
        super(Text.literal("Ping HUD Settings"));
    }

    @Override
    protected void init() {
        int y = height / 4;

        addDrawableChild(ButtonWidget.builder(
                Text.literal("HUD: " + (PingHudConfig.hudEnabled ? "ON" : "OFF")),
                b -> {
                    PingHudConfig.hudEnabled = !PingHudConfig.hudEnabled;
                    b.setMessage(Text.literal("HUD: " + (PingHudConfig.hudEnabled ? "ON" : "OFF")));
                }
        ).position(width / 2 - 100, y).size(200, 20).build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Dynamic Color: " + (PingHudConfig.dynamicColor ? "ON" : "OFF")),
                b -> {
                    PingHudConfig.dynamicColor = !PingHudConfig.dynamicColor;
                    b.setMessage(Text.literal("Dynamic Color: " + (PingHudConfig.dynamicColor ? "ON" : "OFF")));
                }
        ).position(width / 2 - 100, y + 25).size(200, 20).build());

       addDrawableChild(ButtonWidget.builder(
        Text.literal("Style: " + (PingHudConfig.brackets ? "Brackets [88]" : "Text 88")),
        b -> {
            PingHudConfig.brackets = !PingHudConfig.brackets;
            b.setMessage(Text.literal(
                    "Style: " + (PingHudConfig.brackets ? "Brackets [88]" : "Text 88")
            ));
        }
).position(width / 2 - 100, y + 50).size(200, 20).build());


        addDrawableChild(ButtonWidget.builder(
                Text.literal("Done"),
                b -> close()
        ).position(width / 2 - 100, y + 90).size(200, 20).build());
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
