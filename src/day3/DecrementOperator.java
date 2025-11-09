package day3;

public class DecrementOperator {
	public static void main(String[] args) {
	//case 1
	/*int a=10;
	System.out.println(a);//10
	a--;	
	System.out.println(a);//9*/
	
	//case 2 - post increment
	/*int a=100;
	int res = a--; 
	System.out.println(res);//100
	System.out.println(a);//99*/
	
	//case3 pre increment
	
	int a=100;
	int res = --a; 
	System.out.println(res);//99
	System.out.println(a);//99
}
} 