package de.schiffahoi.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Die Flotte: eine Liste aller Schiffe eines Spielers. */
public class Flotte {

    private final List<Schiff> schiffe = new ArrayList<>();

    public void addSchiff(Schiff schiff) {
        if (schiff == null) {
            throw new IllegalArgumentException("Schiff darf nicht null sein.");
        }
        schiffe.add(schiff);
    }

    public List<Schiff> getSchiffe() {
        return Collections.unmodifiableList(schiffe);
    }

    public int getAnzahl() {
        return schiffe.size();
    }

    /** Summe der Längen aller Schiffe. */
    public int getGesamtLaenge() {
        int summe = 0;
        for (Schiff s : schiffe) {
            summe += s.getLaenge();
        }
        return summe;
    }

    @Override
    public String toString() {
        return "Flotte mit " + getAnzahl() + " Schiffen (" + getGesamtLaenge() + " Felder)";
    }
}
