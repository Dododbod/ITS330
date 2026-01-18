


public class AccountUpdate {
    private int balance = 0;
    public synchronized void addTwoPennies() {
        balance += 2;
    }
    public int getBalance() {
        return balance;
    }
}