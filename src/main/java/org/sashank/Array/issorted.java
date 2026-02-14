package org.sashank.Array;

public class issorted {
    static boolean sorted(int[] arr) {

        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
               return false;


            }

        }
        return true;
    }
    public static void main(String[] args) {
        int[] arr={4,5,2,5,7};
        System.out.println(sorted(arr));
    }
}
