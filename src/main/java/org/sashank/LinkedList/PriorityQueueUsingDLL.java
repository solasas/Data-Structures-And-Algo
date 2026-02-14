package org.sashank.LinkedList;

public class PriorityQueueUsingDLL {

    static class Node {
        char data;
        int priority;
        Node next, prev;

        Node(char d, int p) {
            data = d;
            priority = p;
            next = prev = null;
        }
    }

    static Node front = null;
    static Node rear = null;

    // Print queue from front to rear
    static void printList() {
        Node t = front;
        while (t != null) {
            System.out.print(t.data + " ");
            t = t.next;
        }
        System.out.println();
    }

    // Insert element based on priority (smaller value = higher priority)
    static void push(char d, int p) {
        Node newNode = new Node(d, p);

        // Case 1: Empty queue
        if (front == null) {
            front = rear = newNode;
            return;
        }

        // Case 2: Insert at front
        if (p <= front.priority) {
            newNode.next = front;
            front.prev = newNode;
            front = newNode;
        }

        // Case 3: Insert at rear
        else if (p >= rear.priority) {
            rear.next = newNode;
            newNode.prev = rear;
            rear = newNode;
        }

        // Case 4: Insert in middle
        else {
            Node t = front;
            while (t != null && t.priority <= p) {
                t = t.next;
            }

            newNode.next = t;
            newNode.prev = t.prev;
            t.prev.next = newNode;
            t.prev = newNode;
        }
    }

    // Remove highest priority element
    static char pop() {
        if (front == null) {
            System.out.println("Queue is empty");
            return '\0';
        }

        char val = front.data;

        // Only one element
        if (front == rear) {
            front = rear = null;
        } else {
            front = front.next;
            front.prev = null;
        }

        return val;
    }

    // View highest priority element
    static char peek() {
        if (front == null) {
            System.out.println("Queue is empty");
            return '\0';
        }
        return front.data;
    }

    public static void main(String[] args) {

        push('H', 5);
        push('A', 10);
        push('B', 2);
        push('R', 8);
        push('T', 13);
        push('A', 7);

        printList();          // B H A R A T
        System.out.println(pop()); // B
        printList();          // H A R A T
        System.out.println(peek()); // H
    }
}
