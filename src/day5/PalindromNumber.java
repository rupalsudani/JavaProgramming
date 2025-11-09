package day5;

public class PalindromNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=1234;
		int orignum = num;
		int revnum=0;
		int digit;
		while(num!=0)
		{
			digit = num%10;//get last digit
			revnum = revnum*10+digit;//addit to reverse number
			num = num/10;//remove last digit from original number
		}
		System.out.println(revnum);
		if(orignum==revnum)
		{
			System.out.println(orignum + " is palindrom number");
		}
		else
		{
			System.out.println(orignum + " is not palindrom number");
		}
	}

}
