package day3;

public class TernaryOperator {
	public static void main(String[] args) {
		//var = exp ? result1:result2
		
		//example1
		 /*int a=200, b=100;
		 int x=(a>b) ?a : b;
		 System.out.println(x);//200	*/
		
		//example2
		//int x=(1==1)?100:200;
		//System.out.println(x);//100
		
		//int x=(1==2)?200:100;
		//System.out.println(x);//100
		
		//example3
		int person_age=30;
		String result = (person_age>18)?"Eligible":"not Eligible";
		System.out.println(result);
		
	}
}
