package BankAccount;

public class BankAccount {
    private int balance = 1000;
    private int totalDeposits;
    private int totalWithdrawals;

    public synchronized void deposit(int amount) {
        this.balance += amount;
        totalDeposits += amount;
    }

    public synchronized void withdraw(int amount) {
        this.balance -= amount;
        totalWithdrawals += amount;
    }

    public int getBalance() {
        return balance;
    }

    public int getTotalDeposits() {
        return totalDeposits;
    }

    public int getTotalWithdrawals() {
        return totalWithdrawals;
    }
}
