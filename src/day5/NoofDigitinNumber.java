package day5;

public class NoofDigitinNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=123456789;
		//int revnum=0;
		int count=0;
		while(num!=0)
		{
			//int digit = num%10;//get last digit
			count=count+1;
			//revnum = revnum*10+digit;//addit to reverse number
			num = num/10;//remove last digit from original number
		}
		System.out.println("No of digit is : " +count);
	}

}
