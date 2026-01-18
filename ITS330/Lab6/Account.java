public class Account {
    private int balance = 0;

    public void addTwoPennies() {
        balance += 2;
    }

    public int getBalance() {
        return balance;
    }

    public static void main(String[] args) throws InterruptedException {
        Account account = new Account();
        int numThreads = 1000;
        Thread[] threads = new Thread[numThreads];
        for (int i = 0; i < numThreads; i++) {
            threads[i] = new Thread(() -> account.addTwoPennies());
            threads[i].start();
        }
        for (int i = 0; i < numThreads; i++) {
            threads[i].join();
        }
        System.out.println("Final balance: " + account.getBalance());
    }
}
