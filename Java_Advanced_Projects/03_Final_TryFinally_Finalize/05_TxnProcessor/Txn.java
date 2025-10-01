// Simple transaction object with commit/rollback hooks
public class Txn {
    private final String id;
    private boolean committed = false;
    private boolean rolledBack = false;

    public Txn(String id) {
        this.id = id;
        System.out.println("Txn(" + id + ") started");
    }

    public void doWork() {
        System.out.println("Txn(" + id + ") performing operations...");
    }

    public void commit() {
        if (rolledBack) throw new IllegalStateException("Cannot commit after rollback");
        committed = true;
        System.out.println("Txn(" + id + ") committed");
    }

    public void rollback() {
        if (!committed) {
            rolledBack = true;
            System.out.println("Txn(" + id + ") rolled back");
        }
    }
}
