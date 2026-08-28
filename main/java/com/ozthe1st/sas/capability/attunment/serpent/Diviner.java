package com.ozthe1st.sas.capability.attunment.serpent;


import net.minecraft.nbt.CompoundTag;

public class Diviner {

    private boolean diviner;

    public Diviner() {

        this.diviner = false;
    }

    // used by ManaProvider to set nbt mana value before logging out of world
    public boolean getDiviner() {
        return this.diviner;
    }

    // used by ManaProvider to load in nbt mana value after logging back into world
    public void setDiviner(boolean newDiviner) {
        this.diviner = newDiviner;
    }



    public void copyFromDiviner(Diviner source) {
        this.diviner = source.diviner;
    }

    public void saveNBTData(CompoundTag nbt) {
        nbt.putBoolean("diviner", diviner);
    }

    public void loadNBTData(CompoundTag nbt) {
        diviner = nbt.getBoolean("diviner");
    }



}
