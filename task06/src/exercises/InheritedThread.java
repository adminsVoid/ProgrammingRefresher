package exercises;

public class InheritedThread extends Thread{
    private int stepCount = 0;

    @Override
    public void run() {
        while (stepCount < 3) {
            stepCount++;
            IO.println(getName() + " (inherited) step " + stepCount);
            sleepQuietly(100L);
        }
    }

    private void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException _) {
            interrupt();
        }
    }

    void main() {
        var first = new InheritedThread();
        var second = new InheritedThread();
        first.start();
        second.start();
    }
}
