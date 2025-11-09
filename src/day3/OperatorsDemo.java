package day3;

public class OperatorsDemo {

	public static void main(String[] args) {
		//1) Arithmatic operatos + - * / %
		int a=20, b=10;
		System.out.println("sum of " +a+" and "+b+" is " +(a+b));
		System.out.println("Diff of a and b is " +(a-b));
		System.out.println("multiplcation of a and b is " +(a*b));
		System.out.println("Division of a and b is " +(a/b));
		System.out.println("Modulo of a and b is " +(a%b));
		
		//2)Relational/comparison operators
		//> >= < <= == !=
		// return boolean value  = true/false
		System.out.println(a>b); //true
		System.out.println(a<b); //false
		System.out.println(a>=b); //true
		System.out.println(a<=b); //false
		b=20;
		System.out.println(a<=b); //true
		System.out.println(a>=b); //true
		System.out.println(a!=b); //false
		System.out.println(a==b);//true
		
		boolean result = a>b;
		System.out.println(result);
		
		//3)Logical operator && || !
		//return boolean value - true,false
		//works between 2 boolean values
		
		boolean x = true;
		boolean y = false;
		System.out.println(x&&y); //false
		System.out.println(x||y);  //true
		System.out.println(!x);//false
		System.out.println(!y);//true
		
		boolean b1=10>20; //false
		System.out.println(b1);
		
		boolean b2= 20>10; //true
		System.out.println(b2);
		
		System.out.println(b1 && b2);//false
		System.out.println(b1 || b2);//true
		
		System.out.println((10<20)&&(20>10));
	}  

}
