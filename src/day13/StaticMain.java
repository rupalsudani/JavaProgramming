package day13;
public class StaticMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//static methods can access static stuff directly(without object)
		System.out.println(StaticDemo.a);
		StaticDemo.m1();
		
		//static method can acess non static stuff through object
		StaticDemo sd = new StaticDemo(); 
		//System.out.println(b);//can not access - b is non static
		//m2();
		System.out.println(sd.b);
		sd.m2();
		sd.m();
	} 
}
