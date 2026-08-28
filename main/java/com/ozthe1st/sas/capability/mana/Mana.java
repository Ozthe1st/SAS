package com.ozthe1st.sas.capability.mana;

import net.minecraft.nbt.CompoundTag;

public class Mana{

    private int mana;
    private int maxmana;
    private int minmana;

    public Mana() {
        this.mana = 10;
        this.maxmana = 10;
        this.minmana = 5;
    }


        public void addMana (int add){
        this.mana = Math.min(mana + add, getMaxMana());
    }

    public void subMana(int sub) {
        this.mana = Math.max(mana - sub, minmana);
    }

    public void addMaxMana(int add) {
        this.maxmana = Math.min(maxmana + add, 233280);
    }

    // used by ManaProvider to set nbt mana value before logging out of world
    public int getMana() {
        return this.mana;
    }
    public int getMaxMana() {
        return this.maxmana;
    }

    // used by ManaProvider to load in nbt mana value after logging back into world
    public void setMana(int newMana) {
        this.mana = newMana;
    }
    public void setMaxMana(int newMaxMana) {
        this.maxmana = newMaxMana;
    }

    // Used to transfer mana total when player dies
    public void copyFromMana(Mana source) {
        this.mana = source.mana;
    }
    public void copyFromMaxMana(Mana source) {
        this.maxmana = source.maxmana;
    }

    public void saveNBTData(CompoundTag nbt) {
        nbt.putInt("mana", mana);
        nbt.putInt("maxmana", maxmana);
    }

    public void loadNBTData(CompoundTag nbt) {
        mana = nbt.getInt("mana");
        maxmana = nbt.getInt("maxmana");
    }



}
