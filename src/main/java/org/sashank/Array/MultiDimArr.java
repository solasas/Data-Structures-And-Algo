package org.sashank.Array;

import java.util.Arrays;
import java.util.Scanner;



public class MultiDimArr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] mda = new int[3][4];

        for (int row = 0; row < mda.length; row++) {
            for (int j = 0; j < mda[row].length; j++) {
                mda[row][j] = sc.nextInt();
            }
        }
        System.out.println(Arrays.toString(mda));

        for (int row = 0; row < mda.length; row++) {
            for (int j = 0; j < mda[row].length; j++) {
                System.out.print(mda[row][j] + " ");
            }
            System.out.println();
        }

        for(int row = 0; row < mda.length; row++) {
            System.out.println(Arrays. toString(mda[row])) ;
    }

        for (int[] a : mda) {
        System.out. println(Arrays.toString(a));
    }
    }
}