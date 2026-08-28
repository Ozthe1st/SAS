package com.ozthe1st.sas.capability.attunment.serpent;


import net.minecraft.nbt.CompoundTag;

public class Shaper {

    private boolean shaper;

    public Shaper() {
        this.shaper = false;
    }

    // used by ManaProvider to set nbt mana value before logging out of world
    public boolean getShaper() {
        return this.shaper;
    }


    // used by ManaProvider to load in nbt mana value after logging back into world
    public void setShaper(boolean newShaper) {
        this.shaper = newShaper;
    }

    public void copyFromShaper(Shaper source) {
        this.shaper = source.shaper;
    }


    public void saveNBTData(CompoundTag nbt) {
        nbt.putBoolean("shaper", shaper);
    }

    public void loadNBTData(CompoundTag nbt) {
        shaper = nbt.getBoolean("shaper");
    }



}
