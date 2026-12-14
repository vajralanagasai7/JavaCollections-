package CollectionspackArray;

public class ArrayString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	//now i need to add 5 students data i enter all that 5 students data like this 
		//int stnd1=34;
		//int stnd1=34;
		//int stnd1=34;
		//int stnd1=34;
		//int stnd1=34;
		
		// using of array no need to enter this all we can create array 
		
		String marks[]=new String [7];// syntax of array Datatypename array [] =new datatypename[no.of elements];
		marks[2]="34";
		marks[0]="value";
		marks[6]="35";
		marks[3]="rain";
		System.out.println(marks[0]);
		System.out.println(marks[2]);
	//System.out.println(marks[7]);//Index 7 out of bounds for length 7at Collectionspack
System.out.println("this is size of array " +marks.length);// using this find size of array
System.out.println("");
for (int a=0; a< marks.length; a++){
	System.out.println(marks[a]);
}
	
}

}
