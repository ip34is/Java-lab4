package com.myzoo.cages;

import com.myzoo.animals.Animal;

import com.myzoo.exceptions.AnimalNotFoundException;
import com.myzoo.exceptions.CageFullException;

import java.util.ArrayList;
import java.util.List;

public class Cage<T extends Animal> {
    private final int maxCapacity;
    private final List<T> animals;

    public Cage(int maxCapacity) {
        this.maxCapacity = maxCapacity;
        this.animals = new ArrayList<>(maxCapacity);
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public int getOccupiedCount() {
        return animals.size();
    }

    public void addAnimal(T animal) {
        if (animals.size() >= maxCapacity) {
            throw new CageFullException("Вольєр заповнений. Максимальна ємність: " + maxCapacity);
        }
        animals.add(animal);
        System.out.println(animal + " доданий до вольєру.");
    }

    public void removeAnimal(T animal) {
        // Використовує .equals() з класу Animal
        if (!animals.remove(animal)) {
            throw new AnimalNotFoundException("Тварина " + animal + " не знайдена у вольєрі.");
        }
        System.out.println(animal + " вилучений з вольєру.");
    }
}