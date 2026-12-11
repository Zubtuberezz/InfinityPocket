package com.zubtuberezz.infinitepocket.menu;

import com.zubtuberezz.infinitepocket.InfinitePocket;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModMenus {

    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, InfinitePocket.MOD_ID);

    public static final RegistryObject<MenuType<InfinitePocketMenu>> INFINITE_POCKET =
            MENUS.register("infinite_pocket",
                    () -> IForgeMenuType.create((id, inventory, data) ->
                            new InfinitePocketMenu(id, inventory, new SimpleContainer(5400))));
}
