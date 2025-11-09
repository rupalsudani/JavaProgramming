package day7;

public class LargestNumberinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {50,30,40,10,60,20};
		int max=a[0];
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>max)
			{
				max=a[i];
			}
		}
		System.out.println("Largest number is : " +max);
	}

}
