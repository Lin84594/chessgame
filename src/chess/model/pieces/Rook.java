package chess.model.pieces;

public class Rook extends Piece {
    public Rook(boolean w) { super(w, PieceType.ROOK); }

    public boolean isValidMove(int fr, int fc, int tr, int tc, Piece[][] b) {
        if (fr != tr && fc != tc) return false; // straight lines only
        int rd = Integer.compare(tr, fr), cd = Integer.compare(tc, fc);
        int r = fr + rd, c = fc + cd;
        while (r != tr || c != tc) {
            if (b[r][c] != null) return false;
            r += rd; c += cd;
        }
        Piece t = b[tr][tc];
        return t == null || t.isWhite() != white;
    }
}
