package BankAccount;

public class BankAccountMain {
    void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();
        MyThread t1 = new MyThread(account, true, 10);
        MyThread t2 = new MyThread(account, true, 10);
        MyThread t3 = new MyThread(account, true, 10);
        MyThread t4 = new MyThread(account, true, 10);
        MyThread t5 = new MyThread(account, true, 10);
        MyThread t6 = new MyThread(account, false, 10);
        MyThread t7 = new MyThread(account, false, 10);
        MyThread t8 = new MyThread(account, false, 10);
        MyThread t9 = new MyThread(account, false, 10);
        MyThread t10 = new MyThread(account, false, 10);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        t6.start();
        t7.start();
        t8.start();
        t9.start();
        t10.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();
        t5.join();
        t6.join();
        t7.join();
        t8.join();
        t9.join();
        t10.join();

        System.out.println("Initial Balance: " + 1000);
        System.out.println("Total deposits: " + account.getTotalDeposits());
        System.out.println("Total withdrawals: " + account.getTotalWithdrawals());
        System.out.println("Final balance: " + account.getBalance());
    }
}
