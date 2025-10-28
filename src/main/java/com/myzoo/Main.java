package com.myzoo;

import com.myzoo.animals.*;
import com.myzoo.cages.*;
import com.myzoo.exceptions.*;

public class Main {
    public static void main(String[] args) {
        Zoo myZoo = new Zoo();

        LionCage lionCage = new LionCage(3);
        lionCage.addAnimal(new Lion("Сімба"));
        lionCage.addAnimal(new Lion("Нала"));

        UngulateCage ungulateCage = new UngulateCage(5);
        ungulateCage.addAnimal(new Zebra("Марті"));
        ungulateCage.addAnimal(new Giraffe("Мелман"));

        BirdCage<Bird> birdCage = new BirdCage<>(10);
        birdCage.addAnimal(new Eagle("Скай"));

        myZoo.addCage(lionCage);
        myZoo.addCage(ungulateCage);
        myZoo.addCage(birdCage);

        System.out.println("\nСтатистика Зоопарку");
        System.out.println("Загальна кількість тварин у зоопарку: " + myZoo.getCountOfAnimals());
        System.out.println("Зайнято місць у вольєрі для левів: " + lionCage.getOccupiedCount());

        try {
            System.out.println("\nТестування виключень");
            System.out.println("Намагаємось додати лева у повний вольєр...");
            lionCage.addAnimal(new Lion("Шрам")); // 3-й лев, ок
            lionCage.addAnimal(new Lion("Муфаса")); // 4-й лев, має кинути виняток
        } catch (CageFullException e) {
            System.err.println("ПОМИЛКА: " + e.getMessage());
        }

        try {
            System.out.println("\nНамагаємось вилучити тварину, якої немає...");
            ungulateCage.removeAnimal(new Zebra("ЗебраЯкоїНемає"));
        } catch (AnimalNotFoundException e) {
            System.err.println("ПОМИЛКА: " + e.getMessage());
        }

        try {
            System.out.println("\nУспішне вилучення тварини...");
            ungulateCage.removeAnimal(new Zebra("Марті"));
            System.out.println("Зайнято місць у вольєрі для копитних: " + ungulateCage.getOccupiedCount());
        } catch (AnimalNotFoundException e) {
            System.err.println("ПОМИЛКА: " + e.getMessage());
        }

        System.out.println("\nФінальна кількість тварин");
        System.out.println("Загальна кількість тварин у зоопарку: " + myZoo.getCountOfAnimals());
    }
}