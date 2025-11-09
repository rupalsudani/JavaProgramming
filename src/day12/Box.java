package day12;

public class Box {
	double width,height,depth;
	Box()//1 Default constructor
	{
		width=height=depth=0;
	}
	Box(double w,double h, double d)//2 //parameterized constructor
	{
		width=w;
		height=h;
		depth=d;
	}
	Box(double len)//3 //different parameter
	{
		width=height=depth=len;
	}
	Double Volume()
	{
		return(width*height*depth);
	}
}
