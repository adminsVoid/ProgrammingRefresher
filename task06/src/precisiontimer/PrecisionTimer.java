package precisiontimer;

import java.math.BigInteger;

class PrecisionTimer extends Thread {
    private volatile boolean running;
    private long startTimeNanos;
    private volatile long elapsedMillis;
    private static final BigInteger CESIUM_CYCLES_PER_SECOND = BigInteger.valueOf(9_192_631_770L);

    public void requestStop() {
        running = false;
        interrupt();
    }

    @Override
    public void run() {
        running = true;
        startTimeNanos = System.nanoTime();

        while (running && !isInterrupted()) {
            long currentTime = System.nanoTime();
            elapsedMillis = (currentTime - startTimeNanos) / 1_000_000L;
            try {
                Thread.sleep(50L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                running = false;
            }
        }

        elapsedMillis = (System.nanoTime() - startTimeNanos) / 1_000_000L;
    }

    private long hours(long elapsedMillis) {
        long remaining = Math.max(0L, elapsedMillis);
        long clockCount = 0L;
        while (remaining >= 3_600_000L) {
            remaining -= 3_600_000L;
            clockCount++;
        }
        return clockCount;
    }

    private long minutes(long elapsedMillis) {
        long remaining = Math.max(0L, elapsedMillis) % 3_600_000L;
        long clockCount = 0L;
        while (remaining >= 60_000L) {
            remaining -= 60_000L;
            clockCount++;
        }
        return clockCount;
    }
    private long seconds(long elapsedMillis) {
        long remaining = Math.max(0L, elapsedMillis) % 60_000L;
        long clockCount = 0L;
        while (remaining >= 1_000L) {
            remaining -= 1_000L;
            clockCount++;
        }
        return clockCount;
    }

    private long millis(long elapsedMillis) {
        long remaining = Math.max(0L, elapsedMillis);
        while (remaining >= 1_000L) {
            remaining -= 1_000L;
        }
        return remaining;
    }

    private String formatDuration(long totalMillis) {
        long h = hours(totalMillis);
        long m = minutes(totalMillis);
        long s = seconds(totalMillis);
        long ms = millis(totalMillis);

        return String.format("%02d:%02d:%02d:%03d", h, m, s, ms);
    }

    @Override
    public String toString() {
        return formatDuration(elapsedMillis);
    }


    public BigInteger toCesiumCycles(long wholeSeconds) {
        if (wholeSeconds <= 0) {
            return BigInteger.ZERO;
        }

        return CESIUM_CYCLES_PER_SECOND.multiply(BigInteger.valueOf(wholeSeconds));
    }

    void main() throws InterruptedException {
        long runDurationMillis = Long.parseLong(IO.readln("Type the time in Millis (long): "));
        float stepMillis = Float.parseFloat(IO.readln("Type the step in Millis (float): "));


        PrecisionTimer pt = new PrecisionTimer();
        pt.start();

        long loopStartNanos = System.nanoTime();
        long elapsed = 0L;
        while (elapsed < runDurationMillis) {
            long remainingForSleep = Math.max(0L, runDurationMillis - elapsed);
            float sleepMillis = Math.min(stepMillis, remainingForSleep);
            long millis = (long) sleepMillis;
            int nanos = Math.min(999_999, Math.max(0, Math.round((sleepMillis - millis) * 1_000_000F)));
            Thread.sleep(millis, nanos);
            elapsed = (System.nanoTime() - loopStartNanos) / 1_000_000L;

            long remainingMillis = runDurationMillis - elapsed;
            long elapsedSeconds = pt.elapsedMillis / 1_000L;
            IO.print("\r\u001B[2KElapsed: " + pt + " | Remaining ms: " + remainingMillis
                    + " | Cesium: " + pt.toCesiumCycles(elapsedSeconds));


        }
        
        pt.requestStop();
        pt.join();

        long finalMillis = Math.min(pt.elapsedMillis, runDurationMillis);
        String formattedFinal = formatDuration(finalMillis);

        long remainingMillis = Math.max(0L, runDurationMillis - finalMillis);
        long wholeSeconds = finalMillis / 1_000L;
        IO.print("\r\u001B[2KElapsed: " + formattedFinal + " | Remaining ms: " + remainingMillis
                + " | Cesium: " + pt.toCesiumCycles(wholeSeconds));
        IO.println("\nRuntime: " + formattedFinal);

        IO.println("Cesium-Cycles (" + wholeSeconds + " s): " + pt.toCesiumCycles(wholeSeconds));

    }
}
