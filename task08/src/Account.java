public class Account {
    protected double balance;

    public Account(double initialBalance) {
        if (initialBalance < 0.0) {
            throw new IllegalArgumentException("Invalid initalBalance: " + initialBalance);
        }
        this.balance = initialBalance;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0.0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public String summary() {
        return "Account | balance: " + balance + " EUR";
    }
}
