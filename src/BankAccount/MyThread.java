package BankAccount;

public class MyThread extends Thread {

    private final BankAccount account;
    private final boolean action;
    private final int amount;

    public MyThread(BankAccount account, boolean action, int amount) {
        this.account = account;
        this.action = action;
        this.amount = amount;
    }

    @Override
    public void run() {
        if (action) {
            for (int i = 0; i < 1000; i++) {
                account.deposit(amount);
            }
        } else {
            for (int i = 0; i < 1000; i++) {
                account.withdraw(amount);
            }
        }

    }
}
