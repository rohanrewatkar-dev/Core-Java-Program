package practice_java;

import java.util.Stack;

public class StackDemo {
	public static void main(String[] args) {
		Stack<String>books=new Stack<String>();
		books.push("Java");
		books.push("Python");
		
		System.out.println("Books in Stack:" +books);
		System.out.println("Top books:"+ books.peek());
		System.out.println("Removed Book: " +books.pop());
	}

}
