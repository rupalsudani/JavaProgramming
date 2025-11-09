package day4;

public class Largestof3Numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=100,b=20,c=300;
		if(a>b && a>c)
		{
			System.out.println(a + " is largest");
		}
		else if(b>c && b>a)
		{
			System.out.println(b +" is largest");
		}
		else
		{
			System.out.println(c + " is largest");
		}
	}

}
