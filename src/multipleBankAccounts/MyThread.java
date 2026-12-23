package multipleBankAccounts;

public class MyThread extends Thread {

    private BankService bankService;
    private Account from;
    private Account to;
    private int amount;
    public MyThread(Account from, Account to, int amount, BankService bankService) {
        this.from = from;
        this.to = to;
        this.amount = amount;
        this.bankService = bankService;
    }

    @Override
    public void run() {
            bankService.transfer(from, to, amount);
    }


}
