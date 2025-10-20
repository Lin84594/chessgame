package chess.model;

import chess.model.pieces.Piece;
import chess.model.pieces.PieceType;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {
    @Test
    void testInitialSetupHasKings() {
        Board board = new Board();
        Piece[][] grid = board.getBoard();

        boolean whiteKing = false;
        boolean blackKing = false;

        for (Piece[] row : grid) {
            for (Piece p : row) {
                if (p != null && p.getType() == PieceType.KING) {
                    if (p.isWhite()) whiteKing = true;
                    else blackKing = true;
                }
            }
        }

        assertTrue(whiteKing, "White king should exist at start");
        assertTrue(blackKing, "Black king should exist at start");
    }
}
