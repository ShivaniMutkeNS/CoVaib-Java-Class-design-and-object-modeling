public class PaymentDemo {
    public static void main(String[] args) {
        PaymentProcessor<CreditPayment> proc = new PaymentProcessor<>();
        proc.process(new CreditPayment(49.99, "4242"));
        proc.process(new CreditPayment(12.50, "1337"));
        System.out.println("History size: " + proc.history().size());
    }
}
