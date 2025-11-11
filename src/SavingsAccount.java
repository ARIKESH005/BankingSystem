public class SavingsAccount extends Account {
    private static final double MIN_BALANCE = 1000;

    public SavingsAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (balance - amount < MIN_BALANCE) {
            throw new InsufficientFundsException("Cannot withdraw! Minimum balance ₹" + MIN_BALANCE + " required.");
        }
        balance -= amount;
        System.out.println("Withdrawn: ₹" + amount);
    }
}
