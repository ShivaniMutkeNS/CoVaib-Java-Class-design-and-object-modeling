public class NotFoundException extends BaseAppException {
    public NotFoundException() {
        this("Resource not found"); // chain to (String)
    }
    public NotFoundException(String message) {
        super(message);
    }
    public NotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
