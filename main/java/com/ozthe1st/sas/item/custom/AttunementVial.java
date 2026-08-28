package com.ozthe1st.sas.item.custom;


import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.*;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;

public class AttunementVial extends Item {

    public AttunementVial(Item.Properties pProperties) {
        super(pProperties);
    }


    /**
     * Called as the item is being used by an entity.
     */
    @Override
    public void onUseTick(Level pLevel, LivingEntity pLivingEntity, ItemStack pStack, int pRemainingUseDuration) {
        // Summon particle while in use
        System.out.println("Reached #onUseTick!");
        if (pLevel.isClientSide()) {
            System.out.println("Reached #isClientSide!!");
            // ((ServerLevel) pLevel).sendParticles(new ItemParticleOption(
            //        ParticleTypes.ITEM, pLivingEntity.getItemInHand(InteractionHand.MAIN_HAND)),
            //        pLivingEntity.getX(), pLivingEntity.getY(), pLivingEntity.getZ(),
            //        10, 0, 0,0, 0.2);
            // ((ServerLevel) pLevel).sendParticles(new BlockParticleOption(
            //        ParticleTypes.BLOCK, Blocks.DIORITE.defaultBlockState()),
            //                pLivingEntity.getX(), pLivingEntity.getY(), pLivingEntity.getZ(),
            //               10, 0, 0,0, 0.2);
            for (int i = 0; i < 5; i++) {
                pLevel.addParticle(
                        ParticleTypes.PORTAL, pLivingEntity.getX(),
                        pLivingEntity.getY() + pLevel.random.nextDouble() * 1.5D,
                        pLivingEntity.getZ(), pLevel.random.nextGaussian(), 0.0D, pLevel.random.nextGaussian());

            }
        }
    }

    /**
     * Called when the player finishes using this Item (E.g. finishes eating.). Not called when the player stops using
     * the Item before the action is complete.
     */
    public ItemStack finishUsingItem(ItemStack pStack, Level pLevel, LivingEntity pEntityLiving) {
        super.finishUsingItem(pStack, pLevel, pEntityLiving);

        System.out.println("Starting #finishUsingItem in AttunementVial!");

        // The BlockPos of where the player is
        BlockPos playerLocation = pEntityLiving.getOnPos();

        // Where the player will end up teleporting to
        BlockPos teleportDestination = new BlockPos(playerLocation.getX(), playerLocation.getY() + 10, playerLocation.getZ());

        Player player = (Player)pEntityLiving;
        if (pEntityLiving instanceof ServerPlayer serverplayer) {
            CriteriaTriggers.CONSUME_ITEM.trigger(serverplayer, pStack);
            serverplayer.awardStat(Stats.ITEM_USED.get(this));

            if (player.level() instanceof ServerLevel) {
                // Only allows attuning to start in the Overworld
                if (pLevel.dimension() == Level.OVERWORLD) {
                    System.out.println("Teleporting attuning player at " + (Object)teleportDestination);
                    ResourceKey<Level> resourcekey = player.level().dimension() == Level.END ? Level.OVERWORLD : Level.END;


                    ServerLevel serverlevel = ((ServerLevel)pLevel).getServer().getLevel(resourcekey);
                        if (serverlevel == null) {
                            return pStack;
                        }

                        player.changeDimension(serverlevel);


                    pEntityLiving.teleportToWithTicket((double)teleportDestination.getX(1), (double)teleportDestination.getY(1) + 70, (double)teleportDestination.getZ(1));
                }
            }
        }

        if (!pLevel.isClientSide) {
            pEntityLiving.removeEffect(MobEffects.POISON);
        }

        if (pStack.isEmpty()) {
            return new ItemStack(Items.GLASS_BOTTLE);
        } else {
            if (pEntityLiving instanceof Player && !((Player)pEntityLiving).getAbilities().instabuild) {
                ItemStack itemstack = new ItemStack(Items.GLASS_BOTTLE);
                if (!player.getInventory().add(itemstack)) {
                    player.drop(itemstack, false);
                }
            }

            return pStack;
        }
    }

    public int getUseDuration(ItemStack pStack) {
        return 100;
    }

    /**
     * Returns the action that specifies what animation to play when the item is being used.
     */
    public UseAnim getUseAnimation(ItemStack pStack) {
        return UseAnim.DRINK;
    }

    public SoundEvent getDrinkingSound() {
        return SoundEvents.WANDERING_TRADER_DRINK_MILK;
    }

    public SoundEvent getEatingSound() {
        return SoundEvents.WANDERING_TRADER_DRINK_POTION;
    }

    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pHand) {

        return ItemUtils.startUsingInstantly(pLevel, pPlayer, pHand);
    }
}
