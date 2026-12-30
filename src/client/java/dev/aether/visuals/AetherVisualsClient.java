package dev.aether.visuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.ParticlesMode;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class AetherVisualsClient implements ClientModInitializer {
    public static final String MOD_ID = "aether_visuals";
    public static AetherConfig CONFIG = AetherConfig.load();

    private static boolean wasRightShiftDown;
    private static boolean fullbrightApplied;
    private static boolean fpsSaverApplied;
    private static double previousGamma = 0.5D;
    private static ParticlesMode previousParticles = ParticlesMode.ALL;
    private static boolean previousEntityShadows = true;

    private static final int[] THEMES = {
            0xFF9B6BFF,
            0xFF58D6C8,
            0xFFFFB45E,
            0xFF6CA8FF,
            0xFFFF6E91,
            0xFFE2E6F0
    };

    @Override
    public void onInitializeClient() {
        CONFIG.theme = Math.floorMod(CONFIG.theme, THEMES.length);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            boolean rightShiftDown = GLFW.glfwGetKey(
                    client.getWindow().getHandle(),
                    GLFW.GLFW_KEY_RIGHT_SHIFT
            ) == GLFW.GLFW_PRESS;

            if (rightShiftDown && !wasRightShiftDown && client.currentScreen == null) {
                client.setScreen(new ClickGuiScreen());
            }
            wasRightShiftDown = rightShiftDown;

            applyOptions(client);
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (!CONFIG.hud || client.player == null || client.options.hudHidden) {
                return;
            }

            int accent = getAccentColor();
            drawContext.fill(8, 8, 126, 35, 0xB90A0D16);
            drawContext.fill(8, 8, 10, 35, accent);
            drawContext.drawText(client.textRenderer, Text.literal("AETHER"), 16, 12, accent, false);
            drawContext.drawText(
                    client.textRenderer,
                    Text.literal(client.getCurrentFps() + " FPS"),
                    16,
                    23,
                    0xFFE4E8F2,
                    false
            );
        });
    }

    private static void applyOptions(MinecraftClient client) {
        if (CONFIG.fullbright && !fullbrightApplied) {
            previousGamma = client.options.getGamma().getValue();
            client.options.getGamma().setValue(1.0D);
            fullbrightApplied = true;
        } else if (!CONFIG.fullbright && fullbrightApplied) {
            client.options.getGamma().setValue(previousGamma);
            fullbrightApplied = false;
        }

        if (CONFIG.fpsSaver && !fpsSaverApplied) {
            previousParticles = client.options.getParticles().getValue();
            previousEntityShadows = client.options.getEntityShadows().getValue();
            client.options.getParticles().setValue(ParticlesMode.MINIMAL);
            client.options.getEntityShadows().setValue(false);
            fpsSaverApplied = true;
        } else if (!CONFIG.fpsSaver && fpsSaverApplied) {
            client.options.getParticles().setValue(previousParticles);
            client.options.getEntityShadows().setValue(previousEntityShadows);
            fpsSaverApplied = false;
        }
    }

    public static int getAccentColor() {
        return THEMES[Math.floorMod(CONFIG.theme, THEMES.length)];
    }

    public static int getThemeCount() {
        return THEMES.length;
    }

    public static void saveConfig() {
        CONFIG.save();
    }
}
