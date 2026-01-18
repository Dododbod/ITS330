public class Test {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(100.0);

        // Creating threads for different transaction
        Thread thread1 = new Thread((new MyRunnable(account, false, 250))); 
        Thread thread2 = new Thread((new MyRunnable(account, true, 100))); 
        Thread thread3 = new Thread((new MyRunnable(account, false, 50))); 
        Thread thread4 = new Thread((new MyRunnable(account, false, 100))); 
        Thread thread5 = new Thread((new MyRunnable(account, true, 200))); 
        
        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
        thread5.start();
    }
}