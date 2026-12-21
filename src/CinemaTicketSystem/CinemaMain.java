package CinemaTicketSystem;

public class CinemaMain {
    public static void main(String[] args) throws InterruptedException {
        Cinema cinema = new Cinema();

        MyThread t1 = new MyThread(cinema, 3, 1);
        MyThread t2 = new MyThread(cinema, 2, 2);
        MyThread t3 = new MyThread(cinema, 3, 3);
        MyThread t4 = new MyThread(cinema, 2, 4);
        MyThread t5 = new MyThread(cinema, 3, 5);
        MyThread t6 = new MyThread(cinema, 2, 6);
        MyThread t7 = new MyThread(cinema, 3, 7);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        t6.start();
        t7.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();
        t5.join();
        t6.join();
        t7.join();

        System.out.println("Remaining available seats: " + cinema.getFreeSeats());
    }
}
