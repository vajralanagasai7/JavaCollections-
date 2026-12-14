package LinkedList;

import java.util.LinkedList;

public class LinkedListclass1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Object> s=new LinkedList<>();
		
		s.add(468);
		s.add("sai");
		s.add(true);
		s.add(false);//boolean
		s.add(4573563);
		s.add("Nagasai");
		s.add("hello");
		s.add(3333333);
		s.add(false);
		s.add("hero");
		s.add(46464748L);
		s.add(464656f);
		s.add(34D);
		s.add("string");
		System.out.println(s);
		s.add(5,"uma");
		System.out.println(s);
	s.add(s.size()/2,"hari");
	System.out.println(s);
	s.addFirst(1234);
	System.out.println(s);
	s.removeFirst();
	s.removeLast();
	System.out.println(s);
	
	}
}
