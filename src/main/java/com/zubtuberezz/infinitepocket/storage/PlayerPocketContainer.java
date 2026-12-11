package com.zubtuberezz.infinitepocket.storage;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class PlayerPocketContainer extends SimpleContainer {

    private static final String DATA_KEY = "InfinitePocketItems";
    public static final int PAGE_SIZE = 54;
    public static final int MAX_PAGES = 100;

    private final Player player;
    private boolean loading = false;

    public PlayerPocketContainer(Player player) {
        super(PAGE_SIZE * MAX_PAGES);
        this.player = player;
        loadItems();
    }

    private void loadItems() {
        loading = true;

        ListTag items = player.getPersistentData()
                .getList(DATA_KEY, Tag.TAG_COMPOUND);

        for (int i = 0; i < items.size(); i++) {
            CompoundTag itemTag = items.getCompound(i);
            int slot = itemTag.getInt("Slot");

            if (slot >= 0 && slot < getContainerSize()) {
                setItem(slot, ItemStack.of(itemTag));
            }
        }

        loading = false;
    }

    private void saveItems() {
        ListTag items = new ListTag();

        for (int slot = 0; slot < getContainerSize(); slot++) {
            ItemStack stack = getItem(slot);

            if (!stack.isEmpty()) {
                CompoundTag itemTag = stack.save(new CompoundTag());
                itemTag.putInt("Slot", slot);
                items.add(itemTag);
            }
        }

        player.getPersistentData().put(DATA_KEY, items);
    }

    @Override
    public void setChanged() {
        super.setChanged();

        if (!loading) {
            saveItems();
        }
    }
}
