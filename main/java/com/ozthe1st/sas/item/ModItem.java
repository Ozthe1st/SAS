package com.ozthe1st.sas.item;

import com.ozthe1st.sas.SASMod;
import com.ozthe1st.sas.item.custom.AttunementVial;
import com.ozthe1st.sas.item.custom.EnchantmentElixir;
import com.ozthe1st.sas.item.custom.ManaWatch;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItem {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SASMod.MOD_ID);

    public static final RegistryObject<Item> ATTUNEMENT_VIAL1 = ITEMS.register("attunment_vile1",
            () -> new AttunementVial(new Item.Properties()));
    public static final RegistryObject<Item> ATTUNEMENT_VIAL2 = ITEMS.register("attunment_vile2",
            () -> new AttunementVial(new Item.Properties()));
    public static final RegistryObject<Item> ATTUNEMENT_VIAL3 = ITEMS.register("attunment_vile3",
            () -> new AttunementVial(new Item.Properties()));
    public static final RegistryObject<Item> ATTUNEMENT_VIAL4 = ITEMS.register("attunment_vile4",
            () -> new AttunementVial(new Item.Properties()));
    public static final RegistryObject<Item> ATTUNEMENT_VIAL5 = ITEMS.register("attunment_vile5",
            () -> new AttunementVial(new Item.Properties()));
    public static final RegistryObject<Item> ATTUNEMENT_VIAL6 = ITEMS.register("attunment_vile6",
            () -> new AttunementVial(new Item.Properties()));
    public static final RegistryObject<Item> MANA_WATCH = ITEMS.register("mana_watch",
            () -> new ManaWatch(new Item.Properties()));
    public static final RegistryObject<Item> ENCHANTMENT_ELIXIR = ITEMS.register("enhansment_elixer",
            () -> new EnchantmentElixir(new Item.Properties()));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
