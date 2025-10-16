import java.text.SimpleDateFormat;
import java.util.Date;

class Clock {
    private String currentTime;

    // Method to continuously update the time
    public synchronized void updateTime() {
        SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss dd-MM-yyyy");
        this.currentTime = formatter.format(new Date());
    }

    // Method to get the current time
    public synchronized String getTime() {
        return this.currentTime;
    }
}

class TimeUpdater extends Thread {
    private Clock clock;

    public TimeUpdater(Clock clock) {
        this.clock = clock;
    }

    public void run() {
        while (true) {
            clock.updateTime();
            try {
                Thread.sleep(1000); // Update time every second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class TimeDisplay extends Thread {
    private Clock clock;

    public TimeDisplay(Clock clock) {
        this.clock = clock;
        setPriority(Thread.MAX_PRIORITY); // High priority for displaying time
    }

    public void run() {
        while (true) {
            System.out.println(clock.getTime());
            try {
                Thread.sleep(1000); // Display time every second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class ClockApp {
    public static void main(String[] args) {
        Clock clock = new Clock();

        TimeUpdater updater = new TimeUpdater(clock);
        TimeDisplay display = new TimeDisplay(clock);

        updater.setPriority(Thread.MIN_PRIORITY); // Low priority for updating time
        updater.start();
        display.start();
    }
}
