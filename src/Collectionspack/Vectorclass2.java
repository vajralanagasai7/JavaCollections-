package Collectionspack;

import java.util.Vector;

public class Vectorclass2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector<Object> a=new Vector<>();
		
		a.add(1234);
		a.add("sai");
		a.add(true);
		a.add(false);
		a.add(4573563);
		a.add("Nagasai");
		a.add("hello");
		a.add(3333333);
		a.add("false");//String element
		a.add("hero");
		a.add(46464748L);
		System.out.println("the default capacity with 12 elements of the vector is :"+a.capacity());
		//in vector the store data will be double increase one element is add the size of vector will be double

	}

}
