package ru.venusfree.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public final class VenusFreeScreen extends Screen {
    private static final int PANEL_WIDTH = 360;
    private static final int PANEL_HEIGHT = 250;
    private final List<ClientModule> modules = new ArrayList<>();

    public VenusFreeScreen() {
        super(Component.literal("VenusFree"));
        modules.add(new ClientModule("HUD", "Visual", false));
        modules.add(new ClientModule("Coordinates", "Visual", false));
        modules.add(new ClientModule("FPS Counter", "Visual", true));
        modules.add(new ClientModule("Fullbright", "Render", false));
        modules.add(new ClientModule("Sprint Toggle", "Movement", false));
    }

    @Override
    protected void init() {
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;
        int y = top + 54;

        for (int i = 0; i < modules.size(); i++) {
            ClientModule module = modules.get(i);
            int rowY = y + i * 32;
            addRenderableWidget(Button.builder(module.buttonText(), button -> {
                module.toggle();
                button.setMessage(module.buttonText());
            }).bounds(left + 22, rowY, PANEL_WIDTH - 44, 25).build());
        }

        addRenderableWidget(Button.builder(Component.literal("Close"), button -> onClose())
                .bounds(left + PANEL_WIDTH - 102, top + PANEL_HEIGHT - 36, 80, 24)
                .build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderTransparentBackground(graphics);
        int left = (this.width - PANEL_WIDTH) / 2;
        int top = (this.height - PANEL_HEIGHT) / 2;

        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xEE11111B);
        graphics.fill(left, top, left + PANEL_WIDTH, top + 3, 0xFF9B5CFF);
        graphics.drawString(this.font, "VENUSFREE", left + 22, top + 18, 0xFFFFFFFF, false);
        graphics.drawString(this.font, "1.21.11  |  CLIENT MENU", left + 22, top + 34, 0xFFB7A0D8, false);
        graphics.drawString(this.font, "Right Shift - open menu", left + 22, top + PANEL_HEIGHT - 25, 0xFF8F8F9F, false);
        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private static final class ClientModule {
        private final String name;
        private final String category;
        private boolean enabled;

        private ClientModule(String name, String category, boolean enabled) {
            this.name = name;
            this.category = category;
            this.enabled = enabled;
        }

        private void toggle() {
            enabled = !enabled;
        }

        private Component buttonText() {
            return Component.literal(name + "  |  " + category + "  |  " + (enabled ? "ON" : "OFF"));
        }
    }
}
