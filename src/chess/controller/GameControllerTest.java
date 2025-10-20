package chess.controller;

import chess.model.Board;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * ✅ Tests for GameController (non-interactive parts)
 * This test focuses on verifying script mode and initialization.
 */
public class GameControllerTest {

    /** ✅ 测试棋局初始化是否正常 */
    @Test
    void testGameInitialization() {
        GameController gc = new GameController("Alice", "Bob");
        assertNotNull(gc.getBoard(), "Board should be initialized");
    }

    /** ✅ 测试playScript能按顺序执行合法移动 */
    @Test
    void testPlayScriptValidMoves() {
        GameController gc = new GameController("Alice", "Bob");

        // 模拟几个合法移动
        String result = gc.playScript("e2e4", "e7e5", "g1f3", "b8c6");

        assertEquals("No winner", result, "Game should continue if no king is captured");
    }

    /** ✅ 测试非法指令（例如长度错误） */
    @Test
    void testPlayScriptInvalidCommand() {
        GameController gc = new GameController("Alice", "Bob");

        String result = gc.playScript("e2e4", "badMove");
        assertTrue(result.startsWith("Invalid command"), "Should detect invalid commands");
    }

    /** ✅ 测试不合法移动（例如走不了的棋） */
    @Test
    void testPlayScriptIllegalMove() {
        GameController gc = new GameController("Alice", "Bob");

        // 例如直接移动不存在的棋
        String result = gc.playScript("e2e5");
        assertTrue(result.startsWith("Illegal move"), "Should detect illegal moves");
    }

    /** ✅ 模拟吃掉国王时游戏结束 */
    @Test
    void testGameEndsWhenKingCaptured() {
        GameController gc = new GameController("Alice", "Bob");
        Board board = gc.getBoard();

        // 模拟吃掉黑王
        board.getBoard()[7][4] = null;

        String result = gc.playScript("a2a3"); // 触发检测
        assertTrue(result.equals("White") || result.equals("Black"), "One side should win when a King is missing");
    }
}
