package com.ozthe1st.sas.capability.attunment.serpent;


import net.minecraft.nbt.CompoundTag;

public class Enchanter {

    private boolean enchanter;

    public Enchanter() {
        this.enchanter = false;
    }

    // used by ManaProvider to set nbt mana value before logging out of world
    public boolean getEnchanter() {
        return this.enchanter;
    }

    // used by ManaProvider to load in nbt mana value after logging back into world
    public void setEnchanter(boolean newEnchanter) {
        this.enchanter = newEnchanter;
    }

    public void copyFromEnchanter(Enchanter source) {
        this.enchanter = source.enchanter;
    }

    public void saveNBTData(CompoundTag nbt) {
        nbt.putBoolean("enchanter", enchanter);
    }

    public void loadNBTData(CompoundTag nbt) {
        enchanter = nbt.getBoolean("enchanter");
    }
}
