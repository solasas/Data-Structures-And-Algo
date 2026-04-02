package org.sashank.Trees;

import java.util.Scanner;

public class BinaryTree {

    // Node class represents each element in tree
    private static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;

    // PUBLIC METHOD to start population
    public void populate(Scanner sc) {
        System.out.print("Enter root value: ");
        int value = sc.nextInt();

        root = new Node(value);

        // call recursive function
        populateRecursively(sc, root);
    }

    // RECURSIVE method to populate tree
    private void populateRecursively(Scanner sc, Node current) {

        // LEFT CHILD
        System.out.print("Add left child of " + current.value + "? (true/false): ");
        boolean addLeft = sc.nextBoolean();

        if (addLeft) {
            System.out.print("Enter left value of " + current.value + ": ");
            int value = sc.nextInt();

            current.left = new Node(value);

            populateRecursively(sc, current.left);
        }

        // RIGHT CHILD
        System.out.print("Add right child of " + current.value + "? (true/false): ");
        boolean addRight = sc.nextBoolean();

        if (addRight) {
            System.out.print("Enter right value of " + current.value + ": ");
            int value = sc.nextInt();

            current.right = new Node(value);

            populateRecursively(sc, current.right);
        }
    }

    // DISPLAY TREE (SIDEWAYS VIEW)
    public void prettyDisplay() {
        prettyDisplay(root, 0);
    }

    private void prettyDisplay(Node node, int level) {

        if (node == null)
            return;

        // display right side first
        prettyDisplay(node.right, level + 1);

        // indentation
        for (int i = 0; i < level; i++) {
            System.out.print("    ");
        }

        System.out.println(node.value);

        // display left side
        prettyDisplay(node.left, level + 1);
    }

    // PREORDER: Root Left Right
    public void preOrder() {
        preOrder(root);
        System.out.println();
    }

    private void preOrder(Node node) {
        if (node == null)
            return;

        System.out.print(node.value + " ");
        preOrder(node.left);
        preOrder(node.right);
    }

    // INORDER: Left Root Right
    public void inOrder() {
        inOrder(root);
        System.out.println();
    }

    private void inOrder(Node node) {
        if (node == null)
            return;

        inOrder(node.left);
        System.out.print(node.value + " ");
        inOrder(node.right);
    }

    // POSTORDER: Left Right Root
    public void postOrder() {
        postOrder(root);
        System.out.println();
    }

    private void postOrder(Node node) {
        if (node == null)
            return;

        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.value + " ");
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BinaryTree tree = new BinaryTree();

        tree.populate(sc);

        System.out.println("\nTree structure:");
        tree.prettyDisplay();

        System.out.println("\nPreorder:");
        tree.preOrder();

        System.out.println("Inorder:");
        tree.inOrder();

        System.out.println("Postorder:");
        tree.postOrder();

        sc.close();
    }
}
