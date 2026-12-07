package de.schiffahoi;

import de.schiffahoi.game.Game;
import de.schiffahoi.ui.ConsoleUI;

/** Einstiegspunkt: startet eine Partie gegen den Computer. */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        new Game(new ConsoleUI()).start();
    }
}
