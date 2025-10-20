package chess.model;

import chess.model.pieces.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PieceTest {

    @Test
    void testPawnValidMoves() {
        Piece[][] board = new Piece[8][8];
        Pawn whitePawn = new Pawn(true);
        Pawn blackPawn = new Pawn(false);

        board[1][0] = whitePawn;
        board[6][0] = blackPawn;

        assertTrue(whitePawn.isValidMove(1, 0, 2, 0, board), "White pawn moves 1 forward");
        assertTrue(whitePawn.isValidMove(1, 0, 3, 0, board), "White pawn moves 2 forward from start");
        assertTrue(blackPawn.isValidMove(6, 0, 5, 0, board), "Black pawn moves 1 forward");
        assertTrue(blackPawn.isValidMove(6, 0, 4, 0, board), "Black pawn moves 2 forward from start");
    }

    @Test
    void testKnightLShapeMove() {
        Piece[][] board = new Piece[8][8];
        Knight k = new Knight(true);
        board[4][4] = k;

        assertTrue(k.isValidMove(4, 4, 6, 5, board), "Knight should move L-shape");
        assertFalse(k.isValidMove(4, 4, 5, 5, board), "Knight cannot move diagonally 1 step");
    }

    @Test
    void testBishopDiagonalMove() {
        Piece[][] board = new Piece[8][8];
        Bishop b = new Bishop(true);
        board[3][3] = b;

        assertTrue(b.isValidMove(3, 3, 6, 6, board), "Bishop can move diagonally");
        assertFalse(b.isValidMove(3, 3, 3, 5, board), "Bishop cannot move straight");
    }

    @Test
    void testRookStraightMove() {
        Piece[][] board = new Piece[8][8];
        Rook r = new Rook(true);
        board[3][3] = r;

        assertTrue(r.isValidMove(3, 3, 3, 7, board), "Rook can move horizontally");
        assertFalse(r.isValidMove(3, 3, 4, 4, board), "Rook cannot move diagonally");
    }

    @Test
    void testQueenMove() {
        Piece[][] board = new Piece[8][8];
        Queen q = new Queen(true);
        board[3][3] = q;

        assertTrue(q.isValidMove(3, 3, 6, 3, board), "Queen moves vertically");
        assertTrue(q.isValidMove(3, 3, 6, 6, board), "Queen moves diagonally");
        assertFalse(q.isValidMove(3, 3, 5, 4, board), "Queen invalid move");
    }

    @Test
    void testKingOneStepMove() {
        Piece[][] board = new Piece[8][8];
        King k = new King(true);
        board[4][4] = k;

        assertTrue(k.isValidMove(4, 4, 5, 5, board), "King can move one step diagonally");
        assertFalse(k.isValidMove(4, 4, 6, 6, board), "King cannot move more than one step");
    }
}
