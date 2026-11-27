import java.util.Scanner;

public class RecurrenceAnalysis {

    // Recurrence 1: T(n) = T(n-1) + 1
    static long recurrence1(int n) {
        if (n == 1)
            return 1;
        return recurrence1(n - 1) + 1;
    }

    // Recurrence 2: T(n) = 2T(n/2) + n
    static long recurrence2(int n) {
        if (n == 1)
            return 1;
        return 2 * recurrence2(n / 2) + n;
    }

    // Recurrence 3: T(n) = 2T(n/2) + 1
    static long recurrence3(int n) {
        if (n == 1)
            return 1;
        return 2 * recurrence3(n / 2) + 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter input size (power of 2): ");
        int n = sc.nextInt();

        if (n < 1 || (n & (n - 1)) != 0 || n > 4096) {
            System.out.println("Enter a positive power of 2 up to 4096.");
            sc.close();
            return;
        }

        System.out.println("\nRecurrence Relation Analysis");
        System.out.println("------------------------------------------");
        System.out.println("Input size: " + n);

        System.out.println("\nRecurrence 1: T(n) = T(n-1) + 1");
        System.out.println("Calculated value: " + recurrence1(n));
        System.out.println("Time Complexity: Theta(n)");

        System.out.println("\nRecurrence 2: T(n) = 2T(n/2) + n");
        System.out.println("Calculated value: " + recurrence2(n));
        System.out.println("Time Complexity: Theta(n log n)");

        System.out.println("\nRecurrence 3: T(n) = 2T(n/2) + 1");
        System.out.println("Calculated value: " + recurrence3(n));
        System.out.println("Time Complexity: Theta(n)");

        System.out.println("------------------------------------------");
        sc.close();
    }
}