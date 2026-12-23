package classroom;

import java.util.concurrent.atomic.AtomicReference;

// Umumiy resurs class
class UserAccount {
    // User obyektini AtomicReference ichida saqlaymiz
    private final AtomicReference<User> currentUser =
        new AtomicReference<>(new User("Ali", 0));

    // Balansni oshirish metodi - thread-safe
    public void deposit(int amount) {
        // updateAndGet: eski User'dan yangi User yaratadi (immutable update)
        currentUser.updateAndGet(user ->
            new User(user.getName(), user.getBalance() + amount)
        );
    }

    public User getUser() {
        return currentUser.get();
    }
}
