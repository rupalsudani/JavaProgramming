package day9;

public class CountNoofWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s= "welcome to java selenium";
		int count=1;
		for(int i=0;i<s.length()-1;i++)
		{
			if((s.charAt(i)==' ') && (s.charAt(i+1)!=' ')) 
			{
				count++;
			}
		}
		System.out.println("Total word in string is : " +count);
	}

}
