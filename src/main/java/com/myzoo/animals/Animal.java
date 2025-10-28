package com.myzoo.animals;

import java.util.Objects;

public abstract class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        // ось так можна отримати назву класу та ім'я ("Lion Сімба")
        return getClass().getSimpleName() + " " + name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Animal animal = (Animal) o;
        // якщо 2 тварини мають однаковий клас та ім'я, то вони однакові, вочевидь
        return Objects.equals(name, animal.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, getClass());
    }
}