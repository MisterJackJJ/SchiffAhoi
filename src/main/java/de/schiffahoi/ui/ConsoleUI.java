package de.schiffahoi.ui;

import de.schiffahoi.model.Board;
import de.schiffahoi.model.CellState;
import de.schiffahoi.model.Coordinate;
import de.schiffahoi.model.Ship;
import de.schiffahoi.model.ShotResult;

import java.util.Scanner;

/** Konsolen-Ausgabe und -Eingabe f\u00fcr das Spiel. */
public final class ConsoleUI {

    private final Scanner scanner = new Scanner(System.in);

    public void showWelcome() {
        System.out.println("==================================");
        System.out.println("   Willkommen bei SchiffAhoi!");
        System.out.println("==================================");
        System.out.println("Schiffe versenken gegen den Computer.");
        System.out.println("Koordinaten eingeben, z. B. A1, C7 oder J10.");
        System.out.println();
    }

    /** Zeigt das eigene Feld (mit Schiffen) und das gegnerische Feld (verdeckt). */
    public void printBoards(Board own, Board enemy) {
        System.out.println("Dein Spielfeld                 gegnerisches Spielfeld");
        System.out.println("   1 2 3 4 5 6 7 8 9 10          1 2 3 4 5 6 7 8 9 10");
        for (int r = 0; r < Board.SIZE; r++) {
            StringBuilder line = new StringBuilder();
            line.append((char) ('A' + r)).append(' ');
            for (int c = 0; c < Board.SIZE; c++) {
                line.append(symbol(own.getCell(new Coordinate(r, c)))).append(' ');
            }
            line.append("   ");
            line.append((char) ('A' + r)).append(' ');
            for (int c = 0; c < Board.SIZE; c++) {
                line.append(hiddenSymbol(enemy.getCell(new Coordinate(r, c)))).append(' ');
            }
            System.out.println(line);
        }
        System.out.println("Legende: ~ Wasser   S Schiff   X Treffer   o daneben");
        System.out.println();
    }

    /** Fragt so lange nach, bis eine g\u00fcltige Koordinate eingegeben wurde. */
    public Coordinate askPlayerShot() {
        while (true) {
            System.out.print("Dein Schuss (z. B. B4): ");
            String line = scanner.nextLine();
            try {
                return Coordinate.parse(line);
            } catch (IllegalArgumentException e) {
                System.out.println("Ung\u00fcltige Eingabe: " + e.getMessage());
            }
        }
    }

    public void showShotResult(Coordinate c, ShotResult result, Ship ship) {
        switch (result) {
            case HIT:
                System.out.println(c + ": Treffer!");
                break;
            case SUNK:
                System.out.println(c + ": Treffer! " + shipName(ship) + " versenkt!");
                break;
            case MISS:
                System.out.println(c + ": Wasser.");
                break;
            case ALREADY_SHOT:
                System.out.println(c + ": Dort wurde schon geschossen, bitte neues Feld w\u00e4hlen.");
                break;
            default:
                break;
        }
    }

    public void showComputerShot(Coordinate c, ShotResult result, Ship ship) {
        switch (result) {
            case HIT:
                System.out.println("Computer schie\u00dft auf " + c + ": Treffer!");
                break;
            case SUNK:
                System.out.println("Computer schie\u00dft auf " + c + ": Treffer! Dein " + shipName(ship) + " ist versenkt!");
                break;
            case MISS:
                System.out.println("Computer schie\u00dft auf " + c + ": Wasser.");
                break;
            default:
                break;
        }
    }

    public void showWin(boolean playerWon) {
        if (playerWon) {
            System.out.println();
            System.out.println("*** Du hast gewonnen! Alle gegnerischen Schiffe sind versenkt. ***");
        } else {
            System.out.println();
            System.out.println("*** Der Computer hat gewonnen. Viel Gl\u00fcck beim n\u00e4chsten Mal! ***");
        }
    }

    private String shipName(Ship ship) {
        return ship != null ? ship.getName() : "Schiff";
    }

    private char symbol(CellState state) {
        switch (state) {
            case SHIP:
                return 'S';
            case HIT:
                return 'X';
            case MISS:
                return 'o';
            case WATER:
            default:
                return '~';
        }
    }

    /** Auf dem gegnerischen Feld werden ungetroffene Schiffe als Wasser angezeigt. */
    private char hiddenSymbol(CellState state) {
        return state == CellState.SHIP ? '~' : symbol(state);
    }
}
