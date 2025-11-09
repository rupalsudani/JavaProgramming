package day5;

public class WhileLoopDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	// print 1 to 10 numbers
		/*int i=1; //initilization
		while(i<=10)//condition
		{
			System.out.println(i);
			i=i+1;//incr
		}*/
		
		//print Hello message 10 times
		/*int i =1;
		while(i<=10)
		{
			System.out.println("Hello");
			i=i+1;
		}*/
		
		//print even numbers between 1 to 10
		//Approach1
		/*int i=2;
		while(i<=10)
		{
				System.out.println(i);
				i=i+2;
		}*/
		
		//Approach2
		/*int i=1;
		while(i<=10)
		{
			if(i%2==0)
			{
				System.out.println(i);
			}
			i=i+1; 
		}
		*/
		//Example 4  1.....10
		/* 1 Odd
		  2 Even
		  3 Odd*/
		/*int i=1;
		while(i<=10)
		{
			if(i%2==0)
			{
				System.out.println(i + " is Even");
			}
			else
			{
				System.out.println(i + " is Odd");
			}
			i++;
		}*/
		//Example 5  10......1
		int i=10;
		while(i>=1)
		{
			System.out.println(i);
			i--;
		}
	}

}
