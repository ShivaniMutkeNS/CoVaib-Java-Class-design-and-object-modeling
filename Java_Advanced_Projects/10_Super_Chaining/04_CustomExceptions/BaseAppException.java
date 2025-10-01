// Base exception demonstrating constructor chaining with message and cause
public class BaseAppException extends Exception {
    public BaseAppException() {
        this("Application error"); // chain to (String)
    }
    public BaseAppException(String message) {
        super(message);
    }
    public BaseAppException(String message, Throwable cause) {
        super(message, cause);
    }
}
