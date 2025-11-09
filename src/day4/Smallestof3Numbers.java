package day4;

public class Smallestof3Numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10,b=2,c=-30;
		if(b<a && b<c)
		{
			System.out.println("b is smallest");
		}
		else if(a<b && a<c)
		{
			System.out.println("a is smallest");
		}
		else
		{
			System.out.println("c is smallest");
		}
	}

}
