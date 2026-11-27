import java.util.Scanner;

class LCS {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read two strings
        System.out.print("Enter Version 1: ");
        String s1 = sc.nextLine();

        System.out.print("Enter Version 2: ");
        String s2 = sc.nextLine();

        int m = s1.length();
        int n = s2.length();

        // Create DP table
        int[][] dp = new int[m + 1][n + 1];

        // Fill the DP table
        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= n; j++) {

                if (s1.charAt(i - 1) ==
                    s2.charAt(j - 1)) {

                    dp[i][j] = dp[i - 1][j - 1] + 1;
                }
                else {

                    dp[i][j] = Math.max(
                        dp[i - 1][j],
                        dp[i][j - 1]
                    );
                }
            }
        }

        // Display DP table
        System.out.println("\nDynamic Programming Table:");

        System.out.print("    ");

        for (int j = 0; j < n; j++) {
            System.out.print(s2.charAt(j) + " ");
        }

        System.out.println();

        for (int i = 0; i <= m; i++) {

            if (i == 0)
                System.out.print("  ");
            else
                System.out.print(s1.charAt(i - 1) + " ");

            for (int j = 0; j <= n; j++) {
                System.out.print(dp[i][j] + " ");
            }

            System.out.println();
        }

        // Backtracking to find LCS
        int i = m;
        int j = n;

        StringBuilder lcs = new StringBuilder();

        while (i > 0 && j > 0) {

            if (s1.charAt(i - 1) ==
                s2.charAt(j - 1)) {

                lcs.append(s1.charAt(i - 1));

                i--;
                j--;
            }
            else if (dp[i - 1][j] >= dp[i][j - 1]) {

                i--;
            }
            else {

                j--;
            }
        }

        // Reverse to obtain correct sequence
        lcs.reverse();

        // Display results
        System.out.println("\nLongest Common Subsequence: "
                           + lcs);

        System.out.println("Length of LCS: " +
                           dp[m][n]);

        sc.close();
    }
}
