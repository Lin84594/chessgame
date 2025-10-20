package chess.model.pieces;

public class Knight extends Piece {
    public Knight(boolean w) { super(w, PieceType.KNIGHT); }

    public boolean isValidMove(int fr, int fc, int tr, int tc, Piece[][] b) {
        int dr = Math.abs(tr - fr), dc = Math.abs(tc - fc);
        if (!((dr == 2 && dc == 1) || (dr == 1 && dc == 2))) return false;
        Piece t = b[tr][tc];
        return t == null || t.isWhite() != white;
    }
}
