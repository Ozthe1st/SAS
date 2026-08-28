package com.ozthe1st.sas.item.custom;

import com.ozthe1st.sas.capability.attunment.AttunmentProvider;
import com.ozthe1st.sas.capability.mana.ManaProvider;
import com.ozthe1st.sas.capability.mana.MaxManaProvider;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ManaWatch extends Item {

    public ManaWatch(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player player, InteractionHand pUsedHand) {
        if (!pLevel.isClientSide){
            player.getCapability(AttunmentProvider.DIVINER).ifPresent(diviner -> {
                player.getCapability(AttunmentProvider.ELEMENTALIST).ifPresent(elementalist -> {
                    player.getCapability(AttunmentProvider.ENCHANTER).ifPresent(enchanter -> {
                    player.getCapability(AttunmentProvider.GUARDIAN).ifPresent(guardian ->
                    player.getCapability(AttunmentProvider.MENDER).ifPresent(mender -> {
                    player.getCapability(AttunmentProvider.SHADOW).ifPresent(shadow -> {
                    player.getCapability(AttunmentProvider.SHAPER).ifPresent(shaper -> {
                    player.getCapability(AttunmentProvider.SUMMONER).ifPresent(summoner -> {
                    player.getCapability(ManaProvider.MANA).ifPresent(mana -> {
                    player.getCapability(MaxManaProvider.MAXMANA).ifPresent(maxMana -> {
                            player.sendSystemMessage(Component.literal("Diviner " + diviner.getDiviner())
                                    .withStyle(ChatFormatting.BOLD));
                            player.sendSystemMessage(Component.literal("Elementalist " + elementalist.getElementalist())
                                    .withStyle(ChatFormatting.BOLD));
                            player.sendSystemMessage(Component.literal("Enchanter " + enchanter.getEnchanter())
                                    .withStyle(ChatFormatting.BOLD));
                            player.sendSystemMessage(Component.literal("Guardian " + guardian.getGuardian())
                                    .withStyle(ChatFormatting.BOLD));
                            player.sendSystemMessage(Component.literal("Mender " + mender.getMender())
                                    .withStyle(ChatFormatting.BOLD));
                            player.sendSystemMessage(Component.literal("Shadow " + shadow.getShadow())
                                    .withStyle(ChatFormatting.BOLD));
                            player.sendSystemMessage(Component.literal("Shaper " + shaper.getShaper())
                                    .withStyle(ChatFormatting.BOLD));
                            player.sendSystemMessage(Component.literal("Summoner " + summoner.getSummoner())
                                    .withStyle(ChatFormatting.BOLD));
                        player.sendSystemMessage(Component.literal("Mana: " + mana.getMana() +"/"+ maxMana.getMaxMana())
                                .withStyle(ChatFormatting.BOLD));
                    });
                    });
                    });
                    });
                    });
                    }));
                    });
                });
            });
        }
        return super.use(pLevel, player, pUsedHand);
    }
}
