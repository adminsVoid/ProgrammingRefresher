void main() {
    double initialBalance = Double.parseDouble(IO.readln("Inital balance: "));
    double overdraftLimit = Double.parseDouble(IO.readln("Overdraft limit: "));

    Account acc = new Account(initialBalance);
    Account polyacc = new OverdraftAccount(initialBalance, overdraftLimit);

    double amount = Double.parseDouble(IO.readln("Withdraw amount: "));

    boolean accountOk = acc.withdraw(amount);
    boolean overdraftOk = polyacc.withdraw(amount);

    IO.println("Account withdraw = " + accountOk + " | " + acc.summary());
    IO.println("Overdraft withdraw = " + overdraftOk + " | " + polyacc.summary());
}
