package org.sashank.Searching.Linear;

public class Linear {
    public static void main(String[] args) {
        int[] arr={1,6575,8696,5862397};
        System.out.println(search(arr,765432 ));

    }

    static int search(int[] arr,int target) {

        if (arr.length == 0) {
            return -1;
        }

        for (int index = 0; index < arr.length; index++) {

            if(arr[index]==target){

                return index;
            }

        }
        return -1;
    }
}
