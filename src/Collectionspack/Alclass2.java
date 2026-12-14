package Collectionspack;

import java.util.ArrayList;

public class Alclass2 {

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
		
	
		
		ArrayList<Object> r=new ArrayList<>();
		r.add("ravu");
		r.add("uday");
		r.add(true);
		r.add(4567);
		r.add(678);
		r.add("Nagasai");
		r.add("hiii");
		r.add(3333555);
		r.add("false");//String element
		r.add("h g g");
		r.add(46464748L);
		r.add(464656f);
		r.add(3D);
		r.add("boolean");
		System.out.println(r);
	//	System.out.println(s.equals(r));// to know both elements are same are not if same true is not print false
	//r.addAll(s);// here i adding add s elements into r arraylist

	r.remove(7);//deleting elements in Array based on index

	r.remove("hiii");//deleting elements in Array based on objects
//r.clear();//removing all elements in array
	
	s.add("naga");//adding element in last
   s.add(5, "middle added ");//adding element based on the index values 
   s.addFirst("Element 1");//adding element in 1st 
   
   
   
	System.out.println(s);
	
	
	System.out.println(r);
	
	
	}

}
