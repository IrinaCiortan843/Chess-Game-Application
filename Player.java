package first_step;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class Player {
    private String name;
    private Colors playerColor;
    private List<Piece> captured;// piesele capturate
    //private TreeSet<ChessPair<Position,Piece>> playerPieces;// piesele mele
    private int playerScore;
    public Colors getColor()
    {
        return this.playerColor;
    }

    public Player( String name, Colors playerColor )
    {
        this.name=name;
        this.playerColor=playerColor;
        this.captured=new ArrayList<>();
       // this.playerPieces=new TreeSet<>();
        this.playerScore=0;
    }
    public void makeMove(Position from, Position to, Board board )
    {
       if ( board.isValidMove(from,to)==false )
       {// daca mutarea nu este posibila
           throw new InvalidMoveException("invalid move");
       }
       // daca am ajuns aici inseamna ca piesa se poate muta

        Piece myPiece=board.getPiece(from);
        Piece mineNow=board.getPiece(to);

        board.movePiece(from,to); // mut piesa in board
        /*
       playerPieces.remove(new ChessPair<>(from, myPiece));// o scot din lista
       playerPieces.add(new ChessPair<>(to, myPiece)); // o mut in noul ei loc
        */
       if ( mineNow!=null )
       {
           captured.add(mineNow); // iau piesa capturata si o pun la mine
           char pieceType=mineNow.type();
           if( pieceType=='Q')
           {
               this.playerScore=this.playerScore+90;
           }
           if( pieceType=='R')
           {
               this.playerScore=this.playerScore+50;
           }
           if( pieceType=='B')
           {
               this.playerScore=this.playerScore+30;
           }
           if( pieceType=='N')
           {
               this.playerScore=this.playerScore+30;
           }
           if( pieceType=='P')
           {
               this.playerScore=this.playerScore+10;
           }
       }
       /*playerPieces.clear();
       for( ChessPair<Position,Piece> piece : board.pieces)
       {
           if(piece.getValue().getColor()==playerColor )
           {
               playerPieces.add(piece);
           }
       }*/
    }
    public List<ChessPair<Position, Piece>> getOwnedPieces(Board board)
    {
        List<ChessPair<Position,Piece>> playerPiecesCopy= new ArrayList<>();
        for ( ChessPair<Position,Piece> i : board.pieces )
        {
            if ( i.getValue().getColor()==this.playerColor )
            {
                playerPiecesCopy.add(i);
            }
        }
        return playerPiecesCopy;
    }
    public List<Piece> getCapturedPieces()
    {
        List<Piece> cap= new ArrayList<>();
        for( Piece p : this.captured )
        {
            cap.add(p);
        }
        return cap;
    }
    public void addCapturedPiece(Piece piece) // added later
    {
        this.captured.add(piece);
    }
    public String getName() { return this.name; }
    public int getPoints()
    {
        return this.playerScore;
    }
    public void setPoints(int points)
    {
        this.playerScore=points;
    }
    public void cleanCaptured()
    {
        this.captured.clear();
    }
}
