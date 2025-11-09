package day9;

public class RemoveWhiteSpaceinString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="welcome to java seleniu m";
		String f = s.replaceAll("\\s", "");
		System.out.println("Final string is " +f);
	}

}
