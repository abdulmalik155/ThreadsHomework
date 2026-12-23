package classroom;

import java.util.concurrent.atomic.AtomicInteger;

// Umumiy resurs sinfi
class SharedResource {
    // Hisoblagich AtomicInteger turida
    private final AtomicInteger counter = new AtomicInteger(0);

    // Increment metodi - har chaqirilganda counterni 1 ga oshiradi
    public void increment() {
        counter.incrementAndGet(); // atomik amal: ++counter ga teng
    }

    // Hozirgi qiymatni qaytaradi
    public int getCounter() {
        return counter.get();
    }
}
