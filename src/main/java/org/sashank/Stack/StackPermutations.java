package org.sashank.Stack;

import java.util.Stack;

public class StackPermutations {
    static Stack<Integer> st=new Stack<>();
    public static boolean hasPermuation(int[] a, int[] b){
        int i=0;
        int j=0;
        int n=a.length;
        for(i=0;i<n;i++){
            st.push(a[i]);
            while(st.isEmpty()==false && st.peek()==b[j] &&j<n){
                st.pop();
                j++;
            }
            if(j==n){
                return true;
            }
        }return false;
    }

    public static void main(String[] args) {
        int[] a={2,1,3};
        int[] b={3,2,1};
       boolean ans =hasPermuation(a,b);
        System.out.println(ans);

    }
}
