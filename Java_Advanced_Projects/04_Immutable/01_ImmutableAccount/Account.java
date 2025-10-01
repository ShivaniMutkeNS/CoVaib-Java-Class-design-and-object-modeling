import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Immutable account: operations return new instances
public final class Account {
    private final String id;
    private final long balanceCents;
    private final List<Transaction> history; // unmodifiable

    public Account(String id) {
        this(id, 0L, Collections.emptyList());
    }

    private Account(String id, long balanceCents, List<Transaction> history) {
        this.id = id;
        this.balanceCents = balanceCents;
        this.history = Collections.unmodifiableList(history);
    }

    public String getId() { return id; }
    public long getBalanceCents() { return balanceCents; }
    public List<Transaction> getHistory() { return history; }

    public Account deposit(long amountCents) {
        Transaction t = new Transaction(Transaction.Type.DEPOSIT, amountCents);
        long newBal = balanceCents + amountCents;
        List<Transaction> newHist = new ArrayList<>(history);
        newHist.add(t);
        return new Account(id, newBal, newHist);
    }

    public Account withdraw(long amountCents) {
        if (amountCents > balanceCents) throw new IllegalStateException("insufficient funds");
        Transaction t = new Transaction(Transaction.Type.WITHDRAW, amountCents);
        long newBal = balanceCents - amountCents;
        List<Transaction> newHist = new ArrayList<>(history);
        newHist.add(t);
        return new Account(id, newBal, newHist);
    }

    @Override
    public String toString() {
        return "Account{" +
                "id='" + id + '\'' +
                ", balance=$" + (balanceCents/100.0) +
                ", txns=" + history.size() +
                '}';
    }
}
