package org.sashank.Recurssion;

import java.util.ArrayList;

public class SubSeq {
    public static void main(String[] args) {

//        subseq("","aabc");
//        System.out.println(subseqArrList("","aabc"));
        ArrayList<String> sss=subseqArrList("","aabc");
        System.out.println(sss);
//        longestpalindromicsub(sss);
        System.out.println(longestpalindromicsub(sss));


    }
//    static void subseq(String p,String up){
//        if(up.isEmpty()){
//            System.out.println(p);
//            return;
//        }
//        char ch=up.charAt(0);
//
//        subseq(p+ch,up.substring(1));
//        subseq(p,up.substring(1));
//
//
//
//    }

    static ArrayList<String> subseqArrList(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch=up.charAt(0);
        ArrayList<String> left=subseqArrList(p+ch,up.substring(1));
        ArrayList<String> right=subseqArrList(p,up.substring(1));
        left.addAll(right);

        return left;
    }
    static String longestpalindromicsub(ArrayList<String> ss) {
        String longest = "";

        for(String temp : ss) {
            if(isPalindrome(temp) && temp.length() > longest.length()) {
                longest = temp;
            }
        }

        return longest;
    }
    static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while(left < right) {
            if(s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

}
