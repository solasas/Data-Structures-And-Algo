package org.sashank.Stack;

import java.util.Stack;

public class MinStack {
    static Stack<int[]> st;
    public MinStack(){
        st=new Stack<>();
    }

    public static  void push(int val){
        if(st.isEmpty()){
            st.push(new int[]{val,val});
        }
        else{
            int currentMax=Math.min(val,st.peek()[1]);
            st.push(new int[]{val,currentMax});
        }
    }
    public static int getMin(){
        return st.peek()[1];
    }
    public static void pop(){
        st.pop();
    }
    public static int top(){
        return st.peek()[0];
    }

    public static void main(String[] args) {
        MinStack ms=new MinStack();
        ms.push(10);
        ms.push(5);
        ms.push(2);
        System.out.println(ms.getMin());
        ms.push(30);
        System.out.println(ms.top());


    }
}
