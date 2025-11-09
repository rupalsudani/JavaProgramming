package day17;

public class DataConversionMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//String to Int
		//String s="Welcome";//not convert to int
		/*String s1="10";
		String s2="20";
		System.out.println(Integer.parseInt(s1)+Integer.parseInt(s2));*/
		
		//String to Double
		//String s1="10.2";
		//String s2="20.3";
		//System.out.println(Double.parseDouble(s1)+Double.parseDouble(s2));
		
		//String to Boolean
		//String s="true";//other than true is you pass any sting that will return false
		//System.out.println(Boolean.parseBoolean(s));
		
		//int, double, boolean, char  -- String
		int a=10;
		double d=10.5;
		char c='a';
		boolean b= true;
		
		System.out.println(String.valueOf(a));
		System.out.println(String.valueOf(d));
		System.out.println(String.valueOf(c));
		System.out.println(String.valueOf(b));
		
		
		
	}

}
