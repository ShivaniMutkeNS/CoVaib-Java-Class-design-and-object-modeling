public class SecureTokenDemo {
    public static void main(String[] args) {
        SecureToken t1 = new SecureToken("login", 24);
        SecureToken t2 = new SecureToken("payment", 24);
        System.out.println("Created tokens:");
        System.out.println(t1);
        System.out.println(t2);
        System.out.println("Token values are immutable and not printed by toString() for safety.");
        System.out.println("Value sample length: " + t1.getValue().length());
    }
}
