package de.schiffahoi.view;

import de.schiffahoi.model.Feld;
import de.schiffahoi.model.Spielfeld;
import de.schiffahoi.model.Zellstatus;

/**
 * Die View: gibt den Spielzustand auf der Konsole aus.
 * (MVC: Die View liest den Zustand nur aus dem Modell und
 *  ruft selbst keine Spiellogik auf.)
 */
public class View {

    /** Gibt eine beliebige Meldung aus. */
    public void zeigeMeldung(String meldung) {
        System.out.println(meldung);
    }

    /** Zeichnet das Spielfeld mit Koordinaten (A1, B3, ...). */
    public void zeigeSpielfeld(Spielfeld spielfeld) {
        System.out.print("   ");
        for (int spalte = 0; spalte < spielfeld.spalten; spalte++) {
            System.out.print((spalte + 1) + " ");
        }
        System.out.println();
        for (int zeile = 0; zeile < spielfeld.zeilen; zeile++) {
            System.out.print((char) ('A' + zeile) + "  ");
            for (int spalte = 0; spalte < spielfeld.spalten; spalte++) {
                Feld feld = spielfeld.getFeld(zeile, spalte);
                System.out.print(symbol(feld.getZustand()) + " ");
            }
            System.out.println();
        }
        System.out.println("Legende: ~ WASSER   S SCHIFF   X HIT   o MISS   B BRENNT   # SUNK");
    }

    private char symbol(Zellstatus zustand) {
        switch (zustand) {
            case SCHIFF:
                return 'S';
            case HIT:
                return 'X';
            case MISS:
                return 'o';
            case BRENNT:
                return 'B';
            case SUNK:
                return '#';
            case WASSER:
            default:
                return '~';
        }
    }
}
