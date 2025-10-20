package chess.model.pieces;

public class Pawn extends Piece {
    public Pawn(boolean w) { super(w, PieceType.PAWN); }

    public boolean isValidMove(int fr, int fc, int tr, int tc, Piece[][] b) {
        int d = white ? 1 : -1;
        int start = white ? 1 : 6;
        Piece t = b[tr][tc];

        // Forward move
        if (fc == tc && tr - fr == d && t == null) return true;

        // Double step from start (no jump)
        if (fc == tc && fr == start && tr - fr == 2 * d && b[fr + d][fc] == null && t == null) return true;

        // Capture diagonally (normal)
        if (Math.abs(tc - fc) == 1 && tr - fr == d && t != null && t.isWhite() != white) return true;

        // En Passant 由 Board 控制，因此 Pawn 不在此验证
        return false;
    }
}
