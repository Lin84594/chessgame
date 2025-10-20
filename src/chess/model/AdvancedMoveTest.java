package chess.model;

import chess.model.pieces.PieceType;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * ✅ AdvancedMoveTest (Final)
 * Covers:
 *  - Castling
 *  - Pawn Promotion
 *  - Undo Move
 */
public class AdvancedMoveTest {

    /** ♔ 王车易位（Castling） */
    @Test
    void testCastling() {
        Board board = new Board();

        // 清空国王与车之间的格子 (f1, g1)
        board.getBoard()[0][5] = null;
        board.getBoard()[0][6] = null;

        // 执行 e1→g1 王车易位
        boolean result = board.makeMove("e1g1", true);

        assertTrue(result, "White should be able to castle kingside");
        assertEquals(PieceType.KING, board.getBoard()[0][6].getType(), "King should move to g1");
        assertEquals(PieceType.ROOK, board.getBoard()[0][5].getType(), "Rook should move to f1");
        System.out.println("🏰 Castling performed!");
    }

    /** ♕ 兵升变（Pawn Promotion） */
    @Test
    void testPawnPromotion() {
        Board board = new Board();

        // 清空棋盘
        for (int r = 0; r < 8; r++)
            for (int c = 0; c < 8; c++)
                board.getBoard()[r][c] = null;

        // 放置一个白兵在 a7
        board.getBoard()[6][0] = new chess.model.pieces.Pawn(true);

        // 白兵移动到 a8，自动升变
        boolean result = board.makeMove("a7a8", true);

        assertTrue(result, "Pawn should move to last rank");
        assertNotNull(board.getBoard()[7][0], "Pawn should be replaced by a new piece");
        assertEquals(PieceType.QUEEN, board.getBoard()[7][0].getType(), "Pawn should promote to Queen");
        System.out.println("♕ Pawn promotion! Automatically promoted to Queen.");
    }

    /** ↩️ 悔棋功能测试（Undo Move） */
    @Test
    void testUndoMove() {
        Board board = new Board();

        // 白兵 e2→e4
        boolean firstMove = board.makeMove("e2e4", true);
        assertTrue(firstMove, "First move should succeed");
        assertNotNull(board.getBoard()[3][4], "Pawn should be on e4 after move");

        // 执行悔棋
        boolean undone = board.undoMove();
        assertTrue(undone, "Undo should succeed");
        assertNotNull(board.getBoard()[1][4], "Pawn should return to e2 after undo");
        System.out.println("↩️ Undo move successful!");
    }
}
