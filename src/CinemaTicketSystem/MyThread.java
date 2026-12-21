package CinemaTicketSystem;

public class MyThread extends Thread {

    private final Cinema cinema;
    private final int seats;
    private final int customerCount;


    public MyThread(Cinema cinema, int seats, int customerCount) {
        this.cinema = cinema;
        this.seats = seats;
        this.customerCount = customerCount;
    }

    @Override
    public void run() {
        while(true){
            if(cinema.getCustomerCount() == customerCount){
                cinema.reserveSeat(seats);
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
