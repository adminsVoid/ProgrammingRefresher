package exercises;

public class RunnableThread {
    void main() throws InterruptedException {
        Runnable task = () -> {
            var threadName = Thread.currentThread().getName();
            for (int i = 0; i < 3; i++) {
                IO.println(threadName + " (runnable) index " + i);
                try {
                    Thread.sleep(80L);
                } catch (InterruptedException _) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        };

        var worker = Thread.ofPlatform().name("worker-", 0).unstarted(task);
        worker.start();
        worker.join();
        IO.println(Thread.currentThread().getName() + " resumed after join");
    }
}
