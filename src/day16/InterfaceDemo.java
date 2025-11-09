package day16;
interface Shape
{
	int length=10;//final and static variable by default in interface
	int width=20;//final & static
	
	void circle(); //abstract method
	default void square()//default method
	{
		System.out.println("this is square..- default method");
	}
	static void rectangle()
	{
		System.out.println("this is rectangle..- static method");
	}
}


public class InterfaceDemo implements Shape 
{
	public void circle()
	{
		System.out.println("this is circle - abstract method");
	}
	void traingle()
	{
		System.out.println("this is triangle..");
	}
	int x=100,y=200;
	public static void main(String[] args)
	{
		//scenario 1
		InterfaceDemo id = new InterfaceDemo();
		id.circle();//abstract
		id.square();//default
		Shape.rectangle();//static method can directly access from interface
		id.traingle();
		System.out.println(id.x);
		System.out.println(id.y);
		
		//scenario 2
		Shape sh= new InterfaceDemo(); //variable type sh is interface
		sh.circle();//abstract method
		sh.square();//default method
		Shape.rectangle();//static  method can directly access from interface
		//sh.traingle();//we can not access
		
		System.out.println(Shape.length*Shape.width);//accessing static variables directly
		//System.out.println(sh.x);
		//System.out.println(sh.y);//we can not access
		
		
	}
}
