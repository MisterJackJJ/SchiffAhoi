package de.schiffahoi.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Ein Schiff, das auf mehreren benachbarten Feldern liegt. */
public final class Ship {

    private final String name;
    private final List<Coordinate> cells;
    private int hits;

    public Ship(String name, List<Coordinate> cells) {
        if (cells == null || cells.isEmpty()) {
            throw new IllegalArgumentException("Ein Schiff braucht mindestens ein Feld.");
        }
        this.name = name;
        this.cells = Collections.unmodifiableList(new ArrayList<>(cells));
        this.hits = 0;
    }

    public String getName() {
        return name;
    }

    public int getLength() {
        return cells.size();
    }

    public List<Coordinate> getCells() {
        return cells;
    }

    public boolean occupies(Coordinate c) {
        return cells.contains(c);
    }

    /**
     * Registriert einen Treffer auf diesem Schiff.
     *
     * @return true, wenn das Schiff dadurch versenkt wurde
     */
    public boolean registerHit() {
        hits++;
        return isSunk();
    }

    public boolean isSunk() {
        return hits >= cells.size();
    }
}
