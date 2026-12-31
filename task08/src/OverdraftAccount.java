public class OverdraftAccount extends Account {
    private double overdraftLimit;

    public OverdraftAccount(double initialBalance, double overdraftLimit) {
        super(initialBalance);
        if (overdraftLimit < 0.0) {
            throw new IllegalArgumentException("Invalid overdraftLimit: " + overdraftLimit);
        }
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0.0 || amount > balance + overdraftLimit) {
            return false;
        }
        balance -= amount;
        return true;
    }

    @Override
    public String summary() {
        return super.summary() + " | overraftLimit " + overdraftLimit + " EUR";
    }
}
