package com.myzoo.cages;

import com.myzoo.animals.Bird;

public class BirdCage<T extends Bird> extends Cage<T> {
    public BirdCage(int maxCapacity) {
        super(maxCapacity);
    }
}
