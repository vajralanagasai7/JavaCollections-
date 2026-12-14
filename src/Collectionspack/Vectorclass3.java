package Collectionspack;

import java.util.Vector;

public class Vectorclass3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector<Object> a=new Vector<>(6,2);//always size increase by 2 6+2=8 8+2=10 10+2=12....... 
		
		a.add(1234);
		a.add("sai");
		a.add(true);
		a.add(false);
		a.add(4573563);
		a.add("naga");
		System.out.println("the default capacity with 12 elements of the vector is :"+a.capacity());
		a.add("sri");//here i add the 7th element the size is increase by 2 the size be like 6+2 
		a.add(345);
		a.add(1234);
		System.out.println("the default capacity with 12 elements of the vector is :"+a.capacity());
		a.add("sai");
		a.add(true);
		System.out.println("the default capacity with 12 elements of the vector is :"+a.capacity());
		//in vector the store data will be double increase one element is add the size of vector will be double
System.out.println(a.getFirst());
System.out.println(a.getLast());
System.out.println(a.get(4));

	}

}
