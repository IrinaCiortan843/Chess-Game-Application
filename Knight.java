package first_step;

import java.util.ArrayList;
import java.util.List;

public class Knight extends Piece{
     public Knight( Colors color, Position pos )
     {
         super ( color, pos);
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
        List<Position> nextMoves = new ArrayList<>();

        char currentX=this.pos.getX();// x-curent knight
        int currentY=this.pos.getY();// y-curent knight

        //POZITIE 1
        Position newPos1=new Position( 'A', 1); // punem o pozitie default
        char newX=(char) (currentX-1);
        int newY=currentY+2;
        if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H')// daca e valida
        {
            newPos1.setX(newX);// setez
            newPos1.setY(newY);

            Piece piece1=board.getPiece(newPos1);// locul unde vreau sa ma duc-e OK?( sa nu fie o piesa de a mea !!)
            if ( piece1 == null || piece1.getColor()!=this.color ) {// daca nu e nmc sau daca e una adversara e ok
                nextMoves.add(newPos1); // adaug in lista
            }
        }

        //POZITIE 2
        Position newPos2=new Position( 'A', 1); // punem o pozitie default
        newX=(char) (currentX+1);
        newY=currentY+2;
        if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H')// daca e valida
        {
            newPos2.setX(newX);// setez
            newPos2.setY(newY);

            Piece piece2=board.getPiece(newPos2);// locul unde vreau sa ma duc-e OK?( sa nu fie o piesa de a mea !!)
            if ( piece2 == null || piece2.getColor()!=this.color ) {// daca nu e nmc sau daca e una adversara e ok
                nextMoves.add(newPos2); // adaug in lista
            }
        }

        //POZITIE 3
        Position newPos3=new Position( 'A', 1); // punem o pozitie default
        newX=(char) (currentX+2);
        newY=currentY+1;
        if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H')// daca e valida
        {
            newPos3.setX(newX);// setez
            newPos3.setY(newY);

            Piece piece3=board.getPiece(newPos3);// locul unde vreau sa ma duc-e OK?( sa nu fie o piesa de a mea !!)
            if ( piece3 == null || piece3.getColor()!=this.color ) {// daca nu e nmc sau daca e una adversara e ok
                nextMoves.add(newPos3); // adaug in lista
            }
        }

        //POZITIE 4
        Position newPos4=new Position( 'A', 1); // punem o pozitie default
        newX=(char) (currentX+2);
        newY=currentY-1;
        if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H')// daca e valida
        {
            newPos4.setX(newX);// setez
            newPos4.setY(newY);

            Piece piece4=board.getPiece(newPos4);// locul unde vreau sa ma duc-e OK?( sa nu fie o piesa de a mea !!)
            if ( piece4 == null || piece4.getColor()!=this.color ) {// daca nu e nmc sau daca e una adversara e ok
                nextMoves.add(newPos4); // adaug in lista
            }
        }

        //POZITIE 5
        Position newPos5=new Position( 'A', 1); // punem o pozitie default
        newX=(char) (currentX+1);
        newY=currentY-2;
        if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H')// daca e valida
        {
            newPos5.setX(newX);// setez
            newPos5.setY(newY);

            Piece piece5=board.getPiece(newPos5);// locul unde vreau sa ma duc-e OK?( sa nu fie o piesa de a mea !!)
            if ( piece5 == null || piece5.getColor()!=this.color ) {// daca nu e nmc sau daca e una adversara e ok
                nextMoves.add(newPos5); // adaug in lista
            }
        }

        //POZITIE 6
        Position newPos6=new Position( 'A', 1); // punem o pozitie default
        newX=(char) (currentX-1);
        newY=currentY-2;
        if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H')// daca e valida
        {
            newPos6.setX(newX);// setez
            newPos6.setY(newY);

            Piece piece6=board.getPiece(newPos6);// locul unde vreau sa ma duc-e OK?( sa nu fie o piesa de a mea !!)
            if ( piece6 == null || piece6.getColor()!=this.color ) {// daca nu e nmc sau daca e una adversara e ok
                nextMoves.add(newPos6); // adaug in lista
            }
        }

        //POZITIE 7
        Position newPos7=new Position( 'A', 1); // punem o pozitie default
        newX=(char) (currentX-2);
        newY=currentY-1;
        if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H')// daca e valida
        {
            newPos7.setX(newX);// setez
            newPos7.setY(newY);

            Piece piece7=board.getPiece(newPos7);// locul unde vreau sa ma duc-e OK?( sa nu fie o piesa de a mea !!)
            if ( piece7 == null || piece7.getColor()!=this.color ) {// daca nu e nmc sau daca e una adversara e ok
                nextMoves.add(newPos7); // adaug in lista
            }
        }

        //POZITIE 8
        Position newPos8=new Position( 'A', 1); // punem o pozitie default
        newX=(char) (currentX-2);
        newY=currentY+1;
        if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H')// daca e valida
        {
            newPos8.setX(newX);// setez
            newPos8.setY(newY);

            Piece piece8=board.getPiece(newPos8);// locul unde vreau sa ma duc-e OK?( sa nu fie o piesa de a mea !!)
            if ( piece8 == null || piece8.getColor()!=this.color ) {// daca nu e nmc sau daca e una adversara e ok
                nextMoves.add(newPos8); // adaug in lista
            }
        }
        return nextMoves;
    }
    public char type(){
        return 'N';
    }
}
