package day7;

public class NumberofDuplicatesinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {10,20,10,34,24,10,20};
		int count=0;
		int num=10;
		for(int x:a)
		{
			if(x==num)
			{
				count++;
			}
		}
		System.out.println("Total count of 10 is " +count);
	}

}
