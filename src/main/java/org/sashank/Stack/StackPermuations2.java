package org.sashank.Stack;

import java.util.Stack;

public class StackPermuations2 {
    public static boolean checkper(String s1,String s2){
        Stack<Character> st=new Stack<>();

        char[] att1=s1.toCharArray();
        char[] att2=s2.toCharArray();
        int i=0;
        int j=0;
        if(s1.length() != s2.length())
            return false;
        for( i=0;i<att1.length;i++){
            st.push(att1[i]);
            while(!st.empty()&&j<att2.length&&st.peek()==att2[j]){
                st.pop();
                j++;
            }
        }

            return st.isEmpty();
    }
    public static void main(String[] args) {
        System.out.println(checkper("abc","cab"));

    }
}
