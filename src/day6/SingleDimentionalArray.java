package day6;

public class SingleDimentionalArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Approach 1
		/*int a[] = new int[5];
		a[0]=100;
		a[1]=200;
		a[2]=300;
		a[3]=400;
		a[4]=500;*/
		
		//Approach 2
		int a[] = {100,200,300,400,500};
		System.err.println("Size of Array a is : " + a.length);
		
		//read single value from array
		System.out.println(a[4]);
		
		//read multiple values
		//normal for loop
		/*for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]);
		}*/
		
		//enhanced for loop /for ... each loop
		for(int x : a)
		{
			System.out.println(x);
		}
	}

}
