package ImplementQueueUsingStacks;

import java.util.Stack;

//Brute Force Approach
//Make push behave like a queue by:
//1. Move everything from stack1 -> stack2
//2. Push new element into stack1
//3. Move everything back
//Time Complexity:
    //push -> O(n)
    //pop -> O(1)
    //peek -> O(1)
    //empty -> O(1)
//Space Complexity: O(n) since you use two stacks and store at most n elements
public class MyQueue {

    static Stack<Integer> s1 = new Stack<>();
    static Stack<Integer> s2 = new Stack<>();

    public static void push(int x) {
        //move all elements to s2
        while (!s1.isEmpty()) {
            s2.push(s1.pop());
        }

        //push new element
        s1.push(x);

        //move everything back
        while (!s2.isEmpty()) {
            s1.push(s2.pop());
        }

    }

    public static int pop() {
        return s1.pop();
    }

    public static int peek() {
        return s1.peek();
    }

    public static boolean empty() {
        return s1.isEmpty();
    }

    public static void main(String[] args) {
        push(1);
        push(2);
        push(3);
        System.out.println(empty());
        System.out.println(peek());
        System.out.println(pop());
    }

}
