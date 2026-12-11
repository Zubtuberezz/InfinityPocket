package com.zubtuberezz.infinitepocket.menu;

import com.zubtuberezz.infinitepocket.storage.PageViewContainer;
import com.zubtuberezz.infinitepocket.storage.PlayerPocketContainer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class InfinitePocketMenu extends AbstractContainerMenu {

    private final Container storage;
    private final PageViewContainer pageView;

    public InfinitePocketMenu(int id, Inventory playerInventory, Container storage) {
        super(ModMenus.INFINITE_POCKET.get(), id);

        checkContainerSize(
                storage,
                PlayerPocketContainer.PAGE_SIZE * PlayerPocketContainer.MAX_PAGES
        );

        this.storage = storage;
        this.pageView = new PageViewContainer(storage);

        // Double-chest storage: 6 rows × 9 columns
        for (int row = 0; row < 6; row++) {
            for (int column = 0; column < 9; column++) {
                addSlot(new Slot(
                        pageView,
                        column + row * 9,
                        8 + column * 18,
                        18 + row * 18
                ));
            }
        }

        // Player inventory
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                addSlot(new Slot(
                        playerInventory,
                        column + row * 9 + 9,
                        8 + column * 18,
                        140 + row * 18
                ));
            }
        }

        // Hotbar
        for (int column = 0; column < 9; column++) {
            addSlot(new Slot(
                    playerInventory,
                    column,
                    8 + column * 18,
                    198
            ));
        }

        storage.startOpen(playerInventory.player);
    }

    public int getPage() {
        return pageView.getPage();
    }

    @Override
    public boolean clickMenuButton(Player player, int buttonId) {
        if (buttonId == 0 && getPage() > 0) {
            pageView.setPage(getPage() - 1);
        } else if (buttonId == 1
                && getPage() < PlayerPocketContainer.MAX_PAGES - 1) {
            pageView.setPage(getPage() + 1);
        } else {
            return false;
        }

        broadcastChanges();
        return true;
    }

    @Override
    public boolean stillValid(Player player) {
        return storage.stillValid(player);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack empty = ItemStack.EMPTY;
        Slot slot = slots.get(index);

        if (!slot.hasItem()) {
            return empty;
        }

        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();

        if (index < PlayerPocketContainer.PAGE_SIZE) {
            if (!moveItemStackTo(stack, 54, slots.size(), true)) {
                return empty;
            }
        } else {
            if (!moveItemStackTo(
                    stack, 0, PlayerPocketContainer.PAGE_SIZE, false)) {
                return empty;
            }
        }

        if (stack.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }

        slot.onTake(player, stack);
        return original;
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        storage.stopOpen(player);
    }
}
