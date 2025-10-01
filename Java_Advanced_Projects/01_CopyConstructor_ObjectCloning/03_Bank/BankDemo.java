public class BankDemo {
    public static void main(String[] args) throws Exception {
        BankAccount base = new BankAccount("ACC-1", 100.0);
        // Clone to try a what-if scenario without affecting original
        BankAccount scenario = base.clone();
        scenario.deposit(50);
        scenario.withdraw(30);
        System.out.println("Base    : " + base);
        System.out.println("Scenario: " + scenario);
    }
}
