
import java.util.Scanner;

public class InsertionSort {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of requests: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter priority values:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Original priorities: ");

        for (int x : a) {
            System.out.print(x + " ");
        }

        int comparisons = 0;
        int shifts = 0;

        for (int i = 1; i < n; i++) {

            int key = a[i];
            int j = i - 1;

            while (j >= 0) {

                comparisons++;

                if (a[j] > key) {
                    a[j + 1] = a[j];
                    shifts++;
                    j--;
                } else {
                    break;
                }
            }

            a[j + 1] = key;
        }

        System.out.print("\nSorted priorities: ");

        for (int x : a) {
            System.out.print(x + " ");
        }

        System.out.println("\nComparisons: " + comparisons);
        System.out.println("Shifts: " + shifts);

        sc.close();
    }
}
