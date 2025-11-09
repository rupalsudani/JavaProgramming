package day7;

public class SearchingElementinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {100,200,300,400,500};
		int num = 1200;
		boolean status=false; //false - not found
		for(int x:a)
		{
			if(x==num)
			{
				System.out.println("Number is present in Array");
				status=true;
				break;
			}
			

		}
		if(status==false)
		{
		System.out.println("Number is not present in Array");
		}
		
	}

}
