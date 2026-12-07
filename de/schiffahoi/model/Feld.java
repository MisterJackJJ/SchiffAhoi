package de.schiffahoi.model;

/**
 * Eine einzelne Zelle des Spielfelds.
 * Greift auf die Enumeration ZellZustand zu und speichert,
 * welchen Zustand die Zelle gerade hat.
 */
public class Feld {

    private ZellZustand zustand;

    /** Eine neue Zelle startet immer als WASSER. */
    public Feld() {
        this.zustand = ZellZustand.WASSER;
    }

    public ZellZustand getZustand() {
        return zustand;
    }

    public void setZustand(ZellZustand zustand) {
        this.zustand = zustand;
    }

    @Override
    public String toString() {
        return zustand.toString();
    }
}
