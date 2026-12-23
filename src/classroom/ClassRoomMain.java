package classroom;

public class ClassRoomMain {
    /*public static void main(String[] args) throws InterruptedException {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        BankAccount bankAccount = new BankAccount();

        Thread t1 = new Thread() {
            @Override
            public void run() {
                for (int i = 0; i < 10_000; i++) {
                    bankAccount.withdraw(1);
                }
            }
        };

        Thread t2 = new Thread() {
            @Override
            public void run() {
                for (int i = 0; i < 20_000; i++) {
                    bankAccount.withdraw(1);
                }
            }
        };

        // thread-larni boshlash
        t1.start();
        t2.start();

        // thread-larni kutish
        t1.join();
        t2.join();

        System.out.println("Natija: " + bankAccount.getBalance());

    }
*/
    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) throws InterruptedException {

        /*Thread t1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread 1: lock1 ni oldi");

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                }

                synchronized (lock2) {
                    System.out.println("Thread 1: lock2 ni oldi");
                }
            }
            System.out.println("Thread 1 ishni tugatdi.");
        });

        Thread t2 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread 2: lock1 ni oldi");

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                }

                synchronized (lock2) {
                    System.out.println("Thread 2: lock2 ni oldi");
                }
            }
            System.out.println("Thread 2 ishni tugatdi.");
        });

        t1.start();
        t2.start();*/
     /*   SharedResource resource = new SharedResource();

// 1-thread - alohida yaratiladi
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1_000; i++) {
                resource.increment();
            }
        }, "Thread-1");

// 2-thread - alohida yaratiladi
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1_000; i++) {
                resource.increment();
            }
        }, "Thread-2");

// 3-thread - alohida yaratiladi
        Thread t3 = new Thread(() -> {
            for (int i = 0; i < 1_000; i++) {
                resource.increment();
            }
        }, "Thread-3");

// Threadlarni ishga tushiramiz
        t1.start();
        t2.start();
        t3.start();

// Barcha threadlar tugashini kutamiz
        t1.join();
        t2.join();
        t3.join();
*/
// Yakuniy natija: 3 * 1000 = 3000 bo'lishi kerak
//        System.out.println("Yakuniy counter qiymati: " + resource.getCounter());
        UserAccount account = new UserAccount();

        // 1-thread - alohida yaratiladi
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                account.deposit(1);
            }
        }, "Thread-1");

        // 2-thread - alohida yaratiladi
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                account.deposit(1);
            }
        }, "Thread-2");

        // 3-thread - alohida yaratiladi
        Thread t3 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                account.deposit(1);
            }
        }, "Thread-3");

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        // Yakuniy natija: 3 * 1000 = 3000 bo'lishi kerak
        System.out.println("Yakuniy holat: " + account.getUser());
    }

}
