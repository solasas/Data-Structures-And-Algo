package org.sashank.Heaps;

import java.util.ArrayList;

class Heap<T extends  Comparable<T>> {
     private ArrayList<T> list;
     public Heap(){
         list=new ArrayList<>();

     }
     private int parent(int index){
         return (index-1)/2;
     }

     private int left(int index){
         return 2*index+1;
     }

     private int right(int index){
         return 2*index+2;
     }

     private void swap(int i,int j){
         T temp=list.get(i);
         list.set(i,list.get(j));
         list.set(j,temp);
     }

     private void upheap(int index){
         while(index>0){
             int parentIndex=parent(index);
             if(list.get(index).compareTo(list.get(parentIndex))<0){
                 swap(index,parentIndex);
                 index=parentIndex;
             }
             else{
                 break;
             }
         }
     }

     public T remove(){
         if(list.isEmpty()){
             throw new RuntimeException("Heap is Empty");
         }
         T min=list.get(0);
         T last=list.remove(list.size()-1);

         if(!list.isEmpty()){
             list.set(0,last);
             downheap(0);

         }
         return min;
     }

    private void downheap(int index) {
        int size = list.size();

        while (true) {
            int smallest = index;
            int leftIndex = left(index);
            int rightIndex = right(index);

            if (leftIndex < size &&
                    list.get(leftIndex).compareTo(list.get(smallest)) < 0) {
                smallest = leftIndex;
            }

            if (rightIndex < size &&
                    list.get(rightIndex).compareTo(list.get(smallest)) < 0) {
                smallest = rightIndex;
            }

            if (smallest == index) break;

            swap(index, smallest);
            index = smallest;
        }
    }

    public int size() {
        return list.size();
    }

    public T peek() {
        if (list.isEmpty()) {
            throw new RuntimeException("Heap is empty");
        }
        return list.get(0);
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public ArrayList<T> heapSort() {
        ArrayList<T> result = new ArrayList<>();
        while (!list.isEmpty()) {
            result.add(remove());
        }
        return result;
    }

    public void printHeap() {
        System.out.println(list);
    }


}
