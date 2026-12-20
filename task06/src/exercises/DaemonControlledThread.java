package exercises;

public class DaemonControlledThread {
    private boolean stopRequested = false;

    public void requestStop() {
        stopRequested = true;
    }

    public Thread createMonitorThread() {
        return Thread.ofPlatform()
                .daemon(true)
                .name("monitor-daemon")
                .unstarted(() -> {
                    while (!stopRequested) {
                        IO.println(Thread.currentThread().getName() + " daemon tick");
                        try {
                            Thread.sleep(120L);
                        } catch (InterruptedException _) {
                            Thread.currentThread().interrupt();
                            break;
                        }
                    }
                });
    }

    void main() throws InterruptedException {
        var monitor = createMonitorThread();
        monitor.start();

        Thread.sleep(300L);
        requestStop();
        monitor.join(500L);
    }
}
