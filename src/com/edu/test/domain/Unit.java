package com.edu.test.domain;

import com.edu.test.service.Printable;

public abstract class Unit implements Printable {

    private String name;
    protected int maxHp;
    protected int hp;

    public Unit(String name, int maxHp) {
        this.name = name;
        this.hp = maxHp;
        this.maxHp = maxHp;
    }

    public String getName() {
        return name;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public void upMaxHp(int hp_up) {
        maxHp += hp_up;
    }

    public int getHp() {
        return hp;
    }

    public abstract int getDamage(int dmg);

    public abstract void heal(int heal);

    public abstract void attack(Unit unit);

    @Override
    public void printInfo() {
        System.out.println();
        System.out.println("===============");
        System.out.println("Name: " + name);
        System.out.println("Hp: " + hp);
    }
}