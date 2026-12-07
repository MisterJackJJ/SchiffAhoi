package de.schiffahoi.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Das 10x10-Spielfeld eines Spielers inklusive seiner Schiffe
 * und der Logik f\u00fcr Sch\u00fcsse.
 */
public final class Board {

    public static final int SIZE = Coordinate.SIZE;

    private static final String[] FLEET_NAMES = {
        "Schlachtschiff", "Kreuzer", "Zerst\u00f6rer", "Zerst\u00f6rer",
        "U-Boot", "U-Boot", "U-Boot"
    };
    private static final int[] FLEET_LENGTHS = {5, 4, 3, 3, 2, 2, 2};

    private final CellState[][] grid = new CellState[SIZE][SIZE];
    private final List<Ship> ships = new ArrayList<>();
    private final Random random;

    public Board() {
        this(new Random());
    }

    public Board(Random random) {
        this.random = random;
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                grid[r][c] = CellState.WATER;
            }
        }
    }

    public CellState getCell(Coordinate c) {
        return grid[c.getRow()][c.getCol()];
    }

    public List<Ship> getShips() {
        return Collections.unmodifiableList(ships);
    }

    /** Platziert die komplette klassische Flotte zuf\u00e4llig. */
    public void placeFleetRandomly() {
        for (int i = 0; i < FLEET_LENGTHS.length; i++) {
            placeShipRandomly(FLEET_NAMES[i], FLEET_LENGTHS[i]);
        }
    }

    /** Platziert ein einzelnes Schiff an einer zuf\u00e4lligen freien Position. */
    public void placeShipRandomly(String name, int length) {
        while (true) {
            boolean horizontal = random.nextBoolean();
            int row = random.nextInt(SIZE);
            int col = random.nextInt(SIZE);
            int dr = horizontal ? 0 : 1;
            int dc = horizontal ? 1 : 0;
            if (row + dr * (length - 1) >= SIZE || col + dc * (length - 1) >= SIZE) {
                continue;
            }
            try {
                placeShip(name, new Coordinate(row, col), length, horizontal);
                return;
            } catch (IllegalStateException overlapping) {
                // Position war belegt, neue Position w\u00e4hlen
            }
        }
    }

    /**
     * Platziert ein Schiff manuell.
     *
     * @param horizontal true = waagerecht (nach rechts), false = senkrecht (nach unten)
     */
    public void placeShip(String name, Coordinate start, int length, boolean horizontal) {
        if (length < 1) {
            throw new IllegalArgumentException("L\u00e4nge muss mindestens 1 sein.");
        }
        int dr = horizontal ? 0 : 1;
        int dc = horizontal ? 1 : 0;
        List<Coordinate> cells = new ArrayList<>();
        for (int i = 0; i < length; i++) {
            Coordinate c = new Coordinate(start.getRow() + dr * i, start.getCol() + dc * i);
            if (grid[c.getRow()][c.getCol()] != CellState.WATER) {
                throw new IllegalStateException("Feld bereits belegt: " + c);
            }
            cells.add(c);
        }
        for (Coordinate c : cells) {
            grid[c.getRow()][c.getCol()] = CellState.SHIP;
        }
        ships.add(new Ship(name, cells));
    }

    /** F\u00fchrt einen Schuss auf dieses Spielfeld aus. */
    public ShotResult shoot(Coordinate c) {
        CellState state = grid[c.getRow()][c.getCol()];
        switch (state) {
            case HIT:
            case MISS:
                return ShotResult.ALREADY_SHOT;
            case SHIP:
                grid[c.getRow()][c.getCol()] = CellState.HIT;
                Ship ship = getShipAt(c);
                return ship.registerHit() ? ShotResult.SUNK : ShotResult.HIT;
            case WATER:
            default:
                grid[c.getRow()][c.getCol()] = CellState.MISS;
                return ShotResult.MISS;
        }
    }

    /** Liefert das Schiff auf dem Feld, oder null wenn dort keines liegt. */
    public Ship getShipAt(Coordinate c) {
        for (Ship s : ships) {
            if (s.occupies(c)) {
                return s;
            }
        }
        return null;
    }

    public boolean allShipsSunk() {
        if (ships.isEmpty()) {
            return false;
        }
        for (Ship s : ships) {
            if (!s.isSunk()) {
                return false;
            }
        }
        return true;
    }
}
