import java.util.Scanner;

public class GrowthAnalysis {

    // Constant Time - O(1)
    static long constantTime(int n) {
        long count = 0;
        count++; // One fixed operation
        return count;
    }

    // Linear Time - O(n)
    static long linearTime(int n) {
        long count = 0;
        for (int i = 0; i < n; i++) {
            count++;
        }
        return count;
    }

    // Quadratic Time - O(n^2)
    static long quadraticTime(int n) {
        long count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                count++;
            }
        }
        return count;
    }

    // Logarithmic Time - O(log n)
    static long logarithmicTime(int n) {
        long count = 0;
        for (int i = 1; i <= n; i *= 2) {
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of input sizes: ");
        int m = sc.nextInt();

        int[] sizes = new int[m];
        System.out.println("Enter input sizes:");
        for (int i = 0; i < m; i++) {
            sizes[i] = sc.nextInt();
        }

        System.out.println("\nAlgorithm Growth Analysis");
        System.out.println("-----------------------------------------------");
        System.out.printf("%-10s %-10s %-10s %-10s %-10s%n",
                "Input(n)", "O(1)", "O(n)", "O(n^2)", "O(log n)");
        System.out.println("-----------------------------------------------");

        for (int n : sizes) {
            System.out.printf("%-10d %-10d %-10d %-10d %-10d%n",
                    n,
                    constantTime(n),
                    linearTime(n),
                    quadraticTime(n),
                    logarithmicTime(n));
        }

        System.out.println("-----------------------------------------------");
        sc.close();
    }
}