package com.zubtuberezz.infinitepocket;

import com.zubtuberezz.infinitepocket.menu.ModMenus;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(InfinitePocket.MOD_ID)
public class InfinitePocket {

    public static final String MOD_ID = "infinitepocket";

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);

    public static final RegistryObject<Item> INFINITE_POCKET =
            ITEMS.register("infinite_pocket",
                    () -> new InfinitePocketItem(new Item.Properties().stacksTo(1)));

    public InfinitePocket() {
        IEventBus modEventBus =
                FMLJavaModLoadingContext.get().getModEventBus();

        ITEMS.register(modEventBus);
        ModMenus.MENUS.register(modEventBus);

        modEventBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(INFINITE_POCKET);
        }
    }
}
