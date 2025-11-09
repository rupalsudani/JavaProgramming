package day5;

public class NoofEvenOddDigitinNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=12345;
		//int revnum=0;
		int oddnum=0;
		int evennum=0;
		while(num!=0)
		{
			if(num%2 == 0)
			{
				evennum=evennum+1;
			}
			else
			{
				oddnum=oddnum+1;
			}
			num = num/10;//remove last digit from original number
		}
		System.out.println("No of Even digit is : " +evennum);
		System.out.println("No of Odd digit is : " +oddnum);
	}

}
