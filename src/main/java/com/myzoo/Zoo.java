package com.myzoo;

import com.myzoo.cages.Cage;
import com.myzoo.animals.Animal;

import java.util.ArrayList;
import java.util.List;

public class Zoo {
    public List<Cage<? extends Animal>> cages = new ArrayList<>();

    public void addCage(Cage<? extends Animal> cage) {
        this.cages.add(cage);
        System.out.println("До зоопарку додано " + cage.getClass().getSimpleName());
    }

    public int getCountOfAnimals() {
        int count = 0;
        // цей метод не залежить від конкретного невідомого типу тварини тому можу безпечно викликати getOccupiedCount() для Cage<? ...>
        for (Cage<? extends Animal> cage : cages) {
            count += cage.getOccupiedCount();
        }
        return count;
    }
}