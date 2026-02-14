package org.sashank.Array;

import java.util.Arrays;

public class MergeTSortedArr {
    public static void merge(int[] arr1,int m,int[] arr2,int n){
        int[] merged=new int[m+n];
        int k=0;
        for(int i=0;i<m;i++){
            merged[k]=arr1[i];
            k++;
        }
        for(int j=0;j<n;j++){
            merged[k]=arr2[j];
            k++;
        }
        Arrays.sort(merged);
        for(int num:merged){
            System.out.print(num+" ");
        }
    }
    public static void main(String[] args) {
        int [] arr1={1,11,44,19};;
        int[] arr2={5,10,18};
        merge(arr1, arr1.length, arr2, arr2.length);
    }
}
