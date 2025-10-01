public class BankAccount implements Cloneable {
    private String id;
    private double balance;

    public BankAccount(String id, double balance) {
        this.id = id; this.balance = balance;
    }

    public String getId() { return id; }
    public double getBalance() { return balance; }

    public void deposit(double amt) { balance += amt; }
    public void withdraw(double amt) { balance -= amt; }

    @Override protected BankAccount clone() throws CloneNotSupportedException {
        return (BankAccount) super.clone(); // shallow ok (primitives/immutable)
    }

    @Override public String toString() { return id + " balance=$" + balance; }
}
