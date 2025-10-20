package chess.model.pieces;

public class King extends Piece {
    public King(boolean w) { super(w, PieceType.KING); }

    public boolean isValidMove(int fr, int fc, int tr, int tc, Piece[][] b) {
        int dr = Math.abs(tr - fr), dc = Math.abs(tc - fc);

        // 普通一格移动
        if (dr <= 1 && dc <= 1) {
            Piece t = b[tr][tc];
            return t == null || t.isWhite() != white;
        }

        // 👑 王车易位 (Castling)
        if (dr == 0 && dc == 2) {
            int row = fr;
            boolean kingSide = (tc > fc);
            int rookCol = kingSide ? 7 : 0;
            Piece rook = b[row][rookCol];
            if (rook == null || rook.getType() != PieceType.ROOK || rook.isWhite() != white)
                return false;

            // 中间路径必须为空
            int step = kingSide ? 1 : -1;
            for (int c = fc + step; c != rookCol; c += step) {
                if (b[row][c] != null) return false;
            }
            return true;
        }

        return false;
    }
}
