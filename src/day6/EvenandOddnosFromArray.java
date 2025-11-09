package day6;

public class EvenandOddnosFromArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,2,3,4,5};
		int even=0;
		int odd=0;
		for(int x:a)
		{
			if(x%2==0)
			{
				even = even+1;
			}
			else
			{
				odd=odd+1;
			}
		}
		System.out.println("Total even no is :" +even);
		System.out.println("Total odd no is :" +odd);
	}

}
