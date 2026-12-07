package de.schiffahoi.model;

/**
 * Ein einzelnes Teil eines Schiffs.
 * Jedes Teil hat einen Typ (ANFANG, MITTE, ENDE) und liegt auf einem Feld.
 */
public class Schiffsteil {

    private final SchiffsteilTyp typ;
    private final Feld feld;

    public Schiffsteil(SchiffsteilTyp typ, Feld feld) {
        if (typ == null || feld == null) {
            throw new IllegalArgumentException("Typ und Feld dürfen nicht null sein.");
        }
        this.typ = typ;
        this.feld = feld;
    }

    public SchiffsteilTyp getTyp() {
        return typ;
    }

    public Feld getFeld() {
        return feld;
    }

    @Override
    public String toString() {
        return typ.toString();
    }
}
