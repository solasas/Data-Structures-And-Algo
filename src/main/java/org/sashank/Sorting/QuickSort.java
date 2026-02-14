package org.sashank.Sorting;

import java.util.Scanner;

public class QuickSort {

    // Function to perform QuickSort
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int j = partition(arr, low, high);  // Partition index
            quickSort(arr, low, j - 1);         // Sort left part
            quickSort(arr, j + 1, high);        // Sort right part
        }
    }

    // Partition function (based on the whiteboard steps)
    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[low]; // Step 1: First element as pivot
        int i = low;
        int j = high;

        // Step 3: Repeat until i < j
        while (i < j) {
            // Step 3.1: Increment i while arr[i] <= pivot
            while (i <= high - 1 && arr[i] <= pivot) {
                i++;
            }

            // Step 3.2: Decrement j while arr[j] > pivot
            while (arr[j] > pivot) {
                j--;
            }

            // Step 3.3: Swap arr[i] and arr[j] if i < j
            if (i < j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Step 4: Swap arr[j] with pivot
        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;

        // j is the position of pivot
        return j;
    }

    // Main method to test
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        quickSort(arr, 0, n - 1);

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
