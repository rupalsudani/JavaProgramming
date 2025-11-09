package day18;
import java.util.*;
public class ExceptionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("program is started..");
		
		Scanner sc= new Scanner(System.in);
		
		//example 1
		
		/*System.out.println("enter number: ");
		int num=sc.nextInt();
		System.out.println(100/num); //arithmatic exception*/
		
		//example 2
		/*int a[]=new int[5];
		System.out.println("enter position(0-4): ");
		int pos= sc.nextInt();
		System.out.println("Enter value: ");
		int value=sc.nextInt();
		a[pos]=value; //ArrayIndexOutOfBoudException
		System.out.println(a[pos]);
		System.out.println("program is completed");*/
		
		//example 3
	/*	String s="welcome";
		int number = Integer.parseInt(s);	//NumberFormatException
		System.out.println(number);*/
		
		//example 4
		String s=null;//
		System.out.println(s.length()); //NullPointerException 
		
		System.out.println("program is completed");
		System.out.println("program is executed");
	}

}
