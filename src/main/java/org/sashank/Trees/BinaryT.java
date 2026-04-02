package org.sashank.Trees;
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data=data;
    }
}
public class BinaryT {
    public static void print(Node root){
        if(root==null){
            return;
        }
        System.out.println(root.data+" ");
      if(root.left!=null){
        print(root.left);}
        if(root.right!=null){
        print(root.right);}
    }

    public static void main(String[] args) {
        Node root=new Node(5);
        root.left=new Node(8);
        root.right=new Node(6);
        root.left.left=new Node(3);
        root.left.right=new Node(9);
        root.right.left=new Node(5);
        root.right.right=new Node(1);
        print(root);

    }
}
