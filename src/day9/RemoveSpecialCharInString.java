package day9;

public class RemoveSpecialCharInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="wel$^c*o!@me";
		String result=s.replaceAll("[^a-zA-Z0-9]","");
		System.out.println("Formated string is :" +result);
	}

}
