public abstract class Payment {
    private final double amount;
    protected Payment(double amount) { this.amount = amount; }
    public double getAmount() { return amount; }
}
