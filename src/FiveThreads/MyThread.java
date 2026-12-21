package FiveThreads;

public class MyThread extends Thread {

    private final Counter counter;
    private final int start;
    private final int end;

    public MyThread(Counter counter, int start, int end) {
        this.counter = counter;
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        while(true){
            if (counter.getCounter() == start - 1) {
                counter.incrementAndPrint(start, end);
                return;
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }


}
