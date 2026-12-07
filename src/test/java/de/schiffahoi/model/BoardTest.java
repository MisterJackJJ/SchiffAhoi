package de.schiffahoi.model;

import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class BoardTest {

    @Test
    public void manualPlacementOccupiesCells() {
        Board board = new Board(new Random(42));
        board.placeShip("U-Boot", new Coordinate(0, 0), 2, true);

        assertEquals(CellState.SHIP, board.getCell(new Coordinate(0, 0)));
        assertEquals(CellState.SHIP, board.getCell(new Coordinate(0, 1)));
        assertEquals(CellState.WATER, board.getCell(new Coordinate(0, 2)));
    }

    @Test(expected = IllegalStateException.class)
    public void overlappingShipsAreRejected() {
        Board board = new Board(new Random(1));
        board.placeShip("A", new Coordinate(0, 0), 3, true);
        board.placeShip("B", new Coordinate(0, 2), 2, false);
    }

    @Test
    public void shootingHitsMissesAndSinks() {
        Board board = new Board(new Random(1));
        board.placeShip("U-Boot", new Coordinate(2, 2), 2, true); // C3 und C4

        assertEquals(ShotResult.MISS, board.shoot(new Coordinate(0, 0)));
        assertEquals(ShotResult.HIT, board.shoot(new Coordinate(2, 2)));
        assertEquals(ShotResult.ALREADY_SHOT, board.shoot(new Coordinate(2, 2)));
        assertEquals(ShotResult.ALREADY_SHOT, board.shoot(new Coordinate(0, 0)));
        assertEquals(ShotResult.SUNK, board.shoot(new Coordinate(2, 3)));
        assertTrue(board.allShipsSunk());
    }

    @Test
    public void randomFleetHasSevenShipsWithoutOverlap() {
        Board board = new Board(new Random(7));
        board.placeFleetRandomly();

        assertEquals(7, board.getShips().size());
        assertFalse(board.allShipsSunk());

        boolean[][] seen = new boolean[Board.SIZE][Board.SIZE];
        int shipCells = 0;
        for (Ship ship : board.getShips()) {
            for (Coordinate c : ship.getCells()) {
                assertFalse("\u00dcberlappung bei " + c, seen[c.getRow()][c.getCol()]);
                seen[c.getRow()][c.getCol()] = true;
                shipCells++;
            }
        }
        assertEquals(21, shipCells); // 5 + 4 + 3 + 3 + 2 + 2 + 2
    }
}
