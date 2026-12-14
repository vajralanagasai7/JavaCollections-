package Collectionspack;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetclass2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet<Object> a=new TreeSet<>();
		a.add(23455);
		a.add(23555);
		a.add(354);
		a.add(4947);
		a.add(2468);// we can't add numbers in string elements 
		a.add(24655);
		a.add(345);//it's print data in alphabet order but capital to small 
		a.add(9855);
		a.add(557);
		a.add(89);
		System.out.println(a);
		Iterator<Object> s=a.descendingIterator();
		while(s.hasNext());{
		System.out.println(a);
	}
	}
}
