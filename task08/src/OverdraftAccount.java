public class OverdraftAccount extends Account {
    private double overdraftLimit;

    public OverdraftAccount(double initialBalance, double overdraftLimit) {
        super(initialBalance);
    }

    @Override
    public boolean withdraw(double amount) {
        return true;
    }

    @Override
    public String summary() {
        return null;
    }
}
