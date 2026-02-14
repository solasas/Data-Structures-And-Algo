package org.sashank.LinkedList;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class LoopDetection {

    // Method to detect loop
    static boolean hasLoop(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;          // move 1 step
            fast = fast.next.next;    // move 2 steps

            if (slow == fast) {
                return true; // loop detected
            }
        }
        return false; // no loop
    }

    public static void main(String[] args) {

        // Creating nodes
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        head.next.next.next.next = new Node(50);

        // Creating a loop
        // 50 -> 30
        head.next.next.next.next.next = head.next.next;

        // Detect loop
        if (hasLoop(head)) {
            System.out.println("Loop detected in linked list");
        } else {
            System.out.println("No loop in linked list");
        }
    }
}
