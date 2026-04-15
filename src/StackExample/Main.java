package StackExample;

import java.util.Stack;

public class Main {

    public static void main(String[] args) {

        Stack<String> stack = new Stack<>();

        //Pushing new items onto the stack
        stack.push("Java");
        stack.push("Python");
        stack.push("C++");

        System.out.println("Stack: " + stack);

        //Popping the top item from the tack
        String topLanguage = stack.pop();
        System.out.println("Popped: " + topLanguage);
        System.out.println("Current Stack: " + stack);

        //Peeking at the top item without removing it
        String nextLanguage = stack.peek();
        System.out.println("Next item: " + nextLanguage);
        System.out.println("Stack after peek: " + stack);
        System.out.println("Stack size: " + stack.size());
    }



}
