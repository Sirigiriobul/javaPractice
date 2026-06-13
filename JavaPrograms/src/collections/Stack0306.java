package collections;

import java.util.Stack;

public class Stack0306 {
	public static void main(String[] args) {
		Stack<String>s=new Stack<>();
		s.push("1234");
		s.push("2345");
		s.push("ABCD");
		s.push("EFGH");
		s.push("87236498");
		s.push("huwery8o342r89");

		System.out.println(s.peek());
		System.out.println(s.search("1234"));
		System.out.println(s.pop());
		System.out.println(s);
		System.out.println(s.search("1234"));
		}
}



