package CollectionspackArray;

public class Arry2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	//now i need to add 5 students data i enter all that 5 students data like this 
		//int stnd1=34;
		//int stnd1=34;
		//int stnd1=34;
		//int stnd1=34;
		//int stnd1=34;
		
		// using of array no need to enter this all we can create array 
		
		Object marks[]=new Object[7];// syntax of array Datatypename array [] =new datatypename[no.of elements];  Object is a keyword that stores all types data
		marks[2]=45;
		marks[0]=43;
		marks[6]=35;
		marks[4]="sai";
		System.out.println(marks[0]);
		System.out.println(marks[2]);
		System.out.println(marks[4]);
	//System.out.println(marks[7]);//Index 7 out of bounds for length 7at Collectionspack
System.out.println("this is size of array " +marks.length);// using this find size of array
System.out.println("");
for (int a=0; a< marks.length; a++){
	System.out.println(marks[a]);
}
	
}

}
