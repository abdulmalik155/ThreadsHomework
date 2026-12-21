package CinemaTicketSystem;

public class Cinema {
    private int freeSeats = 10;

    public int getCustomerCount() {
        return customerCount;
    }

    private int customerCount = 1;

    public synchronized void reserveSeat(int seats) {
        System.out.println(Thread.currentThread().getName() + ": Customer " + customerCount + " wants to book: " + seats);
        if (freeSeats > 0) {
            if (freeSeats >= seats) {
                freeSeats -= seats;
                System.out.println(Thread.currentThread().getName() + ": Customer " + customerCount + " successfully booked " + seats + " seats.");
            } else {
                System.out.println(Thread.currentThread().getName() + ": Customer " + customerCount + " booking failed. Not enough seats. ");
            }
        } else {
            System.out.println(Thread.currentThread().getName() + ": Customer " + customerCount + " booking failed. Not enough seats. equal to zero");
        }
        customerCount++;
    }

    public int getFreeSeats() {
        return freeSeats;
    }
}
