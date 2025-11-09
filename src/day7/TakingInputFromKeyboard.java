package day7;
import java.util.Scanner;
public class TakingInputFromKeyboard {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		/*System.out.println("Enter a number:");
		int num=sc.nextInt();
		System.out.println("Given number is "+num);
		
		System.out.println("Enter Decimal Nmuber");
		double num1=sc.nextDouble();
		System.out.println("Decimal Number is "+num1);*/
		
		System.out.println("Enter your Name:");
		String name = sc.next();
		System.out.println("Your name is : "+name);

	}

}
