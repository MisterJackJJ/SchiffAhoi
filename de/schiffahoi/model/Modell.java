package de.schiffahoi.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Das Modell: verwaltet Spielfeld und Flotte, prüft alle Eingaben
 * und führt die entsprechenden Aktionen aus.
 */
public class Modell {

    private final Spielfeld spielfeld;
    private final Flotte flotte;
    private final View view;

    public Modell() {
        this(10, 10);
    }

    public Modell(int zeilen, int spalten) {
        this.spielfeld = new Spielfeld(zeilen, spalten);
        this.flotte = new Flotte();
        this.view = new View();
    }

    public Spielfeld getSpielfeld() {
        return spielfeld;
    }

    public Flotte getFlotte() {
        return flotte;
    }

    /** Zeigt das Spielfeld (inkl. Schiffsteiltypen) über die View an. */
    public void zeigeSpielfeld() {
        view.zeigeSpielfeld(spielfeld, flotte);
    }

    /** Zeigt eine Meldung über die View auf der Konsole an. */
    public void zeigeMeldung(String meldung) {
        view.zeigeMeldung(meldung);
    }

    /**
     * Platziert ein Schiff auf dem Spielfeld und trägt es in die Flotte ein.
     *
     * @return das neu erzeugte Schiff
     * @throws IllegalArgumentException wenn das Schiff nicht auf das Spielfeld passt
     * @throws IllegalStateException    wenn ein betroffenes Feld bereits belegt ist
     */
    public Schiff platziereSchiff(String name, int zeile, int spalte, int laenge, Ausrichtung ausrichtung) {
        if (ausrichtung == null) {
            throw new IllegalArgumentException("Ausrichtung darf nicht null sein.");
        }
        if (laenge < 1) {
            throw new IllegalArgumentException("Länge muss mindestens 1 sein.");
        }
        int dz = ausrichtung == Ausrichtung.V ? 1 : 0;
        int ds = ausrichtung == Ausrichtung.H ? 1 : 0;
        if (zeile < 0 || spalte < 0
                || zeile + dz * (laenge - 1) >= spielfeld.zeilen
                || spalte + ds * (laenge - 1) >= spielfeld.spalten) {
            throw new IllegalArgumentException(
                    "Schiff passt nicht auf das Spielfeld (Start " + zeile + "," + spalte
                            + ", Länge " + laenge + ", " + ausrichtung + ").");
        }

        List<Schiffsteil> teile = new ArrayList<>();
        for (int i = 0; i < laenge; i++) {
            Feld feld = spielfeld.getFeld(zeile + dz * i, spalte + ds * i);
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

        Schiff schiff = new Schiff(name, laenge, ausrichtung, teile);
        flotte.addSchiff(schiff);
        return schiff;
    }
}
