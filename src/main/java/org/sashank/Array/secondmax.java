package org.sashank.Array;

public class secondmax {
    public static void main(String[] args) {
        int[] arr={9,3,6,33,65,2,9};
        int max1;
        int max2;
        if(arr[0]>arr[1]){
            max1=arr[0];
            max2=arr[1];
        }
        else{
            max1=arr[1];
            max2=arr[0];
        }
        for(int i=2;i< arr.length;i++){

            if(arr[i]>max1){
                max2=max1;
                max1=arr[i];
            }
            else if(arr[i]>max2){
                max2=arr[i];
            }
        }

        System.out.println("the second largest element is : "+max2);
    }
}

//optimal solution

//class Solution {
//    public int secondLargestElement(int[] nums) {
//        if (nums == null || nums.length < 2) {
//            throw new IllegalArgumentException("Array must contain at least two elements.");
//        }
//
//        int max1 = Integer.MIN_VALUE;
//        int max2 = Integer.MIN_VALUE;
//
//        for (int num : nums) {
//            if (num > max1) {
//                max2 = max1;
//                max1 = num;
//            } else if (num > max2 && num < max1) {
//                max2 = num;
//            }
//        }
//
//        // If max2 was never updated, then no valid second largest exists
//        return (max2 == Integer.MIN_VALUE) ? -1 : max2;
//    }
//
//    public static void main(String args[]) {
//        Solution sol = new Solution();
//
//        int[] nums1 = {10, 20, 4, 45, 99, 99, 5};
//        System.out.println(sol.secondLargestElement(nums1)); // Output: 45
//
//        int[] nums2 = {10, 10, 10, 10, 10};
//        System.out.println(sol.secondLargestElement(nums2)); // Output: -1
//    }
//}