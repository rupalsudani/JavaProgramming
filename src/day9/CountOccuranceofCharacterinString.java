package day9;


public class CountOccuranceofCharacterinString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "ababc cbaaabc";
		int count=0;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)=='a')
					{
						count++;
					}
		}
		System.out.println("Occurance of is" +count);
	}

}
