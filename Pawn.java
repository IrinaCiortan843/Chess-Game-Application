package first_step;

import java.util.ArrayList;
import java.util.List;

public class Pawn extends Piece{
    public Pawn(Colors color, Position pos )
    {
        super(color, pos);
    }
    public boolean checkForCheck(Board board, Position kingPosition)
    {
        char currentX=this.pos.getX();
        int currentY=this.pos.getY();

        if ( this.color==Colors.WHITE )
        {
            //RIGHT CHECK
            char newX1=(char)(currentX+1);
            int newY1=currentY+1;
            //LEFT CHECK
            char newX2=(char)(currentX-1);
            int newY2=currentY+1;
            if ( newY1>=1 && newY1<=8 &&  newX1>='A' && newX1<='H') {
                if (kingPosition.getX() == newX1 && kingPosition.getY() == newY1) {
                    return true;
                }
            }
            if ( newY2>=1 && newY2<=8 &&  newX2>='A' && newX2<='H') {
                if (kingPosition.getX() == newX2 && kingPosition.getY() == newY2) {
                    return true;
                }
            }
            return false;
        }
        if ( this.color==Colors.BLACK)
        {
            //RIGHT CHECK
            char newX1=(char)(currentX+1);
            int newY1=currentY-1;
            //LEFT CHECK
            char newX2=(char)(currentX-1);
            int newY2=currentY-1;
            if ( newY1>=1 && newY1<=8 &&  newX1>='A' && newX1<='H') {
                if (kingPosition.getX() == newX1 && kingPosition.getY() == newY1) {
                    return true;
                }
            }
            if ( newY2>=1 && newY2<=8 &&  newX2>='A' && newX2<='H') {
                if (kingPosition.getX() == newX2 && kingPosition.getY() == newY2) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
    public List<Position> getPossibleMoves(Board board){
     List<Position> moves=new ArrayList<Position>();
     Colors color=this.color; // iau culoarea pawnului
     char currentX=this.pos.getX();
     int currentY=this.pos.getY();

     char newX=currentX;
     int newY=currentY;

        if ( color==Colors.WHITE ) // daca pawnul e ALB
        {
            if( currentY==2 )// daca e la inceput
            {
                newY=currentY+2;// tratez cazul in care merg 2 patratele
                newX=currentX;

                if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H') {// daca e valida
                    Position pos1=new Position(newX, newY);
                    Position betweenPos=new Position(newX,currentY+1);// betweenul trebuie sa fie gol

                    Piece piece1 = board.getPiece(pos1);
                    Piece betweenPiece=board.getPiece(betweenPos);
                    if (piece1 == null && betweenPiece == null) {
                        moves.add(pos1);//ma pot muta acolo doar daca nu e efectiv nicio piesa
                    }
                }
            }
            newY=currentY+1;// altfel doar inaintez o patratica in fata
            newX=currentX;

            if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H') {// daca e valida
                Position pos2=new Position(newX, newY);
                Piece piece2 = board.getPiece(pos2);
                if (piece2 == null) {
                    moves.add(pos2);//ma pot muta acolo doar daca nu e efectiv nicio piesa
                }
            }

            // cazul de capture prey RIGHT
            newY=currentY+1;// ma uit pe diagonala daca e vreo piesa
            newX=(char)(currentX+1);

            if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H') {// daca e valida
                Position pos3=new Position(newX, newY);
                Piece piece3 = board.getPiece(pos3);
                if (piece3!=null && piece3.getColor() != this.color) {
                    moves.add(pos3);//ma pot muta acolo doar daca e o piesa de culoare diferita
                }
            }

            // cazul de capture prey LEFT
            newY=currentY+1;// ma uit pe diagonala daca e vreo piesa
            newX=(char)(currentX-1);

            if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H') {// daca e valida
                Position pos4=new Position(newX, newY);
                Piece piece4 = board.getPiece(pos4);
                if (piece4!=null && piece4.getColor() != this.color) {
                    moves.add(pos4);//ma pot muta acolo doar daca e o piesa de culoare diferita
                }
            }
        }
        if ( color==Colors.BLACK ) // daca pawnul e NEGRU
        {
            if( currentY==7 )// daca e la inceput
            {
                newY=currentY-2;// tratez cazul in care merg 2 patratele
                newX=currentX;

                if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H') {// daca e valida
                    Position pos1=new Position(newX, newY);
                    Position betweenPos=new Position(newX,currentY-1);// betweenul trebuie sa fie gol

                    Piece piece1 = board.getPiece(pos1);
                    Piece betweenPiece=board.getPiece(betweenPos);
                    if (piece1 == null && betweenPiece == null) {
                        moves.add(pos1);//ma pot muta acolo doar daca nu e efectiv nicio piesa
                    }
                }
            }
            newY=currentY-1;// altfel doar inaintez o patratica in fata
            newX=currentX;

            if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H') {// daca e valida
                Position pos2=new Position(newX, newY);
                Piece piece2 = board.getPiece(pos2);
                if (piece2 == null) {
                    moves.add(pos2);//ma pot muta acolo doar daca nu e efectiv nicio piesa
                }
            }

            // cazul de capture prey RIGHT
            newY=currentY-1;// ma uit pe diagonala daca e vreo piesa
            newX=(char)(currentX+1);

            if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H') {// daca e valida
                Position pos3=new Position(newX, newY);
                Piece piece3 = board.getPiece(pos3);
                if (piece3!=null && piece3.getColor() != this.color) {
                    moves.add(pos3);//ma pot muta acolo doar daca e o piesa de culoare diferita
                }
            }

            // cazul de capture prey LEFT
            newY=currentY-1;// ma uit pe diagonala daca e vreo piesa
            newX=(char)(currentX-1);

            if ( newY>=1 && newY<=8 &&  newX>='A' && newX<='H') {// daca e valida
                Position pos4=new Position(newX, newY);
                Piece piece4 = board.getPiece(pos4);
                if (piece4!=null && piece4.getColor() != this.color) {
                    moves.add(pos4);//ma pot muta acolo doar daca e o piesa de culoare diferita
                }
            }
        }
        return moves;
    }
    public char type(){
        return 'P';
    }
}
