package com.edu.test.domain;
import java.util.Random;

public class Rogue extends Unit{
    private int critChanse;
    private int evageChanse;
    Random random = new Random();

    public Rogue(String name, int hp, int critChanse, int evadeChanse) {
        super(name, hp);
        this.critChanse = critChanse;
        this.evageChanse = evadeChanse;
    }

    public int getcritChanse() {
        return critChanse;
    }

    @Override
    public int getDamage(int dmg) {
        int resDmg = dmg;
        int succsessEvade = random.nextInt(100);
        if (evageChanse < succsessEvade) {
            hp -= resDmg;
        }else {
            resDmg = 0;
        }
        return resDmg;
    }

    @Override
    public void attack(Unit unit) {
        int succsessCrit = random.nextInt(100);
        if (evageChanse < succsessCrit) {
            unit.getDamage(5);
        }else{
            unit.getDamage(40);
        }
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
        System.out.println("Evage Chanse: " + evageChanse);
        System.out.println("Crit Chanse: " + critChanse);
    }
}
