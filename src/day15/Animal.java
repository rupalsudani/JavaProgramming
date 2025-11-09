package day15;

	

public class Animal {
	String color="white";
	void eat()
	{
		System.out.println("eating nothing..");
	}
	
}
class Dog extends Animal
{
	String color="black";
	void displayColor()
	{
		System.out.println(super.color);
	}
	void eat()
	{
		super.eat();
		//System.out.println("eating bread..");
	}
}
