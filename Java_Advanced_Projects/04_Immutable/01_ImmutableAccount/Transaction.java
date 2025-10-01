import java.time.Instant;

public final class Transaction {
    public enum Type { DEPOSIT, WITHDRAW }
    private final Type type;
    private final long amountCents;
    private final Instant at;

    public Transaction(Type type, long amountCents) {
        if (amountCents <= 0) throw new IllegalArgumentException("amount must be > 0");
        this.type = type;
        this.amountCents = amountCents;
        this.at = Instant.now();
    }

    public Type getType() { return type; }
    public long getAmountCents() { return amountCents; }
    public Instant getAt() { return at; }

    @Override
    public String toString() {
        return type + " " + (amountCents/100.0) + " at " + at;
    }
}
