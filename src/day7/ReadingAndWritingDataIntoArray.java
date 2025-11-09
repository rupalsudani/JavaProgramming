package day7;
import java.util.*;
public class ReadingAndWritingDataIntoArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = new int[5];
		Scanner sc = new Scanner(System.in);
		for(int i=0;i<a.length;i++)
		{
			System.out.println("Enter a value for the position : "+i+":")  ;
			a[i] = sc.nextInt();
			
		}
		System.out.println("Printing Array elements..");
		
		System.out.println(Arrays.toString(a));
	}

}
