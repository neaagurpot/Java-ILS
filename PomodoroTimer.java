import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class PomodoroTimer {
    private static final int FOCUS_TIME = 25 * 60;  // 25 minutes in seconds
    private static final int SHORT_BREAK = 5 * 60;  // 5 minutes in seconds
    private static final int LONG_BREAK = 15 * 60;  // 15 minutes in seconds
    private static int sessionCount = 0;
    private static Timer timer;
    private static int secondsLeft;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("🍅 Pomodoro Timer Started!");
        System.out.println("Press ENTER to begin your first focus session...");
        sc.nextLine();

        startFocusSession();
    }

    private static void startFocusSession() {
        sessionCount++;
        System.out.println("\n🔴 Focus Session " + sessionCount + " started! Stay focused!");
        startTimer(FOCUS_TIME, true);
    }

    private static void startBreakSession(boolean shortBreak) {
        if (shortBreak) {
            System.out.println("\n🟢 Time for a short break! (5 minutes)");
            startTimer(SHORT_BREAK, false);
        } else {
            System.out.println("\n🌴 Time for a long break! (15 minutes)");
            startTimer(LONG_BREAK, false);
        }
    }

    private static void startTimer(int duration, boolean isFocus) {
        timer = new Timer();
        secondsLeft = duration;

        TimerTask task = new TimerTask() {
            public void run() {
                int minutes = secondsLeft / 60;
                int seconds = secondsLeft % 60;
                System.out.printf("\r⏳ Time left: %02d:%02d", minutes, seconds);
                secondsLeft--;

                if (secondsLeft < 0) {
                    timer.cancel();
                    if (isFocus) {
                        if (sessionCount % 4 == 0) {
                            startBreakSession(false); // Long break after 4 sessions
                        } else {
                            startBreakSession(true); // Short break otherwise
                        }
                    } else {
                        System.out.println("\n✅ Break over! Back to work!");
                        startFocusSession();
                    }
                }
            }
        };
        timer.scheduleAtFixedRate(task, 0, 1000);
    }
}