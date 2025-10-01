public class ResourceCleanupDemo {
    public static void main(String[] args) {
        DummyResource res = new DummyResource("FileHandle-1");
        try {
            res.open();
            res.use();
            // Simulate error during use
            if (true) throw new RuntimeException("Simulated failure");
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            // Ensures cleanup even on exceptions
            res.close();
        }
        System.out.println("Program continued safely.");
    }
}
