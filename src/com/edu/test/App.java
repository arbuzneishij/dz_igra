package com.edu.test;
import java.util.Random;

import com.edu.test.domain.Mage;
import com.edu.test.domain.Unit;
import com.edu.test.domain.Warrior;
import com.edu.test.domain.Rogue;
import com.edu.test.domain.Player;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Unit enemy = new Mage("Vladimir", 70, 50);
        int location = 0;
        int lavka = 0;
        Random random = new Random();

        System.out.println("=========DEMO==========");
        System.out.println("Введите имя");
        String name = scanner.nextLine();
        System.out.println("Выберете класс");
        System.out.println("1 - маг");
        System.out.println("2 - ассасин");
        System.out.println("3 - воин");

        int klass = scanner.nextInt();

        Unit player = new Mage(name, 70, 50);
        Player player1 = new Player();
        if (klass == 1) {
            player = new Mage(name, 70, 50);
        } else if (klass == 2) {
            player = new Rogue(name, 100, 20, 20);
        } else {
            player = new Warrior(name, 150, 10);
        }
        while (true){
            System.out.println("=========DEMO==========");
            player.printInfo();

            if (location == 0){
                player.heal(999999999);
                System.out.println("=========DEMO==========");
                System.out.println("Выберете локацию");
                System.out.println("1 - Магазин");
                System.out.println("2 - Башня злых магов");
                System.out.println("3 - Горы с бандитами");
                System.out.println("4 - Гильдия ассасинов");
                System.out.println("Любая другая цифра - выход из игры");
                location = scanner.nextInt();
            } else {
                if (location == 1) {
                System.out.println("=========DEMO==========");
                System.out.println("Что вы хотите купить");
                System.out.println("После покупки предмета автоматически начнётся бой с магом");
                System.out.println("1 - Зелье лечения");
                System.out.println("2 - Увеличение здоровья");
                System.out.println("3 - Выйти из магазина");
                System.out.println("Ваш баланс " + player1.getGold() + " золота");
                System.out.println("Ваше текущее количество зелий = " + player1.getAmount_of_potions());

                enemy = new Mage("Vladimir", 70, 50);
                lavka = scanner.nextInt();
                if (lavka == 1) {
                    player1.buyPotion();
                } else if (lavka == 2) {
                    player1.buyHp(player);
                    player.heal(999999999);
                } else if(lavka == 3){
                    location = 0;
                }

            } else if (location == 2) {
                enemy = new Mage("Vladimir", random.nextInt(21) + 60, random.nextInt(50));

            } else if (location == 3) {
                enemy = new Warrior("Lexa", random.nextInt(21) + 120, random.nextInt(10));
            } else if (location == 4) {
                enemy = new Rogue("Nikita", random.nextInt(21) + 80, random.nextInt(21), random.nextInt(21));
            } else {
                System.out.println("=Конец игры=");
                System.exit(0);
            }
                while (player.getHp() > 0 && enemy.getHp() > 0) {
                    location = 0;
                    player.attack(enemy);
                    enemy.attack(player);

                    player.printInfo();
                    enemy.printInfo();
                    if (player.getMaxHp() - 50 >= player.getHp() && player1.getAmount_of_potions() > 0) {
                        player1.usePotion(player);
                        System.out.println("=Вы использовали зелье=");
                        player.printInfo();
                        enemy.printInfo();
                    }
                    System.out.println("=Конец хода=");
                }
                player1.recieveGold(10);
                if (player.getHp() < 0) {
                    break;
                }
            }
        }
        player.printInfo();
        System.out.println("=Конец игры=");
    }
}