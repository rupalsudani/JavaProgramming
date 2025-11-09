package day8;

public class StringMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="welcome";
		System.out.println(s);
		
		//length of string (no. of character)
		System.out.println("Length of string is :"+s.length());//7
		System.out.println("welcome".length());
		
		//concat() - joining strings
		String s1="welcome";
		String s2=" to java";
		String s3=" automation";
		System.out.println(s1+s2+s3);
		System.out.println(s1.concat(s2).concat(s3));
		System.out.println("welcome".concat(" to java").concat(" automation"));
		
		s="   welcome   ";
		System.out.println(s.length());//13
		System.out.println(s.trim().length());//7

		//chatAt() - returns a character from string based on index
		//index starts from 0
		s="welcome";
		System.out.println(s.charAt(3));//c
		System.out.println(s.charAt(0));//w
		
		//contains() - returns true or false
		System.out.println(s.contains("wel")); //true
		System.out.println(s.contains("Wel")); //false
		System.out.println(s.contains("come")); //true
		
		//equals(), equalsignorecase() - compare string
		s1="welcome";
		s2="welcome";
		
		System.out.println(s1.equals(s2)); //true
		System.out.println(s1.equals("Welcome"));//false
		System.out.println(s1.equalsIgnoreCase("Welcome"));//true
		
		//replace -  replace single or multiple character in string
		s="welcome to selenium java selenium c# selenium python";
		System.out.println(s.replace('e', 'x'));
		System.out.println(s.replace("selenium","vb"));
		
		//substring - extract substring from main string
		//starting index 0
		//ending index 1
		s="welcome";
		System.out.println(s.substring(2,5));
		
		
		
		
		  
		
	}

}
