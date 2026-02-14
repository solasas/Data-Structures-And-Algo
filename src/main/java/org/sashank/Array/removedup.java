package org.sashank.Array;

class removedup {
    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        int i = 0; // slow pointer
        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[i]) {
                i++;
                nums[i] = nums[j];
            }
        }
        return i + 1; // length of unique elements
    }

    public static void main(String[] args) {
        int arr[]={2,2,6,8,9,33};
        System.out.println(removeDuplicates(arr));

    }
}
