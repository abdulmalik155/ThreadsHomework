public class Main {

    void main() throws InterruptedException {
        Counter counter = new Counter();
        MyThread t1 = new MyThread(counter);
        MyThread t2 = new MyThread(counter);
        MyThread t3 = new MyThread(counter);
        MyThread t4 = new MyThread(counter);
        MyThread t5 = new MyThread(counter);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }

}