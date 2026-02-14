package org.sashank.DynamicProgramming.Lcs;

import java.util.ArrayList;
import java.util.Scanner;

public class LcsBrute {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        ArrayList<String> ss1=subseq(s1,"");
        ArrayList<String> ss2=subseq(s2,"");
        String longest="";



        for(int i=0;i<ss1.size();i++){
            for(int j=0;j<ss2.size();j++){
                if(ss1.get(i).equals(ss2.get(j))){
                    if (ss1.get(i).length() > longest.length()) {
                        longest = ss1.get(i);
                    }
                }
            }
        }
        System.out.println(longest);

    }
    static ArrayList<String> subseq(String up,String p){
        if(up.isEmpty()){
            ArrayList<String> ss=new ArrayList<>();
            ss.add(p);
            return ss;
        }
        char ch=up.charAt(0);
        ArrayList<String> left=subseq(up.substring(1),p+ch);
        ArrayList<String> right=subseq(up.substring(1),p);
        left.addAll(right);

        return left;


    }
}
