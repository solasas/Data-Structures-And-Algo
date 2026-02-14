package org.sashank.DynamicProgramming.MatrixMul;
import java.util.*;
public class MatrixMul2 {

    static int[][] dp;        // DP table for storing minimum cost
    static int[][] bracket;   // To store the split point (k)
    static int n;             // Number of dimensions
    static int[] arr;         // Dimensions array

    // Function to print the optimal parenthesization
    static String printOptimal(int i, int j) {
        if (i == j) {
            return "M" + i;
        }
        return "(" + printOptimal(i, bracket[i][j]) + printOptimal(bracket[i][j] + 1, j) + ")";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of matrices: ");
        n = sc.nextInt() + 1; // n = number of matrices + 1 (for dimensions)

        arr = new int[n];
        System.out.println("Enter the dimensions array (size " + n + "): ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        dp = new int[n][n];
        bracket = new int[n][n];

        // Initialize diagonal to zero (single matrix)
        for (int i = 1; i < n; i++) {
            dp[i][i] = 0;
        }

        // l = chain length
        for (int l = 2; l < n; l++) {
            for (int i = 1; i < n - l + 1; i++) {
                int j = i + l - 1;
                dp[i][j] = Integer.MAX_VALUE;

                // Try all possible places to split the chain
                for (int k = i; k < j; k++) {
                    int q = dp[i][k] + dp[k + 1][j] + arr[i - 1] * arr[k] * arr[j];
                    if (q < dp[i][j]) {
                        dp[i][j] = q;
                        bracket[i][j] = k;
                    }
                }
            }
        }

        System.out.println("\nMinimum number of multiplications: " + dp[1][n - 1]);
        System.out.println("Optimal Parenthesization: " + printOptimal(1, n - 1));
    }
}
