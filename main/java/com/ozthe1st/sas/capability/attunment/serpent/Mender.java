package com.ozthe1st.sas.capability.attunment.serpent;


import net.minecraft.nbt.CompoundTag;

public class Mender {


    private boolean mender;

    public Mender() {
        this.mender = false;
    }

    // used by ManaProvider to set nbt mana value before logging out of world
    public boolean getMender() {
        return this.mender;
    }


    // used by ManaProvider to load in nbt mana value after logging back into world
    public void setMender(boolean newMender) {
        this.mender = newMender;
    }


    public void copyFromMender(Mender source) {
        this.mender = source.mender;
    }


    public void saveNBTData(CompoundTag nbt) {
        nbt.putBoolean("mender", mender);
    }

    public void loadNBTData(CompoundTag nbt) {
        mender = nbt.getBoolean("mender");
    }



}
