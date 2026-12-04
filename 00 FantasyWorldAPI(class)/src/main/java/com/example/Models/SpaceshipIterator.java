package com.example.Models;

import java.util.Iterator;
import java.util.List;

public class SpaceshipIterator implements Iterator<Spaceship> {
    private int idx = 0;
    private List<Spaceship> spaceships;

    public SpaceshipIterator(List<Spaceship> spaceships) {
        this.spaceships = spaceships;
    }

    @Override
    public boolean hasNext() {
        return idx < spaceships.size();
    }

    @Override
    public Spaceship next() {
        if (!hasNext()) {
            throw new IndexOutOfBoundsException("No more spaceships to iterate");
        }

        return spaceships.get(idx++);
    }

    @Override
    public void remove() {
        Iterator.super.remove();
    }
}