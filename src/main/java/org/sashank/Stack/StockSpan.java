package org.sashank.Stack;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

//public class StockSpan {
//    static List<Integer> li;
//    public StockSpan(){
//        li=new ArrayList<>();
//    }
//    public int next(int price){
//        li.add(price);
//        int count=1;
//        for(int i=li.size()-2;i>=0;i--){
//            if(li.get(i)<=price){
//                count++;
//            }
//            else{
//                break;
//            }
//        }return count;
//    }
//
//    public static void main(String[] args) {
//        StockSpan sp=new StockSpan();
//        int[] prices={10,20,4,6,50,2};
//        for(int pric:prices){
//            int span=sp.next(pric);
//            System.out.println("price"+pric+"->"+span);
//        }
//
//    }
//
//}

public class StockSpan{
    static Stack<int[]> st;
    public StockSpan(){
        st=new Stack<>();
    }
    public static int next(int price){
        int span=1;
        while(st.isEmpty()==false &&st.peek()[0]<=price){
            span+=st.pop()[1];
        }
        st.push(new int[]{price,span});
            return span;
    }

    public static void main(String[] args) {
        StockSpan sp=new StockSpan();
        int[] prices={100, 80, 60, 70, 60, 75, 85};
        for(int price: prices){
            System.out.println("price"+price+"->"+sp.next(price));
        }
    }
}