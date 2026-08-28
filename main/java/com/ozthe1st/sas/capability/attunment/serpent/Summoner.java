package com.ozthe1st.sas.capability.attunment.serpent;


import net.minecraft.nbt.CompoundTag;

public class Summoner {

    private boolean summoner;

    public Summoner() {

        this.summoner = false;
    }

    // used by ManaProvider to set nbt mana value before logging out of world
    public boolean getSummoner() {
        return this.summoner;
    }

    // used by ManaProvider to load in nbt mana value after logging back into world
    public void setSummoner(boolean newSummoner) {
        this.summoner = newSummoner;
    }



    public void copyFromSummoner(Summoner source) {
        this.summoner = source.summoner;
    }



    public void saveNBTData(CompoundTag nbt) {
        System.out.println("Kal: Saving NBT Data");
        nbt.putBoolean("summoner", summoner);
    }

    public void loadNBTData(CompoundTag nbt) {
        System.out.println("Kal: Loading NBT Data");
        summoner = nbt.getBoolean("summoner");
    }



}
