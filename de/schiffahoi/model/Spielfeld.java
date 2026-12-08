package de.schiffahoi.model;

/**
 * Das Spielfeld: ein 2D-Array aus Feld-Objekten (10x10),
 * das den aktuellen Zustand des Spiels umfasst.
 */
public class Spielfeld {

    public final int zeilen;
    public final int spalten;
    private final Feld[][] felder;

    /** Erzeugt ein leeres Spielfeld, alle Zellen starten als WASSER. */
    public Spielfeld(int zeilen, int spalten) {
        this.zeilen = zeilen;
        this.spalten = spalten;
        felder = new Feld[zeilen][spalten];
        for (int zeile = 0; zeile < zeilen; zeile++) {
            for (int spalte = 0; spalte < spalten; spalte++) {
                felder[zeile][spalte] = new Feld();
            }
        }
    }

    /**
     * Liefert die Zelle an der Position (zeile, spalte).
     * Beide Indizes laufen von 0 bis 9.
     */
    public Feld getFeld(int zeile, int spalte) {
        if (zeile < 0 || zeile >= zeilen || spalte < 0 || spalte >= spalten) {
            throw new IllegalArgumentException(
                    "Position au\u00dferhalb des Spielfelds: " + zeile + "," + spalte);
        }
        return felder[zeile][spalte];
    }
}
