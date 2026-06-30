package first_step;

import java.util.List;

public class Account {
    private String email;
    private String password;
    private List<Integer> games;
    private int points;

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public int getPoints() {
        return points;
    }
    public void setPoints(int points) {
        this.points = points;
    }
    public List<Integer> getGames() {
        return games;
    }
    public void setGames(List<Integer> games) {
        this.games = games;
    }
}
