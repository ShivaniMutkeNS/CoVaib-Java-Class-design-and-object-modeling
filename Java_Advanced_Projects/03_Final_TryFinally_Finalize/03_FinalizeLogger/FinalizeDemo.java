public class FinalizeDemo {
    public static void main(String[] args) throws InterruptedException {
        for (int i = 1; i <= 5; i++) {
            new FinalizeLogger(i);
        }
        // Suggest GC to trigger finalize (not guaranteed, just for demo)
        System.out.println("Requesting GC...");
        System.gc();
        // Pause to increase chance of finalize output appearing
        Thread.sleep(1000);
        System.out.println("End of demo. Note: finalize() timing is non-deterministic.");
    }
}
