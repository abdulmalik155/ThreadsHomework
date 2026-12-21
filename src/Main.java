import FiveThreads.Counter;
import FiveThreads.MyThread;

public class Main {

    void main() throws InterruptedException {
        Counter counter = new Counter();
        MyThread t1 = new MyThread(counter, 1, 10);
        MyThread t2 = new MyThread(counter, 11,20);
        MyThread t3 = new MyThread(counter, 21, 30);
        MyThread t4 = new MyThread(counter, 31, 40);
        MyThread t5 = new MyThread(counter, 41, 50);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }

}