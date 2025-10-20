package chess.model.pieces;

/** Base class for all chess pieces. */
public abstract class Piece {
    protected final boolean white;
    protected final PieceType type;

    public Piece(boolean white, PieceType type) {
        this.white = white;
        this.type = type;
    }

    public boolean isWhite() { return white; }
    public PieceType getType() { return type; }

    @Override
    public String toString() {
        switch (type) {
            case PAWN:   return white ? "♙" : "♟";
            case ROOK:   return white ? "♖" : "♜";
            case KNIGHT: return white ? "♘" : "♞";
            case BISHOP: return white ? "♗" : "♝";
            case QUEEN:  return white ? "♕" : "♛";
            case KING:   return white ? "♔" : "♚";
            default:     return "?";
        }
    }

    /** Validate move from (fr,fc) to (tr,tc) on board b (8x8). */
    public abstract boolean isValidMove(int fr, int fc, int tr, int tc, Piece[][] b);
}
