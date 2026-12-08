package de.schiffahoi.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Ein Schiff: hat einen Namen, eine Länge und eine Ausrichtung
 * (H oder V) und besteht aus so vielen Schiffsteilen
 * wie seine Länge angibt (ANFANG, ggf. MITTE-Teile, ENDE).
 */
public class Schiff {

    private final String name;
    private final int laenge;
    private final Ausrichtung ausrichtung;
    private final List<Schiffsteil> teile;

    public Schiff(String name, int laenge, Ausrichtung ausrichtung, List<Schiffsteil> teile) {
        if (laenge < 1) {
            throw new IllegalArgumentException("Länge muss mindestens 1 sein.");
        }
        if (ausrichtung == null) {
            throw new IllegalArgumentException("Ausrichtung darf nicht null sein.");
        }
        if (teile == null || teile.size() != laenge) {
            throw new IllegalArgumentException(
                    "Ein Schiff der Länge " + laenge + " braucht genau " + laenge + " Teile.");
        }
        this.name = name;
        this.laenge = laenge;
        this.ausrichtung = ausrichtung;
        this.teile = Collections.unmodifiableList(new ArrayList<>(teile));
    }

    public String getName() {
        return name;
    }

    public int getLaenge() {
        return laenge;
    }

    public Ausrichtung getAusrichtung() {
        return ausrichtung;
    }

    public List<Schiffsteil> getTeile() {
        return teile;
    }

    @Override
    public String toString() {
        return name + " (Länge " + laenge + ", " + ausrichtung + ")";
    }
}
