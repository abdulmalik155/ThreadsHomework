package FiveThreads;

public class Counter {
    private int counter = 0;

    public synchronized void incrementAndPrint(int start, int end) {
        while (start <= end) {
            System.out.println(Thread.currentThread().getName() + " -> " + start);
            start++;
            counter++;
        }
    }

    public int getCounter() {
        return counter;
    }
}
