package first_step;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Game {
    int gameId;
    Board board;
    Player player1;// jucator1
    Player player2;// jucator 2
    Player playerMoves; // jucatorul curent , adica cel care face mutarea
    Player attackedPlayer;
    Player attacker;
    List<Move> movesHistory;
    int playerIndex;
    boolean testing;
    public Game(int gameId, Board board, Player player1, Player player2,int playerIndex)
    {
        this.gameId=gameId;
        this.board=board;
        this.player1=player1;
        this.player2=player2;
        this.movesHistory= new ArrayList<>();
        this.playerIndex=playerIndex;
       // this.testing=false;
    }//--------------------------------------------------------
    public Game( int gameId, Player player1, Player player2, Colors currentPlayerColor, List<Piece> initialPieces, List<Move> history, boolean test)
    {
        this.gameId=gameId;
        this.board=new Board();
        this.player1=player1;
        this.player2=player2;
        this.movesHistory=history;
        this.testing=test;
        this.board.initializeFromPieces(initialPieces);
        if ( player1.getColor()!=currentPlayerColor )
        {
            this.playerMoves=player2;
        }else {
            this.playerMoves=player1;
        }
        int starting=0;
        player1.setPoints(starting);
        player2.setPoints(starting);
        player1.cleanCaptured();
        player2.cleanCaptured();

        for ( int j=0 ; j<history.size() ; j++ )
        {
            Move move=history.get(j);
            if ( move.getPrey()!=null)
            {
                Player iGet;
                if ( move.getMoveColor()==player2.getColor())
                {
                    iGet=player2;
                }else {
                    iGet=player1;
                }
               Piece newPrey=move.getPrey();
                iGet.addCapturedPiece(newPrey);
                int preyScore=getPieceScore(newPrey.type());
                int newScore=iGet.getPoints()+preyScore;
                iGet.setPoints(newScore);
            }
        }
    }
    private static int getPieceScore( char type)
    {
        int score=0;
        if ( type=='Q' )
        {
            score=90;
            return score;
        }else if ( type=='R' ) {
            score=50;
            return score;
        }else if ( type=='B' ) {
            score=30;
            return score;
        }else if ( type=='N' ) {
            score=30;
            return score;
        }else if ( type=='P' )
        {
            score=10;
            return score;
        }else{
            score=0;
            return score;
        }
    }
    public void playGame(Scanner input, User actvUser)
    {
        System.out.println("\n---------------------------------");
        System.out.println(playerMoves.getName()+" starts:");
        int stopMatch=0;
        while(1!=0 )
        {
            try{
                board.displayBoard();
                Player human=player1;
                Player computer=player2;
                if ( playerMoves.getColor()!=human.getColor())
                {
                    handleComputerTurn();
                    if(checkForCheckMate()==true)
                    {
                        System.out.println("CheckMate, you lost!");
                        int newScore=actvUser.getPoints()+human.getPoints()-300;
                        actvUser.setPoints(newScore);
                        stopMatch=1;
                    }

                }else {

                    handleHumanTurn(input, actvUser);
                    if ( checkForCheckMate()==true)
                    {
                        System.out.println("YOU WON by CheckMate!");
                        int newScore=actvUser.getPoints()+human.getPoints()+300;
                        actvUser.setPoints(newScore);
                        stopMatch=1;
                    }
                }
                if(stopMatch==1 )
                {
                    break;
                }
               // switchPlayer();
            }catch(GameOverException e)
            {
                System.out.println(e.getMessage());
                break;
            }catch( Exception e)
            {
                System.err.println(e.getMessage());
                break;
            }
        }
    }

    public void handleHumanTurn(Scanner scan, User user)
    {
        while ( 1!=0 )
        {
            System.out.println("Type one of the options");
            System.out.println("Ask about moves (ex:<A2>)");
            System.out.println("Insert a move (ex: <A2-A4>)");
            System.out.println("<resign>");
            System.out.println("<leave>");
            String input=scan.nextLine().trim();

            try{
                if ( input.equals("resign")==true )
                {
                    System.out.println("You gave up.Computer won!");
                    int newScore=user.getPoints()+player1.getPoints()-150;
                    System.out.println("Sore:"+newScore);//----------------
                    user.setPoints(newScore);
                    throw new GameOverException("The user gave up.");
                }else if ( input.equals("leave")==true )
                {
                    System.out.println("You left the game. Progress saving..");
                    throw new GameOverException("Game saved");
                }else if ( input.matches("[A-H][1-8]-[A-H][1-8]")==true )
                {
                    String[] moveLetter=input.split("-");
                    Position endL=parsePosition(moveLetter[1]);
                    Position startL=parsePosition(moveLetter[0]);
                    Piece piece=board.getPiece(startL);

                    if( piece==null || piece.getColor()!=playerMoves.getColor() )
                    {
                        throw new InvalidMoveException("not your piece");
                    }
                    makeGameMove(startL, endL);
                    /// ------------
                        if (checkForCheckMate()==true )
                        {
                            //System.out.println("Game over by checkmate");
                            throw new GameOverException("checkmate");
                        }
                    /// -----------
                    return;
                }else if ( input.matches("[A-H][1-8]")==true )
                {
                    Position checkPos=parsePosition(input);
                    Piece pieceCheck=board.getPiece(checkPos);
                    if(  pieceCheck==null || pieceCheck.getColor()!=playerMoves.getColor() )
                    {
                        System.out.println(" not your piece or invalid position");
                    }else{
                        List<Position> allPossible=pieceCheck.getPossibleMoves(board);
                        List<Position> validMoves=new ArrayList<>();
                        for ( Position dest : allPossible)
                        {
                            if ( board.isValidMove(checkPos, dest)==true )
                            {
                                validMoves.add(dest);
                            }
                        }
                        System.out.println("Possible moves:"+validMoves);
                    }
                }else{
                    throw new InvalidCommandException(" invalid input");
                }
            }catch( GameOverException e)
            {
                throw e;
            }catch( InvalidCommandException e )
            {
                System.out.println(e.getMessage());
            }catch( InvalidMoveException e)
            {
                System.out.println(e.getMessage());
            }catch( Exception e )
            {
                System.out.println("Unexpected error");
            }

        }
    }
    public void handleComputerTurn()
    {
        System.out.println("Computer's turn:");
        Random ran=new Random();
        List<ChessPair<Position,Piece>> thePieces=playerMoves.getOwnedPieces(board);
        int max=80;
        if( this.testing==true )
        {
            System.out.println("Check mate");
            return;
        }
        for ( int i=0 ; i<max ; i++ )
        {
            if ( thePieces.isEmpty()==true )
            {
                break;
            }
            int ranIdx=ran.nextInt(thePieces.size());
            ChessPair<Position,Piece> pieceHold=thePieces.get(ranIdx);
            Position start=pieceHold.getKey();
            Piece current=pieceHold.getValue();
            List<Position> possibleDest=current.getPossibleMoves(board);
            List<Position> goodDest=new ArrayList<>();
            for ( Position dest : possibleDest){
                if ( board.isValidMove(start, dest)==true )
                {
                    goodDest.add(dest);
                }
            }
            if ( !goodDest.isEmpty()){
                Position finalMove=goodDest.get(ran.nextInt(goodDest.size()));
                makeGameMove(start, finalMove);
                return;
            }
        }
    }
    private Position parsePosition( String string)
    {
        if (string==null )
        {
            throw new InvalidCommandException("invalid");
        }
        if( string.length()!=2 )
        {
            throw new InvalidCommandException("invalid");
        }
        char col=string.charAt(0);
        char row=string.charAt(1);
        if ( col<'A' || col>'H' || row<'1' || row>'8')
        {
            throw new InvalidCommandException("invalid");
        }
        int nr=Character.getNumericValue(row);
        return new Position(col,nr);
    }

    public void start()
    {
        board.initialize();
        player1.cleanCaptured();
        player2.cleanCaptured();
        player1.setPoints(0);
        player2.setPoints(0);
        if ( player1.getColor()==Colors.WHITE )
        {
            this.playerMoves=player1;// player1->white player ;
        }
        else
        {
            this.playerMoves=player2;
        }
        movesHistory.clear();
        board.displayBoard();
    }
    public void resume()
    {
        if (movesHistory.isEmpty()==true)// daca n avem nicio mutare
        {
            if ( player1.getColor()==Colors.WHITE) //alb muta primul
            {
                this.playerMoves=player1;
            }else{
                this.playerMoves=player2;
            }
            return;
        }
        int listSize=movesHistory.size();
        Move lastMove=movesHistory.get(listSize-1);
        if ( lastMove.getMoveColor()==Colors.BLACK)// daca ultima data a mutat negru
        {
            if ( player1.getColor()==Colors.WHITE) //alb muta primul
            {
                this.playerMoves=player1;
            }else{
                this.playerMoves=player2;
            }
        }else// daca ultima data a mutat alb
        {
            if ( player1.getColor()==Colors.BLACK) //negru muta primul
            {
                this.playerMoves=player1;
            }else{
                this.playerMoves=player2;
            }
        }
    }
    public void switchPlayer(Player given)
    {
        if ( given.equals(player1))
        {// daca a mutat jucatorul 1
            this.playerMoves=this.player2; // va muta 2
        }else
        {
            this.playerMoves=this.player1; // altfel va muta 1
        }
    }
    public boolean checkForCheckMate()
    {
        boolean inCheck=false;
        if(playerMoves.equals(player1))// daca a mutat player 1
        {
            this.attackedPlayer=player2;// e atacat 2
            this.attacker=player1;
        }else
        {// a mutat 2
            this.attackedPlayer=player1;// e atacat 1
            this.attacker=player2;
        }
        Position myKingPos;
        Colors attackedColor=attackedPlayer.getColor(); // culoarea persoanei atacate
        if ( attackedPlayer.getColor()==Colors.WHITE)
        {
            myKingPos=board.kingW.getPosition();
        }else{
            myKingPos=board.kingB.getPosition();
        }

        for ( ChessPair<Position,Piece> current : board.pieces )// <KEY,VALUE>
        {// voi parcurge toate elementele de culoare diferita sa vad daca imi da vreuna sah
            Piece currentPiece=current.getValue();
            if ( currentPiece.getColor()!=attackedColor )
            {
                if ( currentPiece.checkForCheck(this.board , myKingPos)==true )
                {// sunt in sah - ce pot face ?
                    inCheck=true;
                    break;
                }
            }
        }
        if ( inCheck==true )
        {
            for ( ChessPair<Position,Piece> current : board.pieces )// <KEY,VALUE>
            {// voi parcurge toate piesele mele
                Piece currentPiece=current.getValue();
                if ( currentPiece.getColor()==attackedColor )
                {
                    Position from=current.getKey();
                    List<Position> possibleMoves=currentPiece.getPossibleMoves(board);
                    for ( Position to : possibleMoves)
                    {
                        if ( board.isValidMove(from, to))
                        {
                            return false;
                        }
                    }

                }
            }
        }
       if ( inCheck==true )
       {
           return true;
       }
       return false;
    }
    public void addMove(Player p , Position from , Position to, Piece captured )
    {

        Move move=new Move(p.getColor(), from, to , captured  ); // ( prey-null )
        movesHistory.add(move);

    }
    public void makeGameMove(Position from , Position to )
    {
        Piece captured=board.getPiece(to);
        playerMoves.makeMove(from, to, board);
        addMove(playerMoves, from, to , captured);
        switchPlayer(playerMoves);
    }
}
