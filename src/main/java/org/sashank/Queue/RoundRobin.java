package org.sashank.Queue;

import java.util.*;

public class RoundRobin {

    public static void main(String[] args) {

        int tq = 4;                  // Time quantum
        int[] bt = {24, 3, 3};       // Burst times
        int[] rt = bt.clone();       // Remaining times

        Queue<Integer> q = new LinkedList<>();

        // Insert process indices into queue
        for (int i = 0; i < bt.length; i++) {
            q.add(i);
        }

        int time = 0;

        // Scheduling loop
        while (!q.isEmpty()) {

            int i = q.poll();    // Current process index

            if (rt[i] > tq) {

                // Process runs for one time slice
                time += tq;
                rt[i] -= tq;

                // Not finished → go back to queue
                q.add(i);

            } else {

                // Process finishes execution
                time += rt[i];
                rt[i] = 0;
            }
        }

        System.out.println("Total Time = " + time);
    }
}
