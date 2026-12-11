package com.zubtuberezz.infinitepocket.storage;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class PageViewContainer extends SimpleContainer {

    private final Container storage;
    private int page = 0;

    public PageViewContainer(Container storage) {
        super(PlayerPocketContainer.PAGE_SIZE);
        this.storage = storage;
    }

    public void setPage(int page) {
        this.page = Math.max(0,
                Math.min(PlayerPocketContainer.MAX_PAGES - 1, page));
        setChanged();
    }

    public int getPage() {
        return page;
    }

    private int actualSlot(int slot) {
        return page * PlayerPocketContainer.PAGE_SIZE + slot;
    }

    @Override
    public ItemStack getItem(int slot) {
        return storage.getItem(actualSlot(slot));
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        storage.setItem(actualSlot(slot), stack);
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        return storage.removeItem(actualSlot(slot), amount);
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return storage.removeItemNoUpdate(actualSlot(slot));
    }

    @Override
    public boolean isEmpty() {
        for (int i = 0; i < PlayerPocketContainer.PAGE_SIZE; i++) {
            if (!getItem(i).isEmpty()) return false;
        }
        return true;
    }

    @Override
    public void setChanged() {
        storage.setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return storage.stillValid(player);
    }

    @Override
    public void startOpen(Player player) {
        storage.startOpen(player);
    }

    @Override
    public void stopOpen(Player player) {
        storage.stopOpen(player);
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return storage.canPlaceItem(actualSlot(slot), stack);
    }

    @Override
    public int getMaxStackSize() {
        return storage.getMaxStackSize();
    }

    @Override
    public void clearContent() {
        for (int i = 0; i < PlayerPocketContainer.PAGE_SIZE; i++) {
            setItem(i, ItemStack.EMPTY);
        }
    }
}
