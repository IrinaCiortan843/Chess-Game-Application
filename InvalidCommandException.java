package first_step;

public class InvalidCommandException extends RuntimeException {
    public InvalidCommandException(String message)
    {
        super(message);
    }
}
