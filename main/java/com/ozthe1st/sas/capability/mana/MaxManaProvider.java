package com.ozthe1st.sas.capability.mana;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class MaxManaProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static Capability<Mana> MAXMANA = CapabilityManager.get(new CapabilityToken<Mana>() {});

    private Mana maxMana = null;
    private LazyOptional<Mana> optional = LazyOptional.of(this::createMaxMana);


    private Mana createMaxMana() {
        if(this.maxMana == null) {
            this.maxMana = new Mana();
        }

        return this.maxMana;
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == MAXMANA) {
            return optional.cast();
        }
        return LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag nbt = new CompoundTag();
        createMaxMana().saveNBTData(nbt);
        return nbt;
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        createMaxMana().loadNBTData(nbt);
    }
}
