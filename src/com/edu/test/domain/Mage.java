package com.edu.test.domain;

public class Mage extends Unit {

    private int maxMp;
    private int mp;

    public Mage(String name, int hp, int maxMp) {
        super(name, hp);
        this.maxMp = maxMp;
        this.mp = maxMp;
    }

    public int getMaxMp() {
        return maxMp;
    }

    @Override
    public int getDamage(int dmg) {
        hp -= dmg;
        return dmg;
    }

    @Override
    public void heal(int heal){
        hp += heal;
        if(hp>maxHp){
            hp = maxHp;
        }
        mp = maxMp;
    }

    @Override
    public void attack(Unit unit) {
        int dmg = 10;
        if (maxMp > 0) {
            unit.getDamage(dmg * 2);
            maxMp -= 5;
        } else {
            unit.getDamage(dmg);
        }
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Mp: " + mp);
    }
}