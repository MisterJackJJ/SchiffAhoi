package de.schiffahoi.game;

import de.schiffahoi.model.Board;
import de.schiffahoi.model.CellState;
import de.schiffahoi.model.Coordinate;
import de.schiffahoi.model.ShotResult;
import de.schiffahoi.ui.ConsoleUI;

import java.util.Random;

/**
 * Spielschleife: Der Spieler schie\u00dft abwechselnd mit dem Computer,
 * bis eine der beiden Flotten vollst\u00e4ndig versenkt ist.
 */
public final class Game {

    private final Board playerBoard = new Board();
    private final Board computerBoard = new Board();
    private final Random random = new Random();
    private final ConsoleUI ui;

    public Game(ConsoleUI ui) {
        this.ui = ui;
    }

    public void start() {
        playerBoard.placeFleetRandomly();
        computerBoard.placeFleetRandomly();
        ui.showWelcome();

        while (true) {
            ui.printBoards(playerBoard, computerBoard);

            playerShoot();
            if (computerBoard.allShipsSunk()) {
                ui.printBoards(playerBoard, computerBoard);
                ui.showWin(true);
                return;
            }

            computerShoot();
            if (playerBoard.allShipsSunk()) {
                ui.printBoards(playerBoard, computerBoard);
                ui.showWin(false);
                return;
            }
        }
    }

    /** Fragt den Spieler nach einem Ziel und feuert, bis ein neues Feld getroffen wird. */
    private void playerShoot() {
        while (true) {
            Coordinate target = ui.askPlayerShot();
            ShotResult result = computerBoard.shoot(target);
            ui.showShotResult(target, result, computerBoard.getShipAt(target));
            if (result != ShotResult.ALREADY_SHOT) {
                return;
            }
        }
    }

    /** Der Computer schie\u00dft auf ein noch nicht beschossenes Feld des Spielers. */
    private void computerShoot() {
        Coordinate target = randomUnshotCell(playerBoard);
        ShotResult result = playerBoard.shoot(target);
        ui.showComputerShot(target, result, playerBoard.getShipAt(target));
    }

    private Coordinate randomUnshotCell(Board board) {
        while (true) {
            Coordinate c = new Coordinate(random.nextInt(Board.SIZE), random.nextInt(Board.SIZE));
            CellState state = board.getCell(c);
            if (state == CellState.WATER || state == CellState.SHIP) {
                return c;
            }
        }
    }
}
