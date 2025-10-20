package chess.controller;

import chess.model.Board;
import chess.model.Player;

import java.util.Locale;
import java.util.Scanner;

/**
 * ✅ Final GameController version
 * Implements:
 *  - Player turn control
 *  - Move validation
 *  - Undo command
 *  - Check detection prompt
 *  - Simplified win condition
 */
public class GameController {
    private final Board board;
    private final Player whitePlayer;
    private final Player blackPlayer;
    private Player currentPlayer;
    private final Scanner scanner = new Scanner(System.in);

    public GameController(String whiteName, String blackName) {
        this.whitePlayer = new Player(whiteName, true);
        this.blackPlayer = new Player(blackName, false);
        this.currentPlayer = whitePlayer;
        this.board = new Board();
    }

    /** 🎮 Interactive loop for human-vs-human play */
    public void startGame() {
        System.out.println("\n=== Java Console Chess ===");
        System.out.printf("White: %s | Black: %s\n", whitePlayer, blackPlayer);
        System.out.println("Commands: e2e4 (move), undo, help, quit\n");

        while (true) {
            board.printBoard();
            System.out.printf("%s's move > ", currentPlayer.getName());
            String input = scanner.nextLine().trim().toLowerCase(Locale.ROOT);

            // ===== Commands =====
            if (input.equals("quit")) {
                System.out.println("Game ended by user.");
                break;
            }
            if (input.equals("help")) {
                System.out.println("Commands: e2e4 (move), undo, help, quit");
                continue;
            }
            if (input.equals("undo")) {
                if (board.undoMove()) {
                    switchTurn(); // revert turn
                } else {
                    System.out.println("❌ No moves to undo!");
                }
                continue;
            }

            // ===== Movement =====
            if (input.length() == 4 && input.matches("[a-h][1-8][a-h][1-8]")) {
                boolean success = board.makeMove(input, currentPlayer.isWhite());
                if (!success) {
                    System.out.println("❌ Invalid move. Try again.");
                    continue;
                }

                // Check for win
                if (board.isKingCaptured(!currentPlayer.isWhite())) {
                    board.printBoard();
                    System.out.printf("🏆 %s wins! The opponent's King was captured.\n", currentPlayer.getName());
                    break;
                }

                // ⚠️ Check Detection Prompt
                if (board.isKingInCheck(!currentPlayer.isWhite())) {
                    System.out.println("⚠️  " + (currentPlayer.isWhite() ? "Black" : "White") + " King is in CHECK!");
                }

                switchTurn();
            } else {
                System.out.println("Invalid command. Example: e2e4 (or 'help')");
            }
        }
    }

    /** 🧪 Script-mode for testing */
    public String playScript(String... moves) {
        currentPlayer = whitePlayer;
        for (int i = 0; i < moves.length; i++) {
            String mv = moves[i].toLowerCase(Locale.ROOT);
            if (!(mv.length() == 4 && mv.matches("[a-h][1-8][a-h][1-8]"))) {
                return "Invalid command at index " + i + ": " + mv;
            }
            if (!board.makeMove(mv, currentPlayer.isWhite())) {
                return "Illegal move at index " + i + ": " + mv;
            }
            if (board.isKingCaptured(!currentPlayer.isWhite())) {
                return currentPlayer.isWhite() ? "White" : "Black";
            }
            switchTurn();
        }
        return "No winner";
    }

    private void switchTurn() {
        currentPlayer = (currentPlayer == whitePlayer) ? blackPlayer : whitePlayer;
    }

    // For test access
    public Board getBoard() { return board; }
}
