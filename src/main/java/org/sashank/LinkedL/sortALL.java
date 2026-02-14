package org.sashank.LinkedL;
//sort a bitonic DLL
public class sortALL  {
    static class Node{
        int data;
        Node next, prev;
    }
    static Node head;
    static void push(int d){
        Node newnode = new Node();
        newnode.data = d;
        newnode.next = head;

        if (head != null)
            head.prev = newnode;

        head = newnode;
    }

    static void printList(Node head){
        Node tempp=head;
        if (tempp == null)
            System.out.print( "Doubly Linked list empty");

        while (tempp != null){
            System.out.print( tempp.data + " ");
//            head=head.next;
            tempp=tempp.next;
        }
    }

    static void sort(Node crnt){
        if (crnt == null || crnt.next == null)
            return;

        Node front = crnt;
        Node last = crnt;
        Node res = new Node();
        Node resEnd = res;
        Node temp;

        while (last.next != null)
            last = last.next;

        while (front != last){
            if (last.data <= front.data){
                //add it to result list
                resEnd.next = last;
                //store the value of previous of last
                temp = last.prev;
                //remove the last element of list
                last.prev.next = null;
                //set backward link to result list
                last.prev = resEnd;
                //move last to backward
                last = temp;
                //move result pointer
                resEnd = resEnd.next;
            }
            else{
                resEnd.next = front;
                temp = front.next;

                front.next = null;
                front.prev = resEnd;

                front = temp;
                resEnd = resEnd.next;
            }
        }

        resEnd.next = front;
        front.prev = resEnd;

        head= res.next;
    }

    public static void main(String args[]){
        push(1);	 push(4);	 push(6);
        push(10);	 push(12);	 push(7);
        push(5);	 push(2);

        System.out.print("Original Doubly linked list:\n");
        printList(head);
        sort(head);

        System.out.print("\nDoubly linked list after sorting:\n");
        printList(head);
    }
}