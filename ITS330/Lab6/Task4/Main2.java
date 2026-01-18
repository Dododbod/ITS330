

public class Main2 {
    public static void main(String[] args) throws InterruptedException {
        AccountUpdate account = new AccountUpdate();
        int numThreads = 1500; 

        Thread[] threads = new Thread[numThreads];
        for (int i = 0; i < numThreads; i++) {
            threads[i] = new Thread(new AddTwoPennies(account));
            threads[i].start();
        }
        for (int i = 0; i < numThreads; i++) {
            threads[i].join();
        }
        System.out.println("Final balance: " + account.getBalance()); 
    }
}