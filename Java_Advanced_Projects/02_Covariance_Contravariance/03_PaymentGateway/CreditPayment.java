public class CreditPayment extends Payment {
    private final String cardLast4;
    public CreditPayment(double amount, String cardLast4) { super(amount); this.cardLast4 = cardLast4; }
    public String getCardLast4() { return cardLast4; }
    @Override public String toString() { return "Credit $"+getAmount()+" ****"+cardLast4; }
}
