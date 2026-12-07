package de.schiffahoi.model;

import java.util.Objects;

/**
 * Eine Koordinate auf dem 10x10-Spielfeld.
 * Zeilen 0-9 entsprechen A-J, Spalten 0-9 entsprechen 1-10.
 */
public final class Coordinate {

    public static final int SIZE = 10;

    private final int row;
    private final int col;

    public Coordinate(int row, int col) {
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
            throw new IllegalArgumentException(
                    "Koordinate au\u00dferhalb des Spielfelds (A1-J10): Zeile " + row + ", Spalte " + col);
        }
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    /** Parst Eingaben wie "A1", "b10" oder "J10". */
    public static Coordinate parse(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Eingabe fehlt.");
        }
        String s = input.trim().toUpperCase();
        if (s.length() < 2 || s.length() > 3) {
            throw new IllegalArgumentException("Ung\u00fcltiges Format (erwartet z. B. A1): " + input);
        }
        char rowChar = s.charAt(0);
        if (rowChar < 'A' || rowChar >= 'A' + SIZE) {
            throw new IllegalArgumentException("Zeile muss zwischen A und J liegen: " + input);
        }
        int row = rowChar - 'A';
        int col;
        try {
            col = Integer.parseInt(s.substring(1)) - 1;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Spalte muss eine Zahl sein: " + input);
        }
        return new Coordinate(row, col);
    }

    @Override
    public String toString() {
        return "" + (char) ('A' + row) + (col + 1);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Coordinate)) {
            return false;
        }
        Coordinate other = (Coordinate) o;
        return row == other.row && col == other.col;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, col);
    }
}
