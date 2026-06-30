package first_step;
import java.util.List;

public abstract class Piece implements ChessPiece {
    protected Colors color;
    protected Position pos;
    public Piece(Colors color, Position pos)
    {
        this.color=color;
        this.pos=pos;
    }
    public Colors getColor()
    {
        return this.color;
    }
    public Position getPosition()
    {
        return this.pos;
    }
    public void setPosition(Position position)
    {// steaza noua poztie
        this.pos=position;
    }
    public abstract boolean checkForCheck(Board board, Position kingPosition);
    public abstract List<Position> getPossibleMoves(Board board);
    public abstract char type();
}
