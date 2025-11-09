package day5;

public class SumofDigitinNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=1234512;
		//int revnum=0;
		int sum=0;
		while(num!=0)
		{
			int digit = num%10;//get last digit
			sum=sum+digit;
			//revnum = revnum*10+digit;//addit to reverse number
			num = num/10;//remove last digit from original number
		}
		System.out.println("Sum of no is : " +sum);
	}

}
