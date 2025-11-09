package day14;

class A
{
	int a;
	void dispaly()
	{
		System.out.println(a);
	}
}

class B extends A
{
	int b;
	void show()
	{
		System.out.println(b);
	}
}
class C extends B
{
	int c;
	void print()
	{
		System.out.println(c);
	}
}
public class InheritanceType {
	public static void main(String[] args) {
		/*B bobj = new B();
		System.out.println(bobj.a);
		System.out.println(bobj.b);
		bobj.dispaly();
		bobj.show();*/
		C cobj=new C();
		cobj.a=100;
		cobj.b=200;
		cobj.c=300;
		cobj.dispaly();
		cobj.show();
		cobj.print();
		
		
		
	}
	
}
