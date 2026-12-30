package dev.aether.visuals;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class ClickGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 680;
    private static final int PANEL_HEIGHT = 510;

    private static final String[] TITLES = {
            "Fullbright",
            "FPS Saver",
            "Compact HUD",
            "Item Color Studio",
            "Free Camera",
            "Viewmodel & Hand Animations",
            "Auto Totem / Auto Pearl"
    };

    private static final String[] DESCRIPTIONS = {
            "Raises the in-game gamma and restores it when disabled.",
            "Reduces particles and turns off entity shadows.",
            "Displays a small Aether FPS widget in the corner.",
            "Per-item color profiles and custom visual layers.",
            "Detached camera with independent movement controls.",
            "Hand offsets, scale presets and animation profiles.",
            "Inventory automation for supported private / local modes."
    };

    public ClickGuiScreen() {
        super(Text.literal("Aether Visuals"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0xA6050810);

        int panelWidth = Math.min(PANEL_WIDTH, this.width - 24);
        int panelHeight = Math.min(PANEL_HEIGHT, this.height - 20);
        int x = (this.width - panelWidth) / 2;
        int y = (this.height - panelHeight) / 2;
        int accent = AetherVisualsClient.getAccentColor();

        context.fill(x, y, x + panelWidth, y + panelHeight, 0xF1111522);
        context.fill(x, y, x + panelWidth, y + 2, accent);
        context.fill(x + 1, y + 1, x + panelWidth - 1, y + 66, 0xFF171D2C);

        context.drawText(this.textRenderer, Text.literal("AETHER"), x + 24, y + 18, 0xFFF4F1FF, false);
        context.drawText(this.textRenderer, Text.literal("VISUALS  /  CLIENT SETTINGS"), x + 24, y + 35, 0xFF8F9AB0, false);
        context.drawText(this.textRenderer, Text.literal("1.21.11  •  BUILD 0.1.1"), x + panelWidth - 150, y + 25, 0xFF8792A8, false);

        for (int i = 0; i < TITLES.length; i++) {
            int rowY = y + 82 + i * 47;
            boolean active = isActive(i);
            boolean implemented = i < 3;
            boolean hovered = mouseX >= x + 18 && mouseX <= x + panelWidth - 18
                    && mouseY >= rowY && mouseY <= rowY + 40;

            context.fill(
                    x + 18,
                    rowY,
                    x + panelWidth - 18,
                    rowY + 40,
                    hovered ? 0xFF222B3E : 0xFF1B2232
            );
            context.fill(x + 18, rowY, x + 20, rowY + 40, implemented ? accent : 0xFF414B60);

            context.drawText(this.textRenderer, Text.literal(TITLES[i]), x + 30, rowY + 7, 0xFFF0F2F8, false);
            context.drawText(this.textRenderer, Text.literal(DESCRIPTIONS[i]), x + 30, rowY + 22, 0xFF8995AA, false);

            String status = implemented ? (active ? "ON" : "OFF") : "PLANNED";
            int statusColor = implemented ? (active ? accent : 0xFF9AA5B8) : 0xFF657187;
            int pillWidth = implemented ? 54 : 78;
            int pillX = x + panelWidth - pillWidth - 32;
            context.fill(pillX, rowY + 9, pillX + pillWidth, rowY + 31, 0xFF111725);
            int textWidth = this.textRenderer.getWidth(status);
            context.drawText(
                    this.textRenderer,
                    Text.literal(status),
                    pillX + (pillWidth - textWidth) / 2,
                    rowY + 16,
                    statusColor,
                    false
            );
        }

        int themeY = y + panelHeight - 69;
        context.drawText(this.textRenderer, Text.literal("ACCENT COLOR"), x + 24, themeY + 5, 0xFF8E9BB1, false);
        context.drawText(this.textRenderer, Text.literal("CLICK TO CYCLE"), x + 24, themeY + 19, 0xFF5F6C83, false);
        for (int i = 0; i < AetherVisualsClient.getThemeCount(); i++) {
            int swatchX = x + 176 + i * 36;
            int color = themeColor(i);
            context.fill(swatchX, themeY + 5, swatchX + 24, themeY + 29, color);
            if (i == AetherVisualsClient.CONFIG.theme) {
                context.fill(swatchX - 2, themeY + 3, swatchX + 26, themeY + 5, 0xFFFFFFFF);
                context.fill(swatchX - 2, themeY + 29, swatchX + 26, themeY + 31, 0xFFFFFFFF);
            }
        }

        context.fill(x + 18, y + panelHeight - 32, x + panelWidth - 18, y + panelHeight - 31, 0xFF2A3345);
        context.drawText(this.textRenderer, Text.literal("RIGHT SHIFT  •  OPEN / CLOSE"), x + 24, y + panelHeight - 22, 0xFF76839A, false);
        context.drawText(this.textRenderer, Text.literal("ESC  •  CLOSE"), x + panelWidth - 112, y + panelHeight - 22, 0xFF76839A, false);
    }

    private boolean isActive(int index) {
        return switch (index) {
            case 0 -> AetherVisualsClient.CONFIG.fullbright;
            case 1 -> AetherVisualsClient.CONFIG.fpsSaver;
            case 2 -> AetherVisualsClient.CONFIG.hud;
            default -> false;
        };
    }

    private int themeColor(int index) {
        int selected = AetherVisualsClient.CONFIG.theme;
        if (index == selected) {
            return AetherVisualsClient.getAccentColor();
        }
        return switch (index) {
            case 0 -> 0xFF9B6BFF;
            case 1 -> 0xFF58D6C8;
            case 2 -> 0xFFFFB45E;
            case 3 -> 0xFF6CA8FF;
            case 4 -> 0xFFFF6E91;
            default -> 0xFFE2E6F0;
        };
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            return super.mouseClicked(click, doubled);
        }

        double mouseX = click.x();
        double mouseY = click.y();
        int panelWidth = Math.min(PANEL_WIDTH, this.width - 24);
        int panelHeight = Math.min(PANEL_HEIGHT, this.height - 20);
        int x = (this.width - panelWidth) / 2;
        int y = (this.height - panelHeight) / 2;

        for (int i = 0; i < 3; i++) {
            int rowY = y + 82 + i * 47;
            if (mouseX >= x + 18 && mouseX <= x + panelWidth - 18
                    && mouseY >= rowY && mouseY <= rowY + 40) {
                switch (i) {
                    case 0 -> AetherVisualsClient.CONFIG.fullbright = !AetherVisualsClient.CONFIG.fullbright;
                    case 1 -> AetherVisualsClient.CONFIG.fpsSaver = !AetherVisualsClient.CONFIG.fpsSaver;
                    case 2 -> AetherVisualsClient.CONFIG.hud = !AetherVisualsClient.CONFIG.hud;
                    default -> {
                    }
                }
                AetherVisualsClient.saveConfig();
                return true;
            }
        }

        int themeY = y + panelHeight - 69;
        if (mouseY >= themeY && mouseY <= themeY + 34
                && mouseX >= x + 176 && mouseX <= x + 176 + AetherVisualsClient.getThemeCount() * 36) {
            AetherVisualsClient.CONFIG.theme = (AetherVisualsClient.CONFIG.theme + 1) % AetherVisualsClient.getThemeCount();
            AetherVisualsClient.saveConfig();
            return true;
        }

        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (input.key() == GLFW.GLFW_KEY_ESCAPE) {
            this.close();
            return true;
        }
        return super.keyPressed(input);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
