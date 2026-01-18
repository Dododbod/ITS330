public class BankAccount {
    private double balance;
    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }
    public synchronized void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited " + amount + ", new balance: " + balance);
        notifyAll();
    }
    public synchronized void withdraw(double amount) {
        while (balance < amount) {
            try {
                System.out.println("Insufficient funds for withdrawal of " + amount + ", waiting...");
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        balance -= amount;
        System.out.println("Withdrew " + amount + ", new balance: " + balance);
    }
    public synchronized double getBalance() {
        return balance;
    }
}
