package classroom;

// Oddiy User klassi (immutable - o'zgarmas)
class User {
    private final String name;
    private final int balance;

    public User(String name, int balance) {
        this.name = name;
        this.balance = balance;
    }

    public String getName() { return name; }
    public int getBalance() { return balance; }

    @Override
    public String toString() {
        return "User{name='" + name + "', balance=" + balance + "}";
    }
}
