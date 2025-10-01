// Note: finalize() is deprecated in modern Java, but demonstrated here for educational purposes.
public class FinalizeLogger {
    private final int id;

    public FinalizeLogger(int id) {
        this.id = id;
        System.out.println("FinalizeLogger(" + id + ") created");
    }

    @Override
    protected void finalize() throws Throwable {
        try {
            System.out.println("FinalizeLogger(" + id + ") finalized (cleanup hook)");
        } finally {
            super.finalize();
        }
    }
}
