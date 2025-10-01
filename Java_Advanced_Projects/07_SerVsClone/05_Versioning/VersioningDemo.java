public class VersioningDemo {
    public static void main(String[] args) {
        ObjectVersion v1 = new ObjectVersion(1, "Hello");
        ObjectVersion v2 = new ObjectVersion(2, "Hello World");
        System.out.println("v1 -> " + v1.getVersion() + ", restored: " + v1.<String>restore());
        System.out.println("v2 -> " + v2.getVersion() + ", restored: " + v2.<String>restore());
    }
}
