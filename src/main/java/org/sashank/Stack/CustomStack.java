package org.sashank.Stack;
import org.sashank.Exceptions.StackException;
public class CustomStack {
    public static void main(String[] args) throws StackException{
    CustomStack stack=new CustomStack(5);
    stack.push(1);
    stack.push(2);
    stack.push(3);
    System.out.println(stack.pop());
    System.out.println(stack.pop());
    System.out.println(stack.pop());
    System.out.println(stack.pop());





    }
    protected static final int DEFAULT_SIZE=10;
    protected int data[];
    int ptr=-1;

    public CustomStack(int size){
        this.data=new int[size];
    }
    CustomStack(){
        this(DEFAULT_SIZE);
    }
    public boolean  push(int n) {
        if(isFull()){
            System.out.println("stack is full");
            return false;
        }
        ptr++;

        data[ptr]=n;
        return true;
    }
    public int pop() throws StackException{
        if(isEmpty()){
            throw new StackException("cannot pop from the empty stack");
        }
        return data[ptr--];
    }
    public int peek() throws StackException{
        if(isEmpty()){
            throw new StackException("stack is empty cannot print the peek");
        }
        return data[ptr];
    }
    public boolean isFull(){
        return ptr==data.length-1;
    }
    public boolean isEmpty(){
        return ptr==-1;
    }
}
