package day15;
class Test
{
	final int x=100;
}
public class FinalKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test t1= new Test();
		//t1.x=200; //incorrect bcoz x is final variable
		System.out.println(t1.x);
	}

}
