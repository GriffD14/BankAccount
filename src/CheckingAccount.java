public class CheckingAccount extends BankAccount {

    private double interestRate;
    private double overdraftFee = 30.00;

    public CheckingAccount(double interestRate) {
        this.interestRate = interestRate;
    }

    public void processWithdrawal(double amount) {
        withdrawal(amount);

        if (getBalance() < 0) {
            withdrawal(overdraftFee);
            System.out.println("Overdraft occurred. A fee has been applied.");
            System.out.printf("Balance after fee: $%.2f%n", getBalance());
        }
    }

    public void displayAccount() {
        accountSummary();
        System.out.println("Interest Rate: " + (interestRate * 100) + "%");
    }
}