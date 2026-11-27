import java.util.Scanner;

public class LinearSearch {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, key;
        boolean found = false;
        int comparisons = 0;

        System.out.print("Enter number of service requests: ");
        n = sc.nextInt();

        int[] requests = new int[n];
        System.out.println("Enter request IDs:");
        for (int i = 0; i < n; i++) {
            requests[i] = sc.nextInt();
        }

        System.out.print("Enter request ID to search: ");
        key = sc.nextInt();

        // Linear Search
        for (int i = 0; i < n; i++) {
            comparisons++;
            if (requests[i] == key) {
                found = true;
                System.out.println("Request found at position: " + (i + 1));
                break;
            }
        }

        if (!found) {
            System.out.println("Request ID not found.");
        }

        System.out.println("Number of comparisons: " + comparisons);

        sc.close();
    }
}