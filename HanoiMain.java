import java.util.Scanner;
import java.math.BigInteger;

/**
 * @author Michael
 * Main class for Hanoi puzzle
 * ignore my dumb jokes
 */
public class HanoiMain {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print(" Tower of Hanoi ");
        System.out.println("\n Robot vs Monkey Edition");
        int disks = getPositiveInt("Enter the number of disks: ");
        System.out.println("\n Solving Tower of Hanoi for " + disks + " disk(s)");

        BigInteger movesBigInt = HanoiUtil.hanoiMovesBigInt(disks);

        long StartTime = System.nanoTime();
        HanoiUtil.solveHanoi(disks, 'A', 'C', 'B');
        long EndTime = System.nanoTime();
        double timeSeconds = (EndTime - StartTime) / 1_000_000_000.0;
        System.out.println("Time taken to solve: " + timeSeconds + " seconds");

        System.out.println("System Results");
        System.out.println("Disks: " + disks);
        System.out.println("Moves: " + formatBigInteger(movesBigInt));
        System.out.println("Time: " + formatTimeBigInt(BigInteger.valueOf((long) timeSeconds)));
        System.out.println("Speed: " + formatBigInteger(BigInteger.valueOf((long) (movesBigInt.longValue() / timeSeconds))) + " moves per second");

        System.out.println("\nHypothetical Human Results(1 second per move)");
        System.out.println("Disks: " + disks);
        System.out.println("Moves: " + formatBigInteger(movesBigInt));
        System.out.println("Time: " + formatTimeBigInt(movesBigInt));
        System.out.println("Speed: 1 move per second");

        System.out.println("\nMan vs Machine Hanoi SHOWDOWN");
        BigInteger manSeconds = movesBigInt;
        BigInteger systemSecondsBig = BigInteger.valueOf((long)Math.ceil(timeSeconds));
        if (systemSecondsBig.compareTo(BigInteger.ZERO) > 0) {
            BigInteger speedupFactor = manSeconds.divide(systemSecondsBig);
            System.out.println("System Time: " + formatTimeBigInt(systemSecondsBig));
            System.out.println("Human Time: " + formatTimeBigInt(manSeconds));
            System.out.println("Speedup Factor: " + formatBigInteger(speedupFactor) + "x faster");
        } else {
            System.out.println("Robot Time: Less than a second");
        }
    }

    private static int getPositiveInt(String prompt) {
        int value;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                scanner.nextLine();
                if (value > 0) {
                    return value;
                } else {
                    System.out.println("Invalid input. Please enter a positive integer: ");
                    scanner.next();
                }
            } else {
                String badInput = scanner.next();
                System.out.println("Invalid input \"" + badInput + "\". Please enter a positive integer: ");
            }
        }
    }

    private static String formatBigInteger(BigInteger n) {
        String s = n.toString();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (i > 0 && (s.length() - i) % 3 == 0) {
                result.append(',');
            }
            result.append(s.charAt(i));
        }
        return result.toString();
    }

    private static String formatTimeBigInt(BigInteger seconds) {
        BigInteger SEC_PER_MIN = BigInteger.valueOf(60);
        BigInteger SEC_PER_HOUR = BigInteger.valueOf(3600);
        BigInteger SEC_PER_DAY = BigInteger.valueOf(86400);
        BigInteger SEC_PER_YEAR = BigInteger.valueOf(31536000L);

        BigInteger years = seconds.divide(SEC_PER_YEAR);
        seconds = seconds.mod(SEC_PER_YEAR);
        BigInteger days = seconds.divide(SEC_PER_DAY);
        seconds = seconds.mod(SEC_PER_DAY);
        BigInteger hours = seconds.divide(SEC_PER_HOUR);
        seconds = seconds.mod(SEC_PER_HOUR);
        BigInteger minutes = seconds.divide(SEC_PER_MIN);
        seconds = seconds.mod(SEC_PER_MIN);

        StringBuilder sb = new StringBuilder();
        if (years.compareTo(BigInteger.ZERO) > 0) {
            sb.append(years).append(" years ");
        }
        if (days.compareTo(BigInteger.ZERO) > 0) {
            sb.append(days).append(" days ");
        }
        if (hours.compareTo(BigInteger.ZERO) > 0) {
            sb.append(hours).append(" hours ");
        }
        if (minutes.compareTo(BigInteger.ZERO) > 0) {
            sb.append(minutes).append(" minutes ");
        }
        sb.append(seconds).append(" seconds");
        return sb.toString().trim();
    }
}