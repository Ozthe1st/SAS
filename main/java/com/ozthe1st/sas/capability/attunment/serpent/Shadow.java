package com.ozthe1st.sas.capability.attunment.serpent;


import net.minecraft.nbt.CompoundTag;

public class Shadow {

    private boolean shadow;

    public Shadow() {
        this.shadow = false;
    }

    // used by ManaProvider to set nbt mana value before logging out of world
    public boolean getShadow() {
        return this.shadow;
    }


    // used by ManaProvider to load in nbt mana value after logging back into world
    public void setShadow(boolean newShadow) {
        this.shadow = newShadow;
    }

    public void copyFromShadow(Shadow source) {
        this.shadow = source.shadow;
    }


    public void saveNBTData(CompoundTag nbt) {
        nbt.putBoolean("shadow", shadow);
    }

    public void loadNBTData(CompoundTag nbt) {
        shadow = nbt.getBoolean("shadow");
    }



}
