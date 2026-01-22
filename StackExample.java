package assignment_13;

import java.util.Stack;

public class StackExample 
{
	    public static void main(String[] args) 
	    {
	        Stack<Integer> stack = new Stack<>();

	        // Push operation
	        stack.push(10);
	        stack.push(20);
	        stack.push(30);

	        // Peek operation
	        System.out.println("Top element: " + stack.peek());

	        // Pop operation
	        System.out.println("Popped element: " + stack.pop());

	        // Display stack
	        System.out.println("Stack after pop: " + stack);
	    }
}

	

