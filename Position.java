package first_step;

public class Position {
    char x;
    int y;
    public  Position(char x, int y)
    {
        this.x=x;// A...H
        this.y=y;//1...8
    }
    public char getX()
    {
        return x;
    }
    public int getY()
    {
        return y;
    }

    public void setX(char x)
    {
        this.x=x;
    }
    public void setY(int y )
    {
        this.y=y;
    }
    public boolean equals(Object o)
    {
        if ( (o instanceof Position)==false )
        {
            return false;
        }
        Position pos=(Position) o;
        if ( this.x==pos.x && this.y==pos.y )
        {// compar pozitia data cu pozitia acutala
            return true;
        }
        else {
            return false;
        }
    }
    public String toString()
    {
        StringBuilder s=new StringBuilder();
        s.append(this.x);
        s.append(this.y);
        return s.toString();
    }
}
