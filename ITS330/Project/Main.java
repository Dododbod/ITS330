public class Main {
    public static void main(String[] args) 
    {
        ThreadPool pool = new ThreadPool(2);
        System.out.println("Thread pool created with size 2.");
        for (int i = 0; i < 5; i++) {
            int taskNum = i;
            pool.add(() -> {
                System.out.println("Running task " + taskNum + " on " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1500);
                } catch (InterruptedException ignored) {}
            });
        }
        try {
            Thread.sleep(2000);
        } catch (InterruptedException ignored) {}
        
        System.out.println("Resizing pool to 5 threads...");
        pool.resize(5);
        for (int i = 5; i < 10; i++) {
            int taskNum = i;
            pool.add(() -> {
                System.out.println("Running task " + taskNum + " on " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ignored) {}
            });
        }
        try {
            Thread.sleep(4000);
        } catch (InterruptedException ignored) {}
        
        System.out.println("Resizing pool down to 2 threads...");
        pool.resize(2);
        for (int i = 10; i < 13; i++) {
            int taskNum = i;
            pool.add(() -> {
                System.out.println("Running task " + taskNum + " on " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ignored) {}
            });
        }
        try {
            Thread.sleep(5000);
        } catch (InterruptedException ignored) {}
        
        System.out.println("Shutting down thread pool.");
        pool.shutdown();
    }
}