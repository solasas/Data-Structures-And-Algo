package org.sashank.Queue;
import java.util.*;
public class SortWithoutExtraSpace {
    static int minIndex(Queue<Integer> que, int sorted){
        int index= -1, minElement= Integer.MAX_VALUE;
        int s= que.size();
        for(int i=0;i<s;i++){
            int crnt= que.poll();
            if(crnt<minElement && i<sorted){
                minElement= crnt;
                index= i;
            }
            que.add(crnt);
        }
        return index;
    }

    static void insertMin(Queue<Integer> que, int minind){
        int s= que.size(), temp= 0;
        for(int i=0;i<s;i++){
            int crnt= que.poll();
            if(i!= minind)
                que.add(crnt);
            else
                temp= crnt;
        }
        que.add(temp);
    }

    static void sortQueue(Queue<Integer> que){
        for(int i=0;i<que.size();i++){
            int index= minIndex(que, que.size()-i);
            insertMin(que, index);
        }
    }

    public static void main(String[] args) {
        Queue<Integer> que= new LinkedList<>();

        que.add(5);	    que.add(3);	    que.add(6);
        que.add(2);	    que.add(1);	    que.add(4);

        sortQueue(que);

        for(int t : que)
            System.out.print(t+" ");
    }
}