package day5;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=1234;
		int revnum=0;
		int digit;
		while(num!=0)
		{
			digit = num%10;//get last digit
			revnum = revnum*10+digit;//addit to reverse number
			num = num/10;//remove last digit from original number
		}
		System.out.println(revnum);
	}

}
