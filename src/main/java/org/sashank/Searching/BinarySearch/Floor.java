package org.sashank.Searching.BinarySearch;

public class Floor {
    public static void main(String[] args) {
        int[] arr={1,5,10,15,33,44};
        int target=9;
        System.out.println(floor(arr,target));
    }
    //greatest number <=target
    static int floor(int[] arr, int target){
        if (target < arr[0]) {
            return -1; // no floor exists
        }
        int start=0;
        int end=arr.length-1;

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
        return end;
    }
}
