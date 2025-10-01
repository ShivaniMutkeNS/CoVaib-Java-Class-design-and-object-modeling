public class VersionDemo {
    public static void main(String[] args) {
        VersionStore s0 = new VersionStore();
        VersionStore s1 = s0.add(new DocumentVersion("docA", 1, "Hello"));
        VersionStore s2 = s1.add(new DocumentVersion("docA", 2, "Hello World"));
        VersionStore s3 = s2.add(new DocumentVersion("docB", 1, "Another"));

        System.out.println("docA versions: " + s3.versions("docA"));
        System.out.println("docB versions: " + s3.versions("docB"));

        // Prove immutability of returned lists
        try {
            s3.versions("docA").add(new DocumentVersion("docA", 99, "hack"));
        } catch (UnsupportedOperationException e) {
            System.out.println("Version list immutable: " + e.getClass().getSimpleName());
        }
    }
}
