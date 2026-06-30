package first_step;

import java.util.ArrayList;
import java.util.List;

public class Queen extends Piece{
    public Queen( Colors color, Position pos)
    {
        super(color, pos);
    }
    public boolean checkForCheck(Board board, Position kingPosition)
    {
        List<Position> checkmoves=this.getPossibleMoves(board);
        if ( checkmoves.contains(kingPosition)==true )
        {
            return true;
        }
        return false;
    }
    public List<Position> getPossibleMoves(Board board){
        List<Position> moves= new ArrayList<Position>();

        char currentX=this.pos.getX();// x-curent rook
        int currentY=this.pos.getY();// y-curent rook

        char newX=currentX;
        int newY=currentY;

        for ( int i=1; i<=7; i++ )//spre NORD
        {
            newY=currentY+i;
            if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H')// daca e valida
            {
                Position pos=new Position(newX, newY);
                Piece piece1=board.getPiece(pos);// unde vr sa ma duc

                if ( piece1 == null  ) {// daca nu e nmc e ok
                    moves.add(pos);     // adaug in lista
                    continue;           // si merg mai departe
                }
                else if ( piece1.getColor()!=this.color )
                {// daca e prey adaug si dupa ies
                    moves.add(pos);
                    break;
                }
                else if ( piece1.getColor()==this.color ) {
                    break; // daca e de culoarea mea ma opresc
                }
            }else{// daca sunt in afara tablei ies
                break;
            }
        }

        for ( int i=1; i<=7; i++ )//spre SUD
        {
            newY=currentY-i;
            if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H')// daca e valida
            {
                Position pos=new Position(newX, newY);
                Piece piece1=board.getPiece(pos);// unde vr sa ma duc

                if ( piece1 == null  ) {// daca nu e nmc e ok
                    moves.add(pos);     // adaug in lista
                    continue;           // si merg mai departe
                }
                else if ( piece1.getColor()!=this.color )
                {// daca e prey adaug si dupa ies
                    moves.add(pos);
                    break;
                }
                else if ( piece1.getColor()==this.color ) {
                    break; // daca e de culoarea mea ma opresc
                }
            }else{// daca sunt in afara tablei ies
                break;
            }
        }

        for ( int i=1; i<=7; i++ )//spre EST
        {
            newX=(char)(currentX+i);
            newY=currentY;

            if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H')// daca e valida
            {
                Position pos=new Position(newX, newY);
                Piece piece1=board.getPiece(pos);// unde vr sa ma duc

                if ( piece1 == null  ) {// daca nu e nmc e ok
                    moves.add(pos);     // adaug in lista
                    continue;           // si merg mai departe
                }
                else if ( piece1.getColor()!=this.color )
                {// daca e prey adaug si dupa ies
                    moves.add(pos);
                    break;
                }
                else if ( piece1.getColor()==this.color ) {
                    break; // daca e de culoarea mea ma opresc
                }
            }else{// daca sunt in afara tablei ies
                break;
            }
        }
        for ( int i=1; i<=7; i++ )//spre VEST
        {
            newX=(char) (currentX-i);
            newY=currentY;

            if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H')// daca e valida
            {
                Position pos=new Position(newX, newY);
                Piece piece1=board.getPiece(pos);// unde vr sa ma duc

                if ( piece1 == null  ) {// daca nu e nmc e ok
                    moves.add(pos);     // adaug in lista
                    continue;           // si merg mai departe
                }
                else if ( piece1.getColor()!=this.color )
                {// daca e prey adaug si dupa ies
                    moves.add(pos);
                    break;
                }
                else if ( piece1.getColor()==this.color ) {
                    break; // daca e de culoarea mea ma opresc
                }
            }else{// daca sunt in afara tablei ies
                break;
            }
        }
        for ( int i=1; i<=7; i++ )//spre NORD-EST
        {
            newX=(char)(currentX+i);
            newY=currentY+i;

            if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H')// daca e valida
            {
                Position pos=new Position(newX, newY);
                Piece piece1=board.getPiece(pos);// unde vr sa ma duc

                if ( piece1 == null  ) {// daca nu e nmc e ok
                    moves.add(pos);     // adaug in lista
                    continue;           // si merg mai departe
                }
                else if ( piece1.getColor()!=this.color )
                {// daca e prey adaug si dupa ies
                    moves.add(pos);
                    break;
                }
                else if ( piece1.getColor()==this.color ) {
                    break; // daca e de culoarea mea ma opresc
                }
            }else{// daca sunt in afara tablei ies
                break;
            }
        }

        for ( int i=1; i<=7; i++ )//spre SUD-EST
        {
            newX=(char)(currentX+i);
            newY=currentY-i;

            if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H')// daca e valida
            {
                Position pos=new Position(newX, newY);
                Piece piece1=board.getPiece(pos);// unde vr sa ma duc

                if ( piece1 == null  ) {// daca nu e nmc e ok
                    moves.add(pos);     // adaug in lista
                    continue;           // si merg mai departe
                }
                else if ( piece1.getColor()!=this.color )
                {// daca e prey adaug si dupa ies
                    moves.add(pos);
                    break;
                }
                else if ( piece1.getColor()==this.color ) {
                    break; // daca e de culoarea mea ma opresc
                }
            }else{// daca sunt in afara tablei ies
                break;
            }
        }

        for ( int i=1; i<=7; i++ )//spre SUD-VEST
        {
            newX=(char)(currentX-i);
            newY=currentY-i;

            if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H')// daca e valida
            {
                Position pos=new Position(newX, newY);
                Piece piece1=board.getPiece(pos);// unde vr sa ma duc

                if ( piece1 == null  ) {// daca nu e nmc e ok
                    moves.add(pos);     // adaug in lista
                    continue;           // si merg mai departe
                }
                else if ( piece1.getColor()!=this.color )
                {// daca e prey adaug si dupa ies
                    moves.add(pos);
                    break;
                }
                else if ( piece1.getColor()==this.color ) {
                    break; // daca e de culoarea mea ma opresc
                }
            }else{// daca sunt in afara tablei ies
                break;
            }
        }
        for ( int i=1; i<=7; i++ )//spre NORD-VEST
        {
            newX=(char) (currentX-i);
            newY=currentY+i;

            if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H')// daca e valida
            {
                Position pos=new Position(newX, newY);
                Piece piece1=board.getPiece(pos);// unde vr sa ma duc

                if ( piece1 == null  ) {// daca nu e nmc e ok
                    moves.add(pos);     // adaug in lista
                    continue;           // si merg mai departe
                }
                else if ( piece1.getColor()!=this.color )
                {// daca e prey adaug si dupa ies
                    moves.add(pos);
                    break;
                }
                else if ( piece1.getColor()==this.color ) {
                    break; // daca e de culoarea mea ma opresc
                }
            }else{// daca sunt in afara tablei ies
                break;
            }
        }
        return moves;
    }
    public char type(){
        return 'Q';
    }
}
