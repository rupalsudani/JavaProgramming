package day9;

public class StringVsStringBufferVsStringBuilder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//String - immutable
		String  s= "welcome";
		s.concat(" to java");
		System.out.println(s);//immutable - can not change original value of s
		
		//StringBuffer - mutable
		StringBuffer sbf = new StringBuffer("welcome");
		sbf.append(" to java");
		System.out.println(sbf); //mutable - can change
		
		//StringBuilder - mutable
		StringBuilder sb = new StringBuilder("welcome");
		sb.append(" to java");
		System.out.println(sb); //mutable - can change

	}

}
