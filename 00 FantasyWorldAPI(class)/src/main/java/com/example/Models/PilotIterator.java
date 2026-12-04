package com.example.Models;

import java.util.Iterator;
import java.util.List;

// NOTE: Basically an implementation for single linked list :P
public class PilotIterator implements Iterator<Pilot> {
    private int idx = 0;
    private List<Pilot> pilots;

    public PilotIterator(List<Pilot> pilots) {
        this.pilots = pilots;
    }

    @Override
    public boolean hasNext() {
        return idx < pilots.size();
    }

    @Override
    public Pilot next() {
        if (!hasNext()) {
            throw new IndexOutOfBoundsException("No more pilots to iterate");
        }

        return pilots.get(idx++);
    }

    @Override
    public void remove() {
        Iterator.super.remove();
    }
}
