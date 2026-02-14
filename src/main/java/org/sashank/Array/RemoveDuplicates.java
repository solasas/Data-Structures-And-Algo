package org.sashank.Array;

import java.util.HashMap;
import java.util.Map;

public class RemoveDuplicates {
    public static void removeDuplicates(int[] nums) {
        int n=nums.length;
        Map<Integer,Integer> m=new HashMap<>();
        for(int i=0;i<n;i++){
            m.put(nums[i],m.getOrDefault(nums[0],0)+1);

        }
        for(int i=0;i<m.size();i++){
            System.out.println(m.get(nums[i]));
        }

    }

    public static void main(String[] args) {
        int[] arr={1,3,4,5,6,8,8};
        removeDuplicates(arr);
    }
}
