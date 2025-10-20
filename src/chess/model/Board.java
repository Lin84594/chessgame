package chess.model;

import chess.model.pieces.*;
import java.util.*;

/**
 * ✅ Simplified & stable Board class
 * Features:
 *  - Pawn Promotion
 *  - Castling
 *  - Check detection
 *  - Undo move
 *  - Simplified win condition (capture the King)
 *
 * ❌ Removed En Passant logic for stability
 */
public class Board {
    private Piece[][] board = new Piece[8][8];
    private Deque<Piece[][]> history = new ArrayDeque<>();
    private Deque<String> moveStack = new ArrayDeque<>();

    public Board() {
        setup();
    }

    /** Initialize standard chess setup */
    private void setup() {
        // White pieces (bottom)
        board[0][0] = new Rook(true);   board[0][1] = new Knight(true);
        board[0][2] = new Bishop(true); board[0][3] = new Queen(true);
        board[0][4] = new King(true);   board[0][5] = new Bishop(true);
        board[0][6] = new Knight(true); board[0][7] = new Rook(true);
        for (int c = 0; c < 8; c++) board[1][c] = new Pawn(true);

        // Empty middle squares
        for (int r = 2; r <= 5; r++)
            for (int c = 0; c < 8; c++)
                board[r][c] = null;

        // Black pieces (top)
        board[7][0] = new Rook(false);  board[7][1] = new Knight(false);
        board[7][2] = new Bishop(false);board[7][3] = new Queen(false);
        board[7][4] = new King(false);  board[7][5] = new Bishop(false);
        board[7][6] = new Knight(false);board[7][7] = new Rook(false);
        for (int c = 0; c < 8; c++) board[6][c] = new Pawn(false);
    }

    // ===============================
    // 🎨 Board printing
    // ===============================
    public void printBoard() {
        final String RESET = "\u001B[0m";
        final String WHITE_PIECE = "\u001B[97m";
        final String BLACK_PIECE = "\u001B[93m";

        System.out.println();
        System.out.println("       a     b     c     d     e     f     g     h");
        System.out.println("   +---------------------------------------------+");

        for (int r = 7; r >= 0; r--) {
            System.out.printf(" %d |", (r + 1));
            for (int c = 0; c < 8; c++) {
                Piece p = board[r][c];
                boolean hasPiece = (p != null);
                String symbol = "*";
                if (hasPiece) {
                    symbol = (p.isWhite() ? WHITE_PIECE : BLACK_PIECE) + p.toString() + RESET;
                }
                System.out.print(cell(symbol, hasPiece));
            }
            System.out.printf(" |%2d%n", (r + 1));
        }

        System.out.println("   +---------------------------------------------+");
        System.out.println("       a     b     c     d     e     f     g     h");
        System.out.println();
    }

    private String cell(String symbol, boolean hasPiece) {
        final String LEFT = " ";
        final String RIGHT_FOR_PIECE = "  ";
        final String RIGHT_FOR_DOT   = "   ";
        return hasPiece ? LEFT + symbol + RIGHT_FOR_PIECE : LEFT + symbol + RIGHT_FOR_DOT;
    }

    private boolean inBounds(int r, int c) {
        return r >= 0 && r < 8 && c >= 0 && c < 8;
    }

    // ===============================
    // ♟️ Game logic section
    // ===============================

    /** Check if a given color's king is in check */
    public boolean isKingInCheck(boolean white) {
        int kingRow = -1, kingCol = -1;

        // find the king
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = board[r][c];
                if (p != null && p.getType() == PieceType.KING && p.isWhite() == white) {
                    kingRow = r;
                    kingCol = c;
                    break;
                }
            }
        }
        if (kingRow == -1) return false;

        // check if any enemy piece can attack it
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = board[r][c];
                if (p != null && p.isWhite() != white) {
                    if (p.isValidMove(r, c, kingRow, kingCol, board)) return true;
                }
            }
        }
        return false;
    }

    /** Handle a move like "e2e4". Validates piece ownership and legality. */
    public boolean makeMove(String mv, boolean isWhiteTurn) {
        if (mv == null || mv.length() != 4) return false;
        int fromCol = mv.charAt(0) - 'a';
        int fromRow = mv.charAt(1) - '1';
        int toCol = mv.charAt(2) - 'a';
        int toRow = mv.charAt(3) - '1';
        if (!inBounds(fromRow, fromCol) || !inBounds(toRow, toCol)) return false;

        Piece p = board[fromRow][fromCol];
        if (p == null || p.isWhite() != isWhiteTurn) return false;
        if (!p.isValidMove(fromRow, fromCol, toRow, toCol, board)) return false;

        // save history
        history.push(copyBoard());

        Piece captured = board[toRow][toCol];
        board[toRow][toCol] = p;
        board[fromRow][fromCol] = null;

        // ✅ Prevent moving into check
        if (isKingInCheck(isWhiteTurn)) {
            board[fromRow][fromCol] = p;
            board[toRow][toCol] = captured;
            history.pop();
            System.out.println("❌ Move leaves your King in check!");
            return false;
        }

        // 👑 Castling
        if (p.getType() == PieceType.KING && Math.abs(toCol - fromCol) == 2) {
            int row = fromRow;
            boolean kingSide = (toCol > fromCol);
            int rookFrom = kingSide ? 7 : 0;
            int rookTo = kingSide ? toCol - 1 : toCol + 1;
            Piece rook = board[row][rookFrom];
            if (rook != null && rook.getType() == PieceType.ROOK) {
                board[row][rookTo] = rook;
                board[row][rookFrom] = null;
                System.out.println("🏰 Castling performed!");
            }
        }

        // ♕ Pawn promotion
        if (p.getType() == PieceType.PAWN) {
            if ((p.isWhite() && toRow == 7) || (!p.isWhite() && toRow == 0)) {
                System.out.println("♕ Pawn promotion! Automatically promoted to Queen.");
                board[toRow][toCol] = new Queen(p.isWhite());
            }
        }

        moveStack.push(mv);
        return true;
    }

    /** Simplified win condition — King captured */
    public boolean isKingCaptured(boolean white) {
        for (int r = 0; r < 8; r++)
            for (int c = 0; c < 8; c++)
                if (board[r][c] != null &&
                        board[r][c].getType() == PieceType.KING &&
                        board[r][c].isWhite() == white)
                    return false;
        return true;
    }

    /** Undo last move */
    public boolean undoMove() {
        if (history.isEmpty()) return false;
        board = history.pop();
        System.out.println("↩️  Move undone.");
        return true;
    }

    /** Deep copy current board */
    private Piece[][] copyBoard() {
        Piece[][] copy = new Piece[8][8];
        for (int r = 0; r < 8; r++)
            for (int c = 0; c < 8; c++)
                copy[r][c] = board[r][c];
        return copy;
    }

    // === Accessors ===
    public Piece[][] getBoard() { return board; }
}
