package de.schiffahoi.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Ein Schiff: hat einen Namen, eine Länge und eine Ausrichtung
 * (HORIZONTAL oder VERTIKAL) und besteht aus so vielen Schiffsteilen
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

    /**
     * Erzeugt ein Schiff direkt auf einem Spielfeld: Die betroffenen Felder
     * werden auf SCHIFF gesetzt und die Teile als ANFANG/MITTE/ENDE typisiert.
     *
     * @param zeile    Startzeile (0-9)
     * @param spalte  Startspalte (0-9)
     * @param laenge  Anzahl der Felder
     * @param ausrichtung HORIZONTAL oder VERTIKAL
     */
    public static Schiff platzieren(String name, Spielfeld spielfeld,
                                    int zeile, int spalte, int laenge, Ausrichtung ausrichtung) {
        int dz = ausrichtung == Ausrichtung.VERTIKAL ? 1 : 0;
        int ds = ausrichtung == Ausrichtung.HORIZONTAL ? 1 : 0;

        List<Schiffsteil> teile = new ArrayList<>();
        for (int i = 0; i < laenge; i++) {
            Feld feld = spielfeld.getFeld(zeile + dz * i, spalte + ds * i); // prüft die Grenzen
            if (feld.getZustand() != Zellstatus.WASSER) {
                throw new IllegalStateException("Feld bereits belegt: " + feld);
            }
            SchiffsteilTyp typ = (i == 0) ? SchiffsteilTyp.ANFANG
                    : (i == laenge - 1) ? SchiffsteilTyp.ENDE
                    : SchiffsteilTyp.MITTE;
            teile.add(new Schiffsteil(typ, feld));
        }
        for (Schiffsteil teil : teile) {
            teil.getFeld().setZustand(Zellstatus.SCHIFF);
        }
        return new Schiff(name, laenge, ausrichtung, teile);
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

    public boolean istHorizontal() {
        return ausrichtung == Ausrichtung.HORIZONTAL;
    }

    public List<Schiffsteil> getTeile() {
        return teile;
    }

    @Override
    public String toString() {
        return name + " (Länge " + laenge + ", " + ausrichtung + ")";
    }
}
