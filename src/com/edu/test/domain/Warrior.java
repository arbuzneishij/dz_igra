package com.edu.test.domain;

public class Warrior extends Unit {

    private int armor;

    public Warrior(String name, int hp, int armor) {
        super(name, hp);
        this.armor = armor;
    }

    public int getArmor() {
        return armor;
    }

    @Override
    public int getDamage(int dmg) {
        int resDmg = dmg;
        if (armor > 0) {
            resDmg /= 2;
            armor--;
            hp -= resDmg;
        } else {
            hp -= resDmg;
        }
        return resDmg;
    }

    @Override
    public void attack(Unit unit) {
        unit.getDamage(10);
    }

    @Override
    public void heal(int heal){
        hp += heal/2;
        if(hp>maxHp){
            hp = maxHp;
        }
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Armor: " + armor);
    }
}