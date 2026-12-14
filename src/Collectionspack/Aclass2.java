package Collectionspack;

import java.util.ArrayList;

public class Aclass2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Object> A=new ArrayList<>();
		
		
		A.add(1234);
		A.add("sai");
		A.add(true);   //a.dd is predefined keyword there cab add any type in array list
		A.add(false);
		A.add(true);
		
		for(int e=0;e<A.size();e++) {
			System.out.println(A.get(e));
		}
	A.addAll(A);
	System.out.println(A);
	A.equals(A);

	A.remove(4);
	System.out.println(A);
	A.remove("sai");
	System.out.println(A);
	A.removeFirst();
	System.out.println(A);
System.out.println(A.get(3));
	}

}
