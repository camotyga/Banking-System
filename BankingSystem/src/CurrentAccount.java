public class CurrentAccount extends Account {
    public CurrentAccount(String accountNumber) {
        super(accountNumber);
    }

    @Override
    public void deposit(double amount) throws InvalidTransactionException {
        if (amount <= 0) throw new InvalidTransactionException("Deposit must be positive.");
        balance += amount;
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException, InvalidTransactionException {
        if (amount <= 0) throw new InvalidTransactionException("Withdrawal must be positive.");
        if (amount > balance) throw new InsufficientFundsException("Not enough funds.");
        balance -= amount;
    }
}
