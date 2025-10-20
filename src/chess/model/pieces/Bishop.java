package chess.model.pieces;

public class Bishop extends Piece {
    public Bishop(boolean w) { super(w, PieceType.BISHOP); }

    public boolean isValidMove(int fr, int fc, int tr, int tc, Piece[][] b) {
        int dr = Math.abs(tr - fr), dc = Math.abs(tc - fc);
        if (dr != dc) return false;
        int rd = Integer.compare(tr, fr), cd = Integer.compare(tc, fc);
        int r = fr + rd, c = fc + cd;
        while (r != tr && c != tc) {
            if (b[r][c] != null) return false;
            r += rd; c += cd;
        }
        Piece t = b[tr][tc];
        return t == null || t.isWhite() != white;
    }
}
