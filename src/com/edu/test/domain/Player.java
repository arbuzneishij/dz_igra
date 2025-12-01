package com.edu.test.domain;

public class Player {
    private int amount_of_potions = 1;
    private int gold = 0;

    public int getAmount_of_potions() {
        return amount_of_potions;
    }

    public int getGold() {
        return gold;
    }

    public void recieveGold(int gold) {
        this.gold += gold;
    }

    public void usePotion(Unit player) {
        amount_of_potions -= 1;
        player.heal(50);
    }

    public void buyPotion() {
        if (gold >= 5) {
            System.out.println("Максимальное здоровье успешно повышено");
            System.out.println("Ваше текущее количество зелий = " + amount_of_potions);
            System.out.println("Ваше текущее количество золота = " + gold);
            amount_of_potions += 1;
            gold -= 5;
        } else {
            System.out.println("У вас недостаточно средств");
        }
    }

    public void buyHp(Unit Player) {
        if (gold >= 50) {

            Player.upMaxHp(5);
            gold -= 50;
            System.out.println("Максимальное здоровье успешно повышено");
            System.out.println("Ваше максимальное здоровье = " + Player.maxHp);
            System.out.println("Ваше текущее количество золота = " + gold);
        } else {
            System.out.println("У вас недостаточно средств");
        }
    }
}
