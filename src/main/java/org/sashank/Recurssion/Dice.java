package org.sashank.Recurssion;

import java.util.ArrayList;

public class Dice {
    public static void main(String[] args) {
        dice("",5);
        System.out.println(diceAL("",5));
        diceFace("",5,7);
    }
    static void dice(String p,int target){
        if(target==0){
            System.out.println(p);
            return;
        }
        for(int i=1;i<=6&&i<=target;i++){
            dice(p+i,target-i);
        }
    }
    static ArrayList<String> diceAL(String p,int target){
        if(target==0){
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list;
        }
        else {
            ArrayList<String> list = new ArrayList<>();
            for (int i = 1; i <= 6 && i <= target; i++) {
                list.addAll(diceAL(p + i, target - i));

            }

            return list;
        }
    }
    static void diceFace(String p,int target,int face){
        if(target==0){
            System.out.println(p);
            return;
        }
        else{
            for(int i=1;i<=face&&i<=target;i++){
                diceFace(p+i,target-i,face);
            }
        }
    }
}
