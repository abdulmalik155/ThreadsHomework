public class MyThread extends Thread {

    private Counter counter;

    public MyThread(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        synchronized (counter) {
            while(!counter.getStatus()){
                try {
                    wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            counter.setStatus(false);
            for (int i = 0; i < 10; i++) {
                counter.incrementAndPrint();
            }
            counter.setStatus(true);
            notifyAll();
        }
    }


}
