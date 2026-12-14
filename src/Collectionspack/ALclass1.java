package Collectionspack;

import java.util.ArrayList;

public class ALclass1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Object> s=new ArrayList<>();
		
		s.add(1234);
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
	
		
		ArrayList<Object> r=new ArrayList<>();
		r.add(1234);
		r.add("sai");
		r.add(true);
		r.add(false);
		r.add(4573563);
		r.add("Nagasai");
		r.add("hello");
		r.add(3333333);
		r.add("false");//String element
		r.add("hero");
		r.add(46464748L);
		r.add(464656f);
		r.add(34D);
		r.add("string");
		System.out.println(r);
		System.out.println(s.equals(r));// to know both elements are same are not if same true is not print false
	for(int e=0;e<r.size();e++) {
		System.out.println(r.get(e));// printing all elements in Arraylist 
	}
	}

}
