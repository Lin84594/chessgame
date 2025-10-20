package chess;

import chess.controller.GameController;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Welcome to Java Console Chess ===");
        System.out.print("Enter White player's name: ");
        String white = sc.nextLine();
        System.out.print("Enter Black player's name: ");
        String black = sc.nextLine();

        GameController game = new GameController(white, black);
        game.startGame();
    }
}

