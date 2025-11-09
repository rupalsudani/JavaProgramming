package day18;

import java.util.Scanner;

public class HandleException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("program is started..");
		
		Scanner sc= new Scanner(System.in);
		
		//example 1
		
		System.out.println("enter number: ");
		int num=sc.nextInt();
		try {
		System.out.println(100/num); 
		}
		catch(ArithmeticException e)
		{
			System.out.println("Invalid data..");
		}
		System.out.println("program is completed");
		System.out.println("program is executed");
	}

}
