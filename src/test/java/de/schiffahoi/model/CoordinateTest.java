package de.schiffahoi.model;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CoordinateTest {

    @Test
    public void parsesLettersAndNumbers() {
        assertEquals(new Coordinate(0, 0), Coordinate.parse("A1"));
        assertEquals(new Coordinate(9, 9), Coordinate.parse("J10"));
        assertEquals(new Coordinate(1, 2), Coordinate.parse("b3"));
        assertEquals(new Coordinate(4, 6), Coordinate.parse(" E7 "));
    }

    @Test
    public void formatsBackToString() {
        assertEquals("A1", new Coordinate(0, 0).toString());
        assertEquals("J10", new Coordinate(9, 9).toString());
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsRowBeyondJ() {
        Coordinate.parse("K1");
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsColumnBeyond10() {
        Coordinate.parse("A11");
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsGarbage() {
        Coordinate.parse("xyz");
    }
}
