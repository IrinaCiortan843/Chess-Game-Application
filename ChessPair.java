package first_step;

public class ChessPair<K,V> implements Comparable<ChessPair<K,V>> {
    private K key;
    private V value;
    public ChessPair( K key, V value )
    {
        this.key=key;
        this.value=value;
    }
    public K getKey()
    {
        return this.key;
    }
    public V getValue()
    {
        return this.value;
    }
    public int compareTo(ChessPair<K,V> o)
    {
        Position pos1=(Position)this.key;
        Position pos2=(Position)o.key;
        if ( pos1.getY()!= pos2.getY() )
        {
            return pos1.getY() - pos2.getY();
        }
        //else {
          //  if ( pos1.getY()==pos2.getY() )
           // {
                return pos1.getX()-pos2.getX();
           // }
        //}
    }
    public String toString()
    {
        StringBuilder s=new StringBuilder();
        s.append(this.key);
        s.append(this.value);
        return s.toString();
    }
}
