public class FactoryDemo {
    public static void main(String[] args) {
        Connection c1 = Connection.localDefault();
        Connection c2 = Connection.ofHost("example.com");
        Connection c3 = Connection.of("db.local", 5432);
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
    }
}
