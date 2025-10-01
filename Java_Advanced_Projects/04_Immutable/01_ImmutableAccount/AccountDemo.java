public class AccountDemo {
    public static void main(String[] args) {
        Account a1 = new Account("A-1");
        Account a2 = a1.deposit(50_00); // $50
        Account a3 = a2.deposit(25_00); // $25
        Account a4 = a3.withdraw(30_00); // $30

        System.out.println("a1: " + a1);
        System.out.println("a2: " + a2);
        System.out.println("a3: " + a3);
        System.out.println("a4: " + a4);
        System.out.println("a4 history size: " + a4.getHistory().size());

        // Prove immutability
        try {
            a4.getHistory().add(new Transaction(Transaction.Type.DEPOSIT, 1));
        } catch (UnsupportedOperationException e) {
            System.out.println("History immutable: " + e.getClass().getSimpleName());
        }
    }
}
