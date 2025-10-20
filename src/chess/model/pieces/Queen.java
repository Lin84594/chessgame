package chess.model.pieces;

public class Queen extends Piece {
    public Queen(boolean w) { super(w, PieceType.QUEEN); }

    public boolean isValidMove(int fr, int fc, int tr, int tc, Piece[][] b) {
        // like rook
        if (fr == tr || fc == tc) return new Rook(white).isValidMove(fr, fc, tr, tc, b);
        // like bishop
        if (Math.abs(tr - fr) == Math.abs(tc - fc)) return new Bishop(white).isValidMove(fr, fc, tr, tc, b);
        return false;
    }
}
