package day6;

public class TwoDimentionalArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//approach 1
		/*int a[][] = new int[3][2];
		a[0][0]=100;
		a[0][1]=200;
		a[1][0]=300;
		a[1][1]=400;
		a[2][0]=500;
		a[2][0]=600;
		System.out.println(a[1][1]);*/
		
		//Approach 2
		int a[][]= {{100,200},{300,400},{500,600}};
		
		//find size of array
		System.out.println("length of rows " +a.length);
		System.out.println("length of columns " +a[0].length);
		
		//read single value from array
		//System.out.println(a[2][1]);//600
		
		//read multiple values from array
		//normal for loop
		/*for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a[0].length;j++)
			{
				System.out.println(a[i][j]+  " ");
			}
			System.out.println();
		}*/
		
		//enhanced for loop
		for(int arr[]:a)
		{
			for(int x:arr)
			{
				System.out.print(x+ " ");
			}
			System.out.println();
		}
		
		
	}

}
