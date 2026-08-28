package com.ozthe1st.sas;

import com.mojang.logging.LogUtils;
import com.ozthe1st.sas.item.ModItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(SASMod.MOD_ID)
public class SASMod
{
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "sasmod";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();



    public SASMod(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();

        ModItem.register(modEventBus);

        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        // Some common setup code

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {
        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItem.ATTUNEMENT_VIAL1);
            event.accept(ModItem.ATTUNEMENT_VIAL2);
            event.accept(ModItem.ATTUNEMENT_VIAL3);
            event.accept(ModItem.ATTUNEMENT_VIAL4);
            event.accept(ModItem.ATTUNEMENT_VIAL5);
            event.accept(ModItem.ATTUNEMENT_VIAL6);
            event.accept(ModItem.MANA_WATCH);
            event.accept(ModItem.ENCHANTMENT_ELIXIR);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {

    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {

    }
}
