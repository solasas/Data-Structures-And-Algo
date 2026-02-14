package org.sashank.Queue;

import java.util.*;

public class sort {


    public static void main(String[] args) {
        Queue<Integer> qu=new LinkedList<>();
        qu.add(10);
        qu.add(20);
        qu.add(40);
        qu.add(1);
        qu.add(5);
        List<Integer>  ar=new ArrayList<>(qu);
        Collections.sort(ar);
        qu.clear();
        qu.addAll(ar);
        System.out.println(qu);
    }
}
// approach 2: A PriorityQueueUsingDLL keeps elements sorted automatically.
