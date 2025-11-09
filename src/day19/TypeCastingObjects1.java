package day19;
class Parent
{
	String name="john";
	void m1()
	{
		System.out.println("i m in parent class");
	}
}
class Child extends Parent
{
	int id=201;
	void m2()
	{
		System.out.println("i m in child class");
	}
}
public class TypeCastingObjects1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*Child c1 = new Child();
		System.out.println(c1.name);  //parent
		c1.m1();
		System.out.println(c1.id); //child
		c1.m2();*/
		
		/*Parent p1= new Child(); //upcasting
		System.out.println(p1.name);
		p1.m1();
		System.out.println(p1.id);//we can not access
		p1.m2(); //we can not access*/
		
		// downcasting - not possible - not used
		Child c= (Child) new Parent();
		System.out.println(c.name);
		System.out.println(c.id);
		c.m1();
		c.m2();  
	}

}
