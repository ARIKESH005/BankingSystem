public class CurrentAccount extends Account {
    private static final double OVERDRAFT_LIMIT = -5000;

    public CurrentAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (balance - amount < OVERDRAFT_LIMIT) {
            throw new InsufficientFundsException("Overdraft limit exceeded!");
        }
        balance -= amount;
        System.out.println("Withdrawn: ₹" + amount);
    }
}
