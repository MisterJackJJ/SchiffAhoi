package de.schiffahoi.model;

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

    /**
     * Zeichnet das Spielfeld mit Koordinaten (A1, B3, ...).
     * Felder mit SCHIFF zeigen zusätzlich den Schiffsteiltyp: A=ANFANG, M=MITTE, E=ENDE.
     */
    public void zeigeSpielfeld(Spielfeld spielfeld, Flotte flotte) {
        System.out.print("   ");
        for (int spalte = 0; spalte < spielfeld.spalten; spalte++) {
            System.out.print((spalte + 1) + " ");
        }
        System.out.println();
        for (int zeile = 0; zeile < spielfeld.zeilen; zeile++) {
            System.out.print((char) ('A' + zeile) + "  ");
            for (int spalte = 0; spalte < spielfeld.spalten; spalte++) {
                Feld feld = spielfeld.getFeld(zeile, spalte);
                System.out.print(symbol(feld.getZustand(), feld, flotte) + " ");
            }
            System.out.println();
        }
        System.out.println("Legende: ~ WASSER   A/M/E Schiffsteil (Anfang/Mitte/Ende)   X HIT   o MISS   B BRENNT   # SUNK");
    }

    private char symbol(Zellstatus zustand, Feld feld, Flotte flotte) {
        if (zustand == Zellstatus.SCHIFF) {
            return teilSymbol(feld, flotte);
        }
        switch (zustand) {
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

    /** Sucht in der Flotte das Schiffsteil, das auf diesem Feld liegt. */
    private char teilSymbol(Feld feld, Flotte flotte) {
        for (Schiff schiff : flotte.getSchiffe()) {
            for (Schiffsteil teil : schiff.getTeile()) {
                if (teil.getFeld() == feld) {
                    switch (teil.getTyp()) {
                        case ANFANG:
                            return 'A';
                        case MITTE:
                            return 'M';
                        case ENDE:
                            return 'E';
                        default:
                            return 'S';
                    }
                }
            }
        }
        return 'S';
    }
}
