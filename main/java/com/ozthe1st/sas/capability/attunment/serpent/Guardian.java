package com.ozthe1st.sas.capability.attunment.serpent;


import net.minecraft.nbt.CompoundTag;

public class Guardian {

    private boolean guardian;


    public Guardian() {
        this.guardian = false;
    }

    // used by ManaProvider to set nbt mana value before logging out of world
    public boolean getGuardian() {
        return this.guardian;
    }

    // used by ManaProvider to load in nbt mana value after logging back into world
    public void setGuardian(boolean newGuardian) {
        this.guardian = newGuardian;
    }

    public void copyFromGuardian(Guardian source) {
        this.guardian = source.guardian;
    }

    public void saveNBTData(CompoundTag nbt) {
        nbt.putBoolean("guardian", guardian);
    }

    public void loadNBTData(CompoundTag nbt) {
        guardian = nbt.getBoolean("guardian");
    }

}
