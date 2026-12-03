package com.example.centerimage;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public class CenterImageClient implements ClientModInitializer {
    private static final Identifier IMAGE =
            Identifier.fromNamespaceAndPath(
                    "centerimage",
                    "textures/gui/c1.png"
            );

    // Size to display the image on screen
    private static final int DRAW_WIDTH = 96;
    private static final int DRAW_HEIGHT = 96;

    @Override
    public void onInitializeClient() {
        HudElementRegistry.attachElementAfter(
                VanillaHudElements.CROSSHAIR,
                Identifier.fromNamespaceAndPath("centerimage", "image_overlay"),
                (graphics, tickCounter) -> drawImage(graphics)
        );
    }

    private static void drawImage(GuiGraphics graphics) {
        int x = (graphics.guiWidth() - DRAW_WIDTH) / 2;
        int y = (graphics.guiHeight() - DRAW_HEIGHT) / 2;

        graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                IMAGE,
                x, y,
                0, 0,
                DRAW_WIDTH, DRAW_HEIGHT,
                256, 256
        );
    }
}
