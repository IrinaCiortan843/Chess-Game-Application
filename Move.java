package first_step;

public class Move {
    private Colors moveColor;
    private Position from;
    private Position to;
    private Piece prey;
    public Move( Colors moveColor, Position from, Position to , Piece prey)
    {
        this.moveColor=moveColor;
        this.from=from;
        this.to=to;
        this.prey=prey;
    }

    public Position getFrom() {
        return from;
    }

    public Position getTo() {
        return to;
    }

    public Piece getPrey() {
        return prey;
    }

    public Colors getMoveColor() {
        return moveColor;
    }
}
