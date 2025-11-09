package day13;

public class StaticDemo {
	static int a=10; //static varible
	int b=20; 	//non-static variable
	
	static void m1()//static
	{
		System.out.println("this is m1 static method");
	}
	void m2()// non static method
	{
		System.out.println("This is m2 non static method");
	}
	
	void m()//non static method
	{
		System.out.println(a);
		System.out.println(b);
		m1();
		m2();
		
	}
	/*public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//static methods can access static stuff directly(without object)
		System.out.println(a);
		m1();
		
		//static method can acess non static stuff through object
		StaticDemo sd = new StaticDemo(); 
		//System.out.println(b);//can not access - b is non static
		//m2();
		System.out.println(sd.b);
		sd.m2();
		sd.m();
	} */

}
