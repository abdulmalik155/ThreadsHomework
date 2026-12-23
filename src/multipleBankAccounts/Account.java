package multipleBankAccounts;

public class Account {

    private int balance;

    public Account(int balance) {
        this.balance = balance;
    }

    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(int amount){
        if (balance > 0) {
            if (balance >= amount) {
                balance -= amount;
                return;
            }
        }
        throw new IllegalArgumentException("Not enough balance");
    }

    public int getBalance() {
        return balance;
    }
}
