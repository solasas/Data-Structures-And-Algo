package org.sashank;

import java.util.LinkedList;
import java.util.Queue;

public class Prac{


        public static void sortQueue(Queue<Integer> qu){
            int s=qu.size();
            for(int i=0;i<s;i++){
                int minind=minInd(qu,s-i);
                insertmin(qu,minind);
            }

        }

        public static int minInd(Queue<Integer> qu,int sorted){
            int Max=Integer.MAX_VALUE;
            int minind=-1;
            int s=qu.size();
            for(int i=0;i<s;i++){
                int current=qu.poll();
                if(current<Max && i<sorted){
                    Max=current;
                    minind=i;

                }
                qu.add(current);

            }
            return minind;
        }

        public static void insertmin(Queue<Integer> qu,int minInd){
            int s=qu.size();
            int temp=0;
            for(int i=0;i<s;i++){
                int current=qu.poll();
                if(i!=minInd){
                    qu.add(current);
                }
                else{
                    temp=current;
                }

            }
            qu.add(temp);
        }
    public static void main(String[] args) {
        Queue<Integer> qu=new LinkedList<>();
        qu.add(9);
        qu.add(6);
        qu.add(5);
        qu.add(2);

        sortQueue(qu);
        System.out.println(qu);

    }
}