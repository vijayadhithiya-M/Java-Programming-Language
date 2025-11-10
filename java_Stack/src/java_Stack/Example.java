package java_Stack;

import java.util.Stack;

public class Example {

	public static void main(String[] args) {
		
		Stack<Integer> st = new Stack<>();
		System.out.println("Stack is Empty - " + st.isEmpty());
		System.out.println("Stack size - " + st.size());
		st.add(10);
		st.add(20);
		st.add(30);
		st.add(40);
		st.add(50);
		System.out.println("Stack Elements - " + st);
		System.out.println("Stack is Empty - " + st.isEmpty());
		System.out.println("Stack size - " + st.size());
		System.out.println("Insert Element into the stack " + st.push(77));
		System.out.println("Stack Elements - " + st);
		System.out.println("Remove Element into the stack " + st.pop());
		System.out.println("Last Element - " + st.peek()); // Who Enters last
	}

}
