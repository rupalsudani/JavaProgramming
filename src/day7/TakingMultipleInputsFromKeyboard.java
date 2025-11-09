package day7;
import java.util.*;
public class TakingMultipleInputsFromKeyboard {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		/* Example1
		System.out.println("Enter first Num: ");
		int num1=sc.nextInt();
		
		System.out.println("Enter Second Num:");
		int num2=sc.nextInt();
		
		System.out.println("Addition of 2 numbers : " +(num1+num2));*/
		
		//Example2
		System.out.println("Enter name :");
		String name = sc.next();
		System.out.println("Your name is : " +name);
		
		System.out.println("Enter your Age: ");
		int age = sc.nextInt();
		System.out.println("You Age is : " +age);
		
		System.out.println("Enter unknown value :");
		Object val = sc.next();
		System.out.println("Unknown value is : " +val);
	}

}
