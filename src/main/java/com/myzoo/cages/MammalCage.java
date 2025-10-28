package com.myzoo.cages;

import com.myzoo.animals.Mammal;

public class MammalCage<T extends Mammal> extends Cage<T> {
    public MammalCage(int maxCapacity) {
        super(maxCapacity);
    }
}
