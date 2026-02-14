package org.sashank.Array;


import java.util.Arrays;
import java.util.Scanner;

public class Array1 {
    public static void main(String[] args) {


    //syntax
    //primitives are stored in stack whereas the non primitives store in heap memory
    int[] nums=new int[4];
    int[] nums2=new int[4];

    nums2=nums;

    Scanner sc= new Scanner(System.in);

    for(int i=0;i<nums.length;i++){
        System.out.println("enter a number to be stored in an array");
        nums[i]=sc.nextInt();

    }

        System.out.println(Arrays.toString(nums));

        nums[2]=100;
        System.out.println(Arrays.toString(nums));

        System.out.println(Arrays.toString(nums2));









    }
}
