package day3;

public class swappingtwonumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10;
		int b=20;
		
		a= a+b;
		b=a-b;
		a=a-b;
		System.out.println("After swapping");
		System.out.println("value of a is :" +a);
		System.out.println("value of b is :" +b);
	}

}
