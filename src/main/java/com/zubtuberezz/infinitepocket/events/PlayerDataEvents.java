package com.zubtuberezz.infinitepocket.events;

import com.zubtuberezz.infinitepocket.InfinitePocket;
import net.minecraft.nbt.Tag;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = InfinitePocket.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class PlayerDataEvents {

    private static final String POCKET_DATA = "InfinitePocketItems";

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        if (event.isWasDeath()) {
            var oldData = event.getOriginal().getPersistentData();
            var newData = event.getEntity().getPersistentData();

            if (oldData.contains(POCKET_DATA, Tag.TAG_LIST)) {
                newData.put(
                        POCKET_DATA,
                        oldData.getList(POCKET_DATA, Tag.TAG_COMPOUND).copy()
                );
            }
        }
    }
}
