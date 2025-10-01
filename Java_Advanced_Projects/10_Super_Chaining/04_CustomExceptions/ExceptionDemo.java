public class ExceptionDemo {
    public static void riskyOp() throws NotFoundException {
        try {
            // simulate root cause
            throw new IllegalArgumentException("id must be positive");
        } catch (IllegalArgumentException e) {
            // chain cause to custom exception
            throw new NotFoundException("User not found by id", e);
        }
    }

    public static void main(String[] args) {
        try {
            riskyOp();
        } catch (NotFoundException e) {
            System.out.println("Caught: " + e.getMessage());
            System.out.println("Cause : " + e.getCause());
        }
    }
}
