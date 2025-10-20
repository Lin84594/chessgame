package chess.model;

/** Represents a player in the chess game. */
public class Player {
    private final String name;
    private final boolean isWhite;

    public Player(String name, boolean isWhite) {
        this.name = name;
        this.isWhite = isWhite;
    }

    public String getName() { return name; }
    public boolean isWhite() { return isWhite; }

    @Override
    public String toString() {
        return name + (isWhite ? " (White)" : " (Black)");
    }
}
