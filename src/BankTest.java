public class BankTest {
    public static void main(String[] args) {
        CheckingAccount checking = new CheckingAccount(0.02);
        checking.setFirstName("John");
        checking.setLastName("Doe");
        checking.setAccountID(2001);

        System.out.println("TEST 1: Multiple Deposits");
        checking.deposit(100);
        checking.deposit(50);
        checking.displayAccount();

        System.out.println("\nTEST 2: Standard Withdrawal");
        checking.processWithdrawal(50);
        checking.displayAccount();

        System.out.println("\nTEST 3: Exact Balance Withdrawal");
        checking.processWithdrawal(100);
        checking.displayAccount();

        System.out.println("\nTEST 4: Overdraft Transaction");
        checking.processWithdrawal(50);
        checking.displayAccount();
    }
}