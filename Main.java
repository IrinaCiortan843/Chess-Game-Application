package first_step;

import java.nio.file.Path;
import java.util.*;

public class Main {
    private List<User> users = new ArrayList<>();
    private Map<Integer, Game> games = new HashMap<>();
    private User currentUser;
    private int nextId=0;
    public void read(){
        int maxIdFound=0;
        Map<Long,Game> loadedGameMap;
        List<Account> accountList;
        try{
            loadedGameMap=JsonReaderUtil.readGamesAsMap(Path.of("ArhivaTema1/input/games.json"));
            for ( Long gameIden : loadedGameMap.keySet())
            {
                Game currentGame=loadedGameMap.get(gameIden);
                int gameIdAsInt=gameIden.intValue();
                this.games.put(gameIdAsInt, currentGame);
                if ( gameIdAsInt > maxIdFound)
                {
                    maxIdFound=gameIdAsInt;
                }
            }
            accountList=JsonReaderUtil.readAccounts(Path.of("ArhivaTema1/input/accounts.json"));
            for ( int i=0 ; i<accountList.size(); i++ )
            {
                Account srcAc=accountList.get(i);
                User newUser=new User(srcAc.getEmail(), srcAc.getPassword(), srcAc.getPoints() );
                List<Integer> theGameIds=srcAc.getGames();
                if ( theGameIds!=null  && !theGameIds.isEmpty())
                {
                    for ( Integer id : theGameIds )
                    {
                        Game gm=this.games.get(id);
                        if( gm!=null )
                        {
                            newUser.addGame(gm);
                        }
                    }
                }
                this.users.add(newUser);
            }
            this.nextId=maxIdFound+1;
        }catch( Exception dataLoadException)
        {
            System.out.println("eroare la citire");
        }
    }
    public void write()
    {
        System.out.println("write");
    }
    public void run() {
        System.out.println(" Welcome! ");
        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.println(" Please type <login> for login or <new> for new account ");
            String insertion = scan.nextLine();
            try {
                if (insertion.equals("login") == true) {

                    while (true) {
                        System.out.print("insert Email:");
                        String email = scan.nextLine();

                        System.out.print("insert Password:");
                        String password = scan.nextLine();
                        User user = login(email, password);
                        if (user == null) {
                            throw new InvalidCommandException("the insertion is invalid");
                        } else {
                            System.out.println("successful login");
                            break;
                        }
                    }
                    break;
                } else if (insertion.equals("new") == true) {
                    System.out.print("type an email:");
                    String email = scan.nextLine();
                    System.out.print("type a password:");
                    String password = scan.nextLine();
                    User user = newAccount(email, password);
                    System.out.println("new acount created, welcome");
                    break;
                } else {
                    throw new InvalidCommandException("the insertion is invalid");
                }
            } catch (InvalidCommandException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("Your options are:");
        System.out.println("1. Start game - a");
        System.out.println("2. View past games - b ");
        System.out.println("3. Logout - c ");
        while (1 != 0) {
            System.out.println("Type the letter for the wanted option:");
            String insertion = scan.nextLine();
            try {
                if (insertion.equals("a") == true)   // -----------------START GAME -------------------
                {// we ll start a new game
                    Colors humanCol;// culoare player
                    Colors calcCol; // culoare calc
                    System.out.println("Insert your alias: ");
                    String humanAlias = scan.nextLine();
                    System.out.println("Choose your color - WHITE / BLACK");
                    String col = scan.nextLine();
                    if (col.equals("WHITE") == true) {
                        humanCol = Colors.WHITE;
                        calcCol = Colors.BLACK;
                    } else {
                        humanCol = Colors.BLACK;
                        calcCol = Colors.WHITE;
                    }
                    Board board = new Board();
                    Player human = new Player(humanAlias, humanCol);
                    Player calculator = new Player("robot", calcCol);
                    Game currentGame = new Game(nextId, board, human, calculator, 0);
                    nextId++;
                    games.put(currentGame.gameId, currentGame);
                    currentUser.addGame(currentGame);
                    currentGame.start();
                    try {
                        currentGame.playGame(scan, currentUser);
                    } catch (Exception e) {
                        //
                    }
                    break;
                } else if (insertion.equals("b") == true) //--------------------RESUME GAME---------------
                {// we ll view past games
                    List<Game> userGames = currentUser.getActiveGames();
                    if (userGames.size() == 0) {
                        System.out.println("you have no active games");
                        //return;
                        continue;
                    }
                    System.out.println(" your active games:");
                    for (Game game : userGames) {
                        System.out.println("Game id " + game.gameId);
                    }
                    System.out.println("choose game - insert id:");
                    //-------------------------------------------------
                    try {
                        int id = Integer.parseInt(scan.nextLine());
                        Game chosenGame = null;
                        for (Game current : userGames) {
                            if (current.gameId == id) {
                                chosenGame = current;
                            }
                        }
                        if (chosenGame == null) {
                            System.out.println("id invalid");
                            return;
                        }
                        System.out.println("1. Info");
                        System.out.println("2. Resume Game");
                        System.out.println("3. Delete Game");
                        System.out.println("Pick a number 1-3");
                        String insert = scan.nextLine();
                        if (insert.equals("1")) {
                            System.out.println(chosenGame.toString());
                        } else if (insert.equals("2")) {
                            chosenGame.resume();
                            try {
                                chosenGame.playGame(scan, currentUser);
                            } catch (Exception e) {
                                //
                            }
                            break;
                        } else if (insert.equals("3")) {
                            currentUser.removeGame(chosenGame);
                            games.remove(chosenGame.gameId);
                            System.out.println("Deleted game");
                        } else {
                            System.out.println(" invalid option");
                            //throw new InvalidCommandException("wrong option");
                        }
                    } catch (Exception e) {
                        System.out.println("id error");
                    }
                    break;
                } else if (insertion.equals("c") == true) //-----------------LOG OUT--------------------------
                {// we ll log out
                    System.out.println("logging out...");
                    break;
                } else {
                    throw new InvalidCommandException("the insertion is invalid");
                }
            } catch (InvalidCommandException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public User login(String email, String password)
    {
        for ( User usr: users)
        {
            if ( (usr.getEmail()).equals(email)==true && (usr.getPassword()).equals(password)==true)
            {
                this.currentUser=usr;
                return usr;
            }
        }
        return null;
    }
    public User newAccount(String email, String password )
    {
        User usr = new User(email, password, 0 );
        users.add(usr);
        this.currentUser=usr;
        return usr;
    }
    public static void main(String args[])
    {
        Main main=new Main();
       // System.out.println("Insert option: normal / mate ");
       // Scanner scan=new Scanner(System.in);
       // String in=scan.nextLine();
        main.read();
       // if ( in.equals("normal")==true ) {
        main.run();
        //}else if ( in.equals("mate")==true )
        //{
          //  main.testCheckmateScenario(scan);
        //}

        main.write();
        System.out.println(" done");
    }
}
