package Collectionspack;

import java.util.Stack;

public class Stackclass1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack<Object> s=new Stack<>();
		s.push(2345);
		s.push("sai");
		s.push(true);
		s.push(false);
		s.push(355L);
		s.push("sai");
		System.out.println(s);
		s.pop();//deleting last element
		System.out.println(s);
		System.out.println(s.getFirst());

		System.out.println(s.getLast());
		
		System.out.println(s.peek());
}
}