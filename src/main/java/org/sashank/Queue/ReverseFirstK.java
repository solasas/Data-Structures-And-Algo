package org.sashank.Queue;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ReverseFirstK {
    static void reverse(Queue<Integer> qu, int k){
        Stack<Integer> st=new Stack<>();
        if(k> qu.size()){
            return;
        }
        for(int i=0;i<k;i++){

            st.push( qu.poll());
        }
        while(!st.isEmpty()){
            qu.add(st.pop());
        }

        int size=qu.size();
        for(int i=0;i<size-k;i++){
            qu.add(qu.poll());
        }

    }

    public static void main(String[] args) {
        Queue<Integer> dq=new LinkedList<>();
        dq.add(1);
        dq.add(2);
        dq.add(3);
        dq.add(4);
        dq.add(5);
        System.out.println(dq);
        reverse(dq,3);
        System.out.println(dq);
    }
}
