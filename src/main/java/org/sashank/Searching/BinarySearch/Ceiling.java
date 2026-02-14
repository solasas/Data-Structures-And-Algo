package org.sashank.Searching.BinarySearch;

public class Ceiling {

    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8};
        int target=7;
        System.out.println(ceiling(arr,target));
    }
    //smallest num >= target
    static int ceiling(int[] arr, int target){
        int start=0;
        int end=arr.length-1;

        if (target > arr[arr.length - 1]) {
            return -1; // no ceiling exists
        }

        while(start<=end){
            int mid=(start+end)/2;
            //or mid=start+(end-start)/2 is better way to find mid
            if(target<arr[mid]){
                end=mid-1;
            }
            else if(target>arr[mid]){
                start=mid+1;
            }
            else{
                return mid;
            }

        }
        //returning the index not number
        return start;
    }

}
