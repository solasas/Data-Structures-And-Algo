package org.sashank.Array;

import java.util.ArrayList;

public class Alternatives {

    public static void main(String[] args) {
        int[] arr=new int[]{1,2,3,4,5,6};
                ArrayList<Integer> result = new ArrayList<>();
                for (int i = 0; i < arr.length; i += 2) {
                    result.add(arr[i]);
                }
        System.out.println(result);
            }

        }

