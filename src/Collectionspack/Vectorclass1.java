package Collectionspack;

import java.util.Vector;

public class Vectorclass1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector<Object> a=new Vector<>(8);// 8 is fixing size in vector  if i add 9th element the size will be increase double 
		
		a.add(1234);
		a.add("sai");
		a.add(true);
		a.add(false);
		a.add(4573563);
		a.add("Nagasai");
	
		System.out.println("the default capacity with 12 elements of the vector is :"+a.capacity());
		//in vector the store data will be double increase one element is add the size of vector will be double

	}

}
