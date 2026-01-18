import java.util.LinkedList;
import java.util.List;

public class ThreadPool {
    private final List<Worker> workers;
    private final LinkedList<Runnable> taskQueue;
    private boolean isRunning;
    private static final int DEFAULT_POOL_SIZE = 4;

    public ThreadPool() {
        this(DEFAULT_POOL_SIZE);
    }

    public ThreadPool(int size) {
        taskQueue = new LinkedList<>();
        workers = new LinkedList<>();
        isRunning = true;

        for (int i = 0; i < size; i++) {
            Worker worker = new Worker();
            worker.start();
            workers.add(worker);
        }
    }
    public void add(Runnable task) {
        synchronized (taskQueue) {
            taskQueue.add(task);
            taskQueue.notify();  
        }
    }

    public void shutdown() {
        isRunning = false;
        for (Worker worker : workers) {
            worker.interrupt();
        }
        synchronized (taskQueue) {
            taskQueue.notifyAll();
        }
    }

    private class Worker extends Thread {
        public void run() {
            while (isRunning) {
                Runnable task = null;

                synchronized (taskQueue) {
                    while (taskQueue.isEmpty() && isRunning) {
                        try {
                            taskQueue.wait();
                        } catch (InterruptedException e) {
                            return;
                        }
                    }
                    if (!isRunning) {
                        break;
                    }

                    task = taskQueue.removeFirst();
                }

                try {
                    task.run();
                } catch (RuntimeException e) {
                    System.err.println("Task failed: " + e);
                }
            }
        }
    }

    public synchronized void resize(int newSize) {
        int currentSize = workers.size();

        if (newSize > currentSize) {
            for (int i = 0; i < newSize - currentSize; i++) {
                Worker worker = new Worker();
                worker.start();
                workers.add(worker);
            }
        } else if (newSize < currentSize) {
            for (int i = 0; i < currentSize - newSize; i++) {
                Worker worker = workers.remove(workers.size() - 1);
                worker.interrupt();
            }
        }
    }
}
