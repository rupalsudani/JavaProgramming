package day9;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Approach1
		/*String s="welcome";
		String rev="";
		for(int i=s.length()-1;i>=0;i--)
		{
			rev=rev+s.charAt(i);
		}
		System.out.println("Reverse String is :" +rev);*/
		
		//Approach 2
		//By converting string to charArray
		/*String s="welcome";
		String rev="";
		char a[]=s.toCharArray();
		 
		for(int i=a.length-1;i>=0;i--)
		{
			rev=rev+a[i];
		} 
		System.out.println("Reverse String is :" +rev);*/
		
		//Approach 3
		//using StringBuffer class
		/*StringBuffer s = new StringBuffer("welcome");
		System.out.println("Reverse string is :"  +s.reverse());*/
		
		//Approach 4
		//StringBuilder
		StringBuilder s = new StringBuilder("welcome");
		System.out.println("Reverse string is :"  +s.reverse());
	}

}
