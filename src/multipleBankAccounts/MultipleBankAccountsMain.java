package multipleBankAccounts;

public class MultipleBankAccountsMain {
    public static void main(String[] args) throws InterruptedException {

        Account a = new Account(1_000_000);
        Account b = new Account(2_000_000);
        BankService bankService = new BankService();

        System.out.println("Account A: " + a.getBalance());
        System.out.println("Account B: " + b.getBalance());
        System.out.println("Total balance: " + (a.getBalance() + b.getBalance()));

        MyThread[] threads = new MyThread[30000];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = i % 2 == 0
                    ? new MyThread(a, b, i, bankService)
                    : new MyThread(b, a, i, bankService);
        }

        for (MyThread thread : threads) {
            thread.start();
        }
        for (MyThread thread : threads) {
            thread.join();
        }

        System.out.println("Account A: " + a.getBalance());
        System.out.println("Account B: " + b.getBalance());
        System.out.println("Total balance: " + (a.getBalance() + b.getBalance()));


    }

}
