package com.technostack.easy;

public class Stack_Using_Array {
    private int[] data;
    private int top;

    public Stack_Using_Array(int capacity){
        this.data = new int[capacity];
        this.top = -1;
    }

    public void push(int value){
        // // 1. Check if the instance variable 'top' means the stack is full
        if(this.top == this.data.length -1){
            throw new IllegalStateException("Stack is full. Cant insert more elements.");
        }
        this.top++;
        this.data[this.top] = value;
    }

    public int pop(){
        int currentSavedValue = 0;
        // 1. Check if the stack is empty
        if(isEmpty()){
           throw new IllegalStateException("Stack is Empty");
        }

        // 2. Save the top value
        currentSavedValue = this.data[this.top];

        //3. decresing the top value
        this.top--;

        //4. return the value
        return currentSavedValue;
    }

    public int peek(){
        int peekVal = 0;
        if(isEmpty()){
            throw new IllegalStateException("Stack is empty");
        }
        peekVal = this.data[this.top];

        return peekVal;
    }

    public boolean isEmpty(){
       return this.top == -1;
    }
}
