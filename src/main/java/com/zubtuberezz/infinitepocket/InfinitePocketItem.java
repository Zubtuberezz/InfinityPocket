package com.zubtuberezz.infinitepocket;

import com.zubtuberezz.infinitepocket.menu.InfinitePocketMenu;
import com.zubtuberezz.infinitepocket.storage.PlayerPocketContainer;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkHooks;

public class InfinitePocketItem extends Item {

    public InfinitePocketItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(
            Level level, Player player, InteractionHand hand) {

        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            PlayerPocketContainer pocket =
                    new PlayerPocketContainer(serverPlayer);

            NetworkHooks.openScreen(
                    serverPlayer,
                    new SimpleMenuProvider(
                            (id, inventory, p) ->
                                    new InfinitePocketMenu(id, inventory, pocket),
                            Component.literal("Infinite Pocket")
                    )
            );
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
