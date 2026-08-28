package com.ozthe1st.sas.capability.attunment.serpent;


import net.minecraft.nbt.CompoundTag;

public class Elementalist {

    private boolean elementalist;

    public Elementalist() {
        this.elementalist = false;
    }

    // used by ManaProvider to set nbt mana value before logging out of world
    public boolean getElementalist() {
        return this.elementalist;
    }

    // used by ManaProvider to load in nbt mana value after logging back into world
    public void setElementalist(boolean newElementalist) {
        this.elementalist = newElementalist;
    }

    public void copyFromElementalist(Elementalist source) {
        this.elementalist = source.elementalist;
    }

    public void saveNBTData(CompoundTag nbt) {
        nbt.putBoolean("elementalist", elementalist);
    }

    public void loadNBTData(CompoundTag nbt) {
        elementalist = nbt.getBoolean("elementalist");
    }
}
