package com.example.Models;

import java.util.Iterator;
import java.util.List;

public class PlanetIterator implements Iterator<Planet> {
    private int idx = 0;
    private List<Planet> planets;

    public PlanetIterator(List<Planet> planets) {
        this.planets = planets;
    }

    @Override
    public boolean hasNext() {
        return idx < planets.size();
    }

    @Override
    public Planet next() {
        if (!hasNext()) {
            throw new IndexOutOfBoundsException("No more planets to iterate");
        }

        return planets.get(idx++);
    }

    @Override
    public void remove() {
        Iterator.super.remove();
    }
}
