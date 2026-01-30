import java.util.Scanner;

public class Stopwatch {

    // Static method to get start time
    public static long start() {
        return System.currentTimeMillis();
    }

    // Static method to get end time
    public static long stop() {
        return System.currentTimeMillis();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Press Enter to start the Stopwatch");
        sc.nextLine();
        long startTime = start();

        System.out.println("Press Enter to stop the Stopwatch");
        sc.nextLine();
        long endTime = stop();

        long elapsedTime = endTime - startTime;

        System.out.println("Elapsed Time: " + elapsedTime + " milliseconds");
    }
}
