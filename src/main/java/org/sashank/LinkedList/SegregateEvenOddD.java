package org.sashank.LinkedList;
import java.util.*;
public class SegregateEvenOddD {
    static class Node{
        Node next;
        int data;

        public Node(int data) {
            this.data = data;
        }
    }
    static Node head=null;
    static void insert(int data){
        Node newn=new Node(data);
        if(head==null){
            head=newn;
            return;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;

        }
        temp.next=newn;
    }

    static void prinllist(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    static void Segregate(){
        Node even_dummy=new Node(0);
        Node odd_dummy=new Node(0);

        Node even_tail=even_dummy;
        Node odd_tail=odd_dummy;

        Node temp=head;
        while(temp!=null){
            Node next=temp.next;
            temp.next=null;
            if(temp.data%2==0){
                even_tail.next=temp;
                even_tail=temp;
            }
            else{
                odd_tail.next=temp;
                odd_tail=temp;
            }temp=next;
            even_tail.next=odd_dummy.next;
            head=even_dummy.next!=null?even_dummy.next:odd_dummy.next;
        }

    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("eneter numbers");
        int x=sc.nextInt();
        while(x!=-1){
            insert(x);
            x= sc.nextInt();;
        }
        System.out.println("original");
        prinllist();
        Segregate();
        prinllist();
    }
}
