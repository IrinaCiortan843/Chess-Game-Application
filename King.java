package first_step;

import java.util.ArrayList;
import java.util.List;

public class King extends Piece{
    public King(Colors color, Position pos)
    {
        super(color, pos);
    }
    public boolean checkForCheck(Board board, Position kingPosition)
    {
        List<Position> checkmoves=this.getPossibleMoves(board);
        if ( checkmoves.contains(kingPosition)==true )
        {
            return true;// daca e true insamna ca nu pot muta acolo
        }
        return false;//daca e false e ok !!
    }
    public List<Position> getPossibleMoves(Board board){
        List<Position> moves = new ArrayList<>();

        char currentX=this.pos.getX();
        int currentY=this.pos.getY();

        int[] yDir={1, 1, 0, -1, -1, -1,  0,  1};
        int[] xDir={0, 1, 1,  1,  0, -1, -1, -1};
        for ( int i=0 ; i<=7; i++ )
        {
            char newX=(char)(currentX+xDir[i]);
            int newY=currentY+yDir[i];

            if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H')// daca e valida
            {
                Position pos=new Position(newX, newY);
                Piece piece1=board.getPiece(pos);// unde vr sa ma duc

                if ( piece1 == null  ) {// daca nu e nmc e ok
                    moves.add(pos);     // adaug in lista
                }
                else if ( piece1.getColor()!=this.color )
                {// daca e prey adaug si dupa ies
                    moves.add(pos);
                }

            }
        }
        return moves;
    }
    public char type(){
        return 'K';
    }
}
