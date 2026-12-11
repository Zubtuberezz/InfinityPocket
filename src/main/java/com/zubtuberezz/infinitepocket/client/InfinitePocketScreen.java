package com.zubtuberezz.infinitepocket.client;

import com.zubtuberezz.infinitepocket.menu.InfinitePocketMenu;
import com.zubtuberezz.infinitepocket.storage.PlayerPocketContainer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class InfinitePocketScreen extends AbstractContainerScreen<InfinitePocketMenu> {

    private int displayedPage = 0;

    public InfinitePocketScreen(
            InfinitePocketMenu menu,
            Inventory inventory,
            Component title) {

        super(menu, inventory, title);
        imageWidth = 176;
        imageHeight = 222;
    }

    @Override
    protected void init() {
        super.init();

        displayedPage = menu.getPage();

        addRenderableWidget(Button.builder(
                Component.literal("<"),
                button -> {
                    if (displayedPage > 0) {
                        minecraft.gameMode.handleInventoryButtonClick(
                                menu.containerId, 0);
                        displayedPage--;
                    }
                }
        ).bounds(leftPos + 138, topPos + 2, 16, 14).build());

        addRenderableWidget(Button.builder(
                Component.literal(">"),
                button -> {
                    if (displayedPage < PlayerPocketContainer.MAX_PAGES - 1) {
                        minecraft.gameMode.handleInventoryButtonClick(
                                menu.containerId, 1);
                        displayedPage++;
                    }
                }
        ).bounds(leftPos + 158, topPos + 2, 16, 14).build());
    }

    @Override
    protected void renderBg(
            GuiGraphics graphics,
            float partialTick,
            int mouseX,
            int mouseY) {

        int left = leftPos;
        int top = topPos;

        graphics.fill(left, top, left + 176, top + 222, 0xFF101522);
        graphics.fill(left + 4, top + 14, left + 172, top + 130, 0xFF202C40);
        graphics.fill(left + 4, top + 134, left + 172, top + 220, 0xFF202C40);

        drawSlots(graphics, left, top, 18, 6);
        drawSlots(graphics, left, top, 140, 3);
        drawSlots(graphics, left, top, 198, 1);
    }

    private void drawSlots(
            GuiGraphics graphics,
            int left,
            int top,
            int startY,
            int rows) {

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < 9; column++) {
                int x = left + 8 + column * 18;
                int y = top + startY + row * 18;

                graphics.fill(x, y, x + 16, y + 16, 0xFF080D17);
                graphics.fill(x + 1, y + 1, x + 15, y + 15, 0xFF303D52);
            }
        }
    }

    @Override
    protected void renderLabels(
            GuiGraphics graphics,
            int mouseX,
            int mouseY) {

        graphics.drawString(font, title, 8, 4, 0xFF55E5FF, false);
        graphics.drawString(
                font,
                Component.literal("Page " + (displayedPage + 1) + "/"
                        + PlayerPocketContainer.MAX_PAGES),
                96, 4, 0xFFFFFFFF, false
        );
        graphics.drawString(
                font,
                Component.literal("Inventory"),
                8, 130, 0xFFFFFFFF, false
        );
    }

    @Override
    public void render(
            GuiGraphics graphics,
            int mouseX,
            int mouseY,
            float partialTick) {

        renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }
}
