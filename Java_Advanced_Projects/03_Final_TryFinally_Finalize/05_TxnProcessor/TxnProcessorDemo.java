public class TxnProcessorDemo {
    public static void main(String[] args) {
        Txn txn = new Txn("T-1001");
        try {
            txn.doWork();
            // Simulate failure to show finally-based rollback
            if (true) throw new RuntimeException("Simulated processing error");
            // If no error, we would commit
            // txn.commit();
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            // Ensure rollback if not committed
            txn.rollback();
        }
        System.out.println("Done.");
    }
}
