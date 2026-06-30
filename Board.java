package first_step;
import java.util.List;
import java.util.TreeSet;


public class Board {
    TreeSet<ChessPair<Position,Piece>> pieces=new TreeSet<>();
    King kingB;
    King kingW;
    public void initialize()
    {
        //BLACK SIDE : numeBi , i- left / right / counter
        //KING & QUEEN - CREATE and ADD
        kingB=new King( Colors.BLACK, new Position('E', 8));
        Queen queenB=new Queen(Colors.BLACK, new Position('D', 8));
        pieces.add(new ChessPair<>(new Position('E', 8), kingB));
        pieces.add(new ChessPair<>(new Position('D', 8), queenB));

        //LEFT SIDE CREATE and ADD
        Bishop bishopB1=new Bishop(Colors.BLACK, new Position('C', 8));
        Knight knightB1=new Knight(Colors.BLACK, new Position('B', 8));
        Rook rookB1=new Rook(Colors.BLACK, new Position('A', 8));
        pieces.add(new ChessPair<>(new Position('C', 8), bishopB1));
        pieces.add(new ChessPair<>(new Position('B', 8), knightB1));
        pieces.add(new ChessPair<>(new Position('A', 8), rookB1));

        //RIGHT SIDE CREATE and ADD
        Bishop bishopB2=new Bishop(Colors.BLACK, new Position('F', 8));
        Knight knightB2=new Knight(Colors.BLACK, new Position('G', 8));
        Rook rookB2=new Rook(Colors.BLACK, new Position('H', 8));
        pieces.add(new ChessPair<>(new Position('F', 8), bishopB2));
        pieces.add(new ChessPair<>(new Position('G', 8), knightB2));
        pieces.add(new ChessPair<>(new Position('H', 8), rookB2));

        //PAWNS-LEFT SIDE CREATE and ADD
        Pawn pawnB1=new Pawn(Colors.BLACK, new Position('A',7));
        Pawn pawnB2=new Pawn(Colors.BLACK, new Position('B',7));
        Pawn pawnB3=new Pawn(Colors.BLACK, new Position('C',7));
        Pawn pawnB4=new Pawn(Colors.BLACK, new Position('D',7));
        pieces.add( new ChessPair<>(new Position('A', 7), pawnB1));
        pieces.add( new ChessPair<>(new Position('B', 7), pawnB2));
        pieces.add( new ChessPair<>(new Position('C', 7), pawnB3));
        pieces.add( new ChessPair<>(new Position('D', 7), pawnB4));

        //PAWNS-RIGHT SIDE CREATE and ADD
        Pawn pawnB5=new Pawn(Colors.BLACK, new Position('E',7));
        Pawn pawnB6=new Pawn(Colors.BLACK, new Position('F',7));
        Pawn pawnB7=new Pawn(Colors.BLACK, new Position('G',7));
        Pawn pawnB8=new Pawn(Colors.BLACK, new Position('H',7));
        pieces.add(new ChessPair<>(new Position('E', 7), pawnB5));
        pieces.add(new ChessPair<>(new Position('F', 7), pawnB6));
        pieces.add(new ChessPair<>(new Position('G', 7), pawnB7));
        pieces.add(new ChessPair<>(new Position('H', 7), pawnB8));
        //---------------------------------------------------------------------
        //WHITE SIDE : numeWi , i- left / right / counter
        //KING & QUEEN - CREATE and ADD
        kingW=new King( Colors.WHITE, new Position('E', 1));
        Queen queenW=new Queen(Colors.WHITE, new Position('D', 1));
        pieces.add(new ChessPair<>(new Position('E', 1), kingW));
        pieces.add(new ChessPair<>(new Position('D', 1), queenW));

        //LEFT SIDE CREATE and ADD
        Bishop bishopW1=new Bishop(Colors.WHITE, new Position('C', 1));
        Knight knightW1=new Knight(Colors.WHITE, new Position('B', 1));
        Rook rookW1=new Rook(Colors.WHITE, new Position('A', 1));
        pieces.add(new ChessPair<>(new Position('C', 1), bishopW1));
        pieces.add(new ChessPair<>(new Position('B', 1), knightW1));
        pieces.add(new ChessPair<>(new Position('A', 1), rookW1));

        //RIGHT SIDE CREATE and ADD
        Bishop bishopW2=new Bishop(Colors.WHITE, new Position('F', 1));
        Knight knightW2=new Knight(Colors.WHITE, new Position('G', 1));
        Rook rookW2=new Rook(Colors.WHITE, new Position('H', 1));
        pieces.add(new ChessPair<>(new Position('F', 1), bishopW2));
        pieces.add(new ChessPair<>(new Position('G', 1), knightW2));
        pieces.add(new ChessPair<>(new Position('H', 1), rookW2));

        //PAWNS-LEFT SIDE CREATE and ADD
        Pawn pawnW1=new Pawn(Colors.WHITE, new Position('A',2));
        Pawn pawnW2=new Pawn(Colors.WHITE, new Position('B',2));
        Pawn pawnW3=new Pawn(Colors.WHITE, new Position('C',2));
        Pawn pawnW4=new Pawn(Colors.WHITE, new Position('D',2));
        pieces.add( new ChessPair<>(new Position('A', 2), pawnW1));
        pieces.add( new ChessPair<>(new Position('B', 2), pawnW2));
        pieces.add( new ChessPair<>(new Position('C', 2), pawnW3));
        pieces.add( new ChessPair<>(new Position('D', 2), pawnW4));

        //PAWNS-RIGHT SIDE CREATE and ADD
        Pawn pawnW5=new Pawn(Colors.WHITE, new Position('E',2));
        Pawn pawnW6=new Pawn(Colors.WHITE, new Position('F',2));
        Pawn pawnW7=new Pawn(Colors.WHITE, new Position('G',2));
        Pawn pawnW8=new Pawn(Colors.WHITE, new Position('H',2));
        pieces.add(new ChessPair<>(new Position('E', 2), pawnW5));
        pieces.add(new ChessPair<>(new Position('F', 2), pawnW6));
        pieces.add(new ChessPair<>(new Position('G', 2), pawnW7));
        pieces.add(new ChessPair<>(new Position('H', 2), pawnW8));
    }

    public void movePiece(Position from, Position to)
    {
        if( isValidMove(from, to)==false )
        {//daca mutarea nu e una valida
            throw new InvalidMoveException("the move is invalid");
        }
        Piece currentPiece=getPiece(from);//piesa pe care o mut
        Piece preyPiece=getPiece(to);//piesa care va fi capturata

        //pieces.remove(new ChessPair<>(from, currentPiece));// sterg piesa curenta din treeSet
        //currentPiece.setPosition(to);// ii actualizez pozitia
        //pieces.add(new ChessPair<>(currentPiece.getPosition(), currentPiece));// o adaug in treeSet

        if ( preyPiece!=null )
        {
            pieces.remove(new ChessPair<>(to, preyPiece));// scot preyPiece din Treeset
        }
        pieces.remove(new ChessPair<>(from, currentPiece));
        currentPiece.setPosition(to);
        pieces.add(new ChessPair<>(currentPiece.getPosition(), currentPiece));
    }

    public Piece getPiece(Position position)
    {// zice ce piesa e la position else null
        for(ChessPair piece : pieces )
        {
            if ( piece.getKey().equals(position) )
            {
                return (Piece) piece.getValue();
            }
        }
        return null;
    }
    public boolean isValidMove(Position from, Position to)
    {
        Piece myPiece=getPiece(from);// piesa mea pe care vreau sa o mut
        if ( myPiece==null )
        {// trebuie sa am si ce muta
            return false;
        }
        List<Position> moves=myPiece.getPossibleMoves(this);//obtin lista mutarilor posibile
        if ( moves.contains(to)==false )
        {
            return false;
        }
        //deci pot muta acolo=> deci poate avem un pey piece ca daca era o piesa de a mea nu puteam muta
        Colors myColor=myPiece.getColor(); // culoarea piesei mele
        Piece preyPiece=getPiece(to);// posibil sa existe un preyPiece

        // incerc sa fac mutarea sa vad ce se intampla
        pieces.remove(new ChessPair<>(from, myPiece ));//scot piesa mea
        if (preyPiece!=null) {
            pieces.remove(new ChessPair<>(to, preyPiece));// scot piesa adversarului
        }
        myPiece.setPosition(to);
        pieces.add(new ChessPair<>(to, myPiece));// fac mutarea

        Position myKingPos;
        if ( myColor==Colors.WHITE )
        {
             myKingPos=kingW.getPosition();
        }else {
             myKingPos=kingB.getPosition();
        }
        for ( ChessPair<Position,Piece> current : pieces )// <KEY,VALUE>
        {// voi parcurge toate elementele de culoare diferita sa vad daca imi da vreuna sah
            Piece currentPiece=current.getValue();
            if ( currentPiece.getColor()!=myColor )
            {
                if ( currentPiece.checkForCheck(this, myKingPos)==true )
                {
                    // UNDO CHANGES
                    pieces.remove(new ChessPair<>(to, myPiece));// undo la mutare
                    myPiece.setPosition(from);
                    pieces.add(new ChessPair<>(from, myPiece ));//repun piesa mea
                    if (preyPiece!=null) {
                        pieces.add(new ChessPair<>(to, preyPiece));// repun piesa adversarului
                    }
                    return false;// nu e valida mutarea
                }
            }
        }
        // UNDO CHANGES
        pieces.remove(new ChessPair<>(to, myPiece));// undo la mutare
        myPiece.setPosition(from);
        pieces.add(new ChessPair<>(from, myPiece ));//repun piesa mea
        if (preyPiece!=null) {
            pieces.add(new ChessPair<>(to, preyPiece));// repun piesa adversarului
        }

        // se presupune ca n am luat sah
        return true;
    }

    public void displayBoard()
    {
        for ( int row=8 ; row >=1 ; row -- )
        {
            System.out.print(row+" |");
            for ( char col='A' ; col <='H'; col++ )
            {
                String cell="";
                Position curentPos= new Position( col, row);
                Piece piece=getPiece(curentPos);
                if( piece != null )
                {
                    char pieceType=piece.type();
                    char color;
                    if ( piece.getColor()==Colors.BLACK )
                    {
                        color='B';
                    }else {
                        color='W';
                    }
                    cell=" "+pieceType+"-"+color+" |";
                }else {
                    cell=" ... |";
                }
                System.out.print(cell);
            }
            System.out.println(" "+row);
        }
        System.out.println("\n -----------------------------------------------");
        System.out.println("    A      B      C    D     E     F     G    H");
    }
    public void initializeFromPieces(List<Piece> list)
    {
        this.pieces.clear();
        King KingW=null;
        King KingB=null;

        for ( int i=0 ; i<list.size() ; i++ )
        {
            Piece curentPiece=list.get(i);
            this.pieces.add( new ChessPair<>(curentPiece.getPosition(), curentPiece));
            if ( curentPiece instanceof King )
            {
                King king=(King) curentPiece;
                if ( king.getColor()==Colors.BLACK )
                {
                    KingB=king;
                }else {
                    KingW=king;
                }
            }
        }
        this.kingW=KingW;
        this.kingB=KingB;
    }
}
