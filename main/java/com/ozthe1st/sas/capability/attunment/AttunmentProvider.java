package com.ozthe1st.sas.capability.attunment;

import com.ozthe1st.sas.capability.attunment.serpent.*;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class AttunmentProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static Capability<Diviner> DIVINER = CapabilityManager.get(new CapabilityToken<Diviner>() {});
    public static Capability<Elementalist> ELEMENTALIST = CapabilityManager.get(new CapabilityToken<Elementalist>() {});
    public static Capability<Enchanter> ENCHANTER = CapabilityManager.get(new CapabilityToken<Enchanter>() {});
    public static Capability<Guardian> GUARDIAN = CapabilityManager.get(new CapabilityToken<Guardian>() {});
    public static Capability<Mender> MENDER = CapabilityManager.get(new CapabilityToken<Mender>() {});
    public static Capability<Shadow> SHADOW = CapabilityManager.get(new CapabilityToken<Shadow>() {});
    public static Capability<Shaper> SHAPER = CapabilityManager.get(new CapabilityToken<Shaper>() {});
    public static Capability<Summoner> SUMMONER = CapabilityManager.get(new CapabilityToken<Summoner>() {});

    private Diviner diviner = null;
    private Elementalist elemantalist = null;
    private Enchanter enchanter = null;
    private Guardian guardian = null;
    private Mender mender = null;
    private Shadow shadow = null;
    private Shaper shaper = null;
    private Summoner summoner;

    private final LazyOptional<Diviner> optional_diviner = LazyOptional.of(this::createDiviner);
    private final LazyOptional<Elementalist> optional_elementalist = LazyOptional.of(this::createElementalist);
    private final LazyOptional<Enchanter> optional_enchanter = LazyOptional.of(this::createEnchanter);
    private final LazyOptional<Guardian> optional_guardian = LazyOptional.of(this::createGuardian);
    private final LazyOptional<Mender> optional_mender = LazyOptional.of(this::createMender);
    private final LazyOptional<Shadow> optional_shadow = LazyOptional.of(this::createShadow);
    private final LazyOptional<Shaper> optional_shaper = LazyOptional.of(this::createShaper);
    private final LazyOptional<Summoner> optional_summoner = LazyOptional.of(this::createSummoner);


    private Diviner createDiviner() {
        if (this.diviner == null) {
            this.diviner = new Diviner();
        }
        return this.diviner;
    }
    private Elementalist createElementalist() {
        if (this.elemantalist == null) {
            this.elemantalist = new Elementalist();
        }
        return this.elemantalist;
    }
    private Enchanter createEnchanter() {
        if (this.enchanter == null) {
            this.enchanter = new Enchanter();
        }
        return this.enchanter;
    }
    private Guardian createGuardian() {
        if (this.guardian == null) {
            this.guardian = new Guardian();
        }
        return this.guardian;
    }
    private Mender createMender() {
        if (this.mender == null) {
            this.mender = new Mender();
        }
        return this.mender;
    }
    private Shadow createShadow() {
        if (this.shadow == null) {
            this.shadow = new Shadow();
        }
        return this.shadow;
    }
    private Shaper createShaper() {
        if (this.shaper == null) {
            this.shaper = new Shaper();
        }
        return this.shaper;
    }
    private Summoner createSummoner() {
        System.out.println("Kal: called #createSummoner");

        if (this.summoner == null) {
            System.out.println("Kal: this.summoner is null");
            this.summoner = new Summoner();
        }

        return this.summoner;
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> capability, @Nullable Direction direction) {
        System.out.println("Kal: Reached #getCapability");

        if (capability == DIVINER) {
            return optional_diviner.cast();
        }
        if (capability == ELEMENTALIST) {
            return optional_elementalist.cast();
        }
        if (capability == ENCHANTER) {
            return optional_enchanter.cast();
        }
        if (capability == GUARDIAN) {
            return optional_guardian.cast();
        }
        if (capability == MENDER) {
            return optional_mender.cast();
        }
        if (capability == SHADOW) {
            return optional_shadow.cast();
        }
        if (capability == SHAPER) {
            return optional_shaper.cast();
        }
        System.out.println("Kal: Reached Summoner check in #getCapability");
        if (capability == SUMMONER) {
            System.out.println("Kal: Capability equals SUMMONER");
            return optional_summoner.cast();
        }
        return LazyOptional.empty();
    }
    @Override
    public CompoundTag serializeNBT() {
        CompoundTag nbt = new CompoundTag();
            nbt.putBoolean("diviner", createDiviner().getDiviner());
            nbt.putBoolean("elementalist", createElementalist().getElementalist());
            nbt.putBoolean("enchanter", createEnchanter().getEnchanter());
            nbt.putBoolean("guardian", createGuardian().getGuardian());
            nbt.putBoolean("mender", createMender().getMender());
            nbt.putBoolean("shadow", createShadow().getShadow());
            nbt.putBoolean("shaper", createShaper().getShaper());
            nbt.putBoolean("summoner", createSummoner().getSummoner());
            createDiviner().saveNBTData(nbt);
            createElementalist().saveNBTData(nbt);
            createEnchanter().saveNBTData(nbt);
            createGuardian().saveNBTData(nbt);
            createMender().saveNBTData(nbt);
            createShadow().saveNBTData(nbt);
            createShaper().saveNBTData(nbt);
            createSummoner().saveNBTData(nbt);
            return nbt;
        }

        @Override
        public void deserializeNBT (CompoundTag nbt){
            boolean loadedDiviner = nbt.getBoolean("diviner");
            boolean loadedElementalist = nbt.getBoolean("elementalist");
            boolean loadedEnchanter = nbt.getBoolean("enchanter");
            boolean loadedGuardian = nbt.getBoolean("guardian");
            boolean loadedMender = nbt.getBoolean("mender");
            boolean loadedShadow = nbt.getBoolean("shadow");
            boolean loadedShaper = nbt.getBoolean("shaper");
            boolean loadedSummoner = nbt.getBoolean("summoner");
            createDiviner().setDiviner(loadedDiviner);
            createElementalist().setElementalist(loadedElementalist);
            createEnchanter().setEnchanter(loadedEnchanter);
            createGuardian().setGuardian(loadedGuardian);
            createMender().setMender(loadedMender);
            createShadow().setShadow(loadedShadow);
            createShaper().setShaper(loadedShaper);
            createSummoner().setSummoner(loadedSummoner);

            createDiviner().loadNBTData(nbt);
            createElementalist().loadNBTData(nbt);
            createEnchanter().loadNBTData(nbt);
            createGuardian().loadNBTData(nbt);
            createMender().loadNBTData(nbt);
            createShadow().loadNBTData(nbt);
            createShaper().loadNBTData(nbt);
            createSummoner().loadNBTData(nbt);
        }


}
