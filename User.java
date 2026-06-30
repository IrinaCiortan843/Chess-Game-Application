package first_step;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String email;
    private String password;
    private List<Game> games;
    private int userScore;
    public User( String email, String password, int userScore)
    {
        this.email=email;
        this.password=password;
        this.games=new ArrayList<>();
        this.userScore=userScore;
    }
    public void addGame(Game game)
    {
        if ( game==null)
        {
            return;
        }else
        {
            games.add(game);
        }
    }
    public void removeGame( Game game)
    {
        if ( game==null )
        {
            return ;
        }
        else
        {
            games.remove(game);
        }
    }
    public List<Game> getActiveGames()
    {
        return games;
    }
    public String getEmail(){
        return this.email;
    }
    public String getPassword(){
        return this.password;
    }
    public int getPoints()
    {
        return this.userScore;
    }

    public void setEmail(String email)
    {
        this.email=email;
    }
    public void setPassword(String password)
    {
        this.password=password;
    }
    public void setPoints(int points)
    {
        this.userScore=points;
    }

}
