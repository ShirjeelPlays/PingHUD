package com.example.pinghud;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.util.Formatting;

public class PingHudRenderer {

    public static void register() {
        HudRenderCallback.EVENT.register((drawContext, tickDelta) -> {

            if (!PingHudConfig.hudEnabled) return;

            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null || client.getNetworkHandler() == null) return;

            PlayerListEntry entry =
                    client.getNetworkHandler().getPlayerListEntry(client.player.getUuid());

            if (entry == null) return;

            int ping = entry.getLatency();

            Formatting color = Formatting.WHITE;
            if (PingHudConfig.dynamicColor) {
                if (ping < 80) color = Formatting.GREEN;
                else if (ping <= 150) color = Formatting.YELLOW;
                else color = Formatting.RED;
            }

            String text = PingHudConfig.brackets
                    ? "[" + ping + "]"
                    : String.valueOf(ping);

            int x = 6;
            int y = 6;

            int screenWidth = client.getWindow().getScaledWidth();
            int screenHeight = client.getWindow().getScaledHeight();
            int textWidth = client.textRenderer.getWidth(text);

            switch (PingHudConfig.position) {
                case TOP_RIGHT -> {
                    x = screenWidth - textWidth - 6;
                    y = 6;
                }
                case BOTTOM_LEFT -> {
                    x = 6;
                    y = screenHeight - 14;
                }
                case BOTTOM_RIGHT -> {
                    x = screenWidth - textWidth - 6;
                    y = screenHeight - 14;
                }
                case MIDDLE_LEFT -> {
                    x = 6;
                    y = screenHeight / 2;
                }
                case MIDDLE_RIGHT -> {
                    x = screenWidth - textWidth - 6;
                    y = screenHeight / 2;
                }
            }

            drawContext.drawText(
                    client.textRenderer,
                    color + text,
                    x,
                    y,
                    0xFFFFFF,
                    true
            );
        });
    }
}
