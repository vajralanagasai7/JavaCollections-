package Collectionspack;

import java.util.HashSet;

public class LinkedHashSet {
	//Set Data stored in set should not follows insertion order and data should not be in SYNC
//data stored in set should not be in INDEX format
	//set never allows duplicates 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet<Object> a=new HashSet<>();
		a.add(3456);
		a.add("sai");
		a.add(3456);
		a.add(45);     //its print random stored data in hashtable
		a.add("naga");
		a.add(true);
		a.add(false);
		System.out.println(a);
		

	}

}
