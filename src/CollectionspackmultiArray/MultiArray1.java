package CollectionspackmultiArray;

public class MultiArray1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a[][]=new String[2][6];
		a[1][3]="oneThree";
		a[0][3]="zeroThree";
		a[1][0]="oneZero";
		a[0][0]="ZeroZero";
		a[1][5]="OneFive";
		a[0][5]="Zerofive";
		a[1][2]="onetwo";
		a[0][2]="zerotwo";
		a[1][1]="oneone";
		a[0][1]="Zeroone";
		a[1][4]="OneFour";
		a[0][4]="Zerofour";
		
		for(int s=0;s<a.length;s++) {
			for(int d=0;d<6;d++) {
				System.out.print(a[s][d]+"  ");
			}
			System.out.println("");
		}
	}

}
