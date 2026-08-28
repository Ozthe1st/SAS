package com.ozthe1st.sas.event;

import com.ozthe1st.sas.SASMod;
import com.ozthe1st.sas.capability.mana.Mana;
import com.ozthe1st.sas.capability.mana.ManaProvider;
import com.ozthe1st.sas.capability.attunment.AttunmentProvider;
import com.ozthe1st.sas.capability.attunment.serpent.*;
import com.ozthe1st.sas.capability.mana.MaxManaProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SASMod.MOD_ID)
public class ModEvents {

    @SubscribeEvent
    public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof Player) {
            if (!event.getObject().getCapability(ManaProvider.MANA).isPresent()) {
                event.addCapability(new ResourceLocation(SASMod.MOD_ID, "properties_mana"), new ManaProvider());
            }
            if (!event.getObject().getCapability(MaxManaProvider.MAXMANA).isPresent()) {
                event.addCapability(new ResourceLocation(SASMod.MOD_ID, "properties_max_mana"), new MaxManaProvider());
            }
            if (!event.getObject().getCapability(AttunmentProvider.DIVINER).isPresent()) {
                event.addCapability(new ResourceLocation(SASMod.MOD_ID, "properties_diviner"), new AttunmentProvider());
            }
            if (!event.getObject().getCapability(AttunmentProvider.ELEMENTALIST).isPresent()) {
                event.addCapability(new ResourceLocation(SASMod.MOD_ID, "properties_elementalist"), new AttunmentProvider());
            }
            if (!event.getObject().getCapability(AttunmentProvider.ENCHANTER).isPresent()) {
                event.addCapability(new ResourceLocation(SASMod.MOD_ID, "properties_enchanter"), new AttunmentProvider());
            }
            if (!event.getObject().getCapability(AttunmentProvider.GUARDIAN).isPresent()) {
                event.addCapability(new ResourceLocation(SASMod.MOD_ID, "properties_guardian"), new AttunmentProvider());
            }
            if (!event.getObject().getCapability(AttunmentProvider.MENDER).isPresent()) {
                event.addCapability(new ResourceLocation(SASMod.MOD_ID, "properties_mender"), new AttunmentProvider());
            }
            if (!event.getObject().getCapability(AttunmentProvider.SHADOW).isPresent()) {
                event.addCapability(new ResourceLocation(SASMod.MOD_ID, "properties_shadow"), new AttunmentProvider());
            }
            if (!event.getObject().getCapability(AttunmentProvider.SHAPER).isPresent()) {
                event.addCapability(new ResourceLocation(SASMod.MOD_ID, "properties_shaper"), new AttunmentProvider());
            }
            if (!event.getObject().getCapability(AttunmentProvider.SUMMONER).isPresent()) {
                event.addCapability(new ResourceLocation(SASMod.MOD_ID, "properties_summoner"), new AttunmentProvider());
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerCloned(PlayerEvent.Clone event) {
        if(event.isWasDeath()) {
            event.getOriginal().reviveCaps();
            event.getOriginal().getCapability(MaxManaProvider.MAXMANA).ifPresent(oldStore -> {
                event.getEntity().getCapability(MaxManaProvider.MAXMANA).ifPresent(newStore -> {
                    newStore.copyFromMaxMana(oldStore);
                });
            });
            event.getOriginal().getCapability(ManaProvider.MANA).ifPresent(oldStore -> {
                event.getEntity().getCapability(ManaProvider.MANA).ifPresent(newStore -> {
                    newStore.copyFromMana(oldStore);
                });
            });
            event.getOriginal().getCapability(AttunmentProvider.DIVINER).ifPresent(oldStore -> {
                event.getOriginal().getCapability(AttunmentProvider.DIVINER).ifPresent(newStore -> {
                    newStore.copyFromDiviner(oldStore);
                });
            });
            event.getOriginal().getCapability(AttunmentProvider.ELEMENTALIST).ifPresent(oldStore -> {
                event.getOriginal().getCapability(AttunmentProvider.ELEMENTALIST).ifPresent(newStore -> {
                    newStore.copyFromElementalist(oldStore);
                });
            });
            event.getOriginal().getCapability(AttunmentProvider.ENCHANTER).ifPresent(oldStore -> {
                event.getOriginal().getCapability(AttunmentProvider.ENCHANTER).ifPresent(newStore -> {
                    newStore.copyFromEnchanter(oldStore);
                });
            });

            event.getOriginal().getCapability(AttunmentProvider.GUARDIAN).ifPresent(oldStore -> {
                event.getOriginal().getCapability(AttunmentProvider.GUARDIAN).ifPresent(newStore -> {
                    newStore.copyFromGuardian(oldStore);
                });
            });
            event.getOriginal().getCapability(AttunmentProvider.MENDER).ifPresent(oldStore -> {
                event.getOriginal().getCapability(AttunmentProvider.MENDER).ifPresent(newStore -> {
                    newStore.copyFromMender(oldStore);
                });
            });
            event.getOriginal().getCapability(AttunmentProvider.SHADOW).ifPresent(oldStore -> {
                event.getOriginal().getCapability(AttunmentProvider.SHADOW).ifPresent(newStore -> {
                    newStore.copyFromShadow(oldStore);
                });
            });
            event.getOriginal().getCapability(AttunmentProvider.SHAPER).ifPresent(oldStore -> {
                event.getOriginal().getCapability(AttunmentProvider.SHAPER).ifPresent(newStore -> {
                    newStore.copyFromShaper(oldStore);
                });
            });
                LazyOptional<Summoner> oldSummoner = event.getOriginal().getCapability(AttunmentProvider.SUMMONER);
            event.getOriginal().getCapability(AttunmentProvider.SUMMONER).ifPresent(oldStore -> {
                event.getEntity().getCapability(AttunmentProvider.SUMMONER).ifPresent(newStore -> {
                    newStore.copyFromSummoner(oldStore);
                });
            });
        }
    }

    @SubscribeEvent
    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event) {
        event.register(Mana.class);
        event.register(Diviner.class);
        event.register(Elementalist.class);
        event.register(Enchanter.class);
        event.register(Guardian.class);
        event.register(Mender.class);
        event.register(Shadow.class);
        event.register(Shaper.class);
        event.register(Summoner.class);
    }


    // regenerates players mana
    @SubscribeEvent
    public static void onPlayerTickOverworldMana(TickEvent.PlayerTickEvent event)  {

        Level pLevel = event.player.level();


        if(event.side == LogicalSide.SERVER) {
                event.player.getCapability(ManaProvider.MANA).ifPresent(mana -> {
                    event.player.getCapability(MaxManaProvider.MAXMANA).ifPresent(maxMana -> {

                        if (pLevel.dimension() == Level.OVERWORLD) {
                            if (mana.getMana() > 0 && event.player.getRandom().nextFloat() < 0.5f) {
                                mana.addMana(1);
                            }
                        }
                        if (pLevel.dimension() == Level.END) {
                            if (mana.getMana() > 0 && event.player.getRandom().nextFloat() < 1f) {
                                mana.subMana(1);
                            }
                        }
                        if (pLevel.dimension() == Level.NETHER) {
                            if (mana.getMana() > 0 && event.player.getRandom().nextFloat() < 1f) {
                                mana.addMana(1);
                            }
                        }
                    });
                });
        }
    }

}
