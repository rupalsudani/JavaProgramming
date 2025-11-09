package day19;
//A B=C D


public class TypeCastingObjects3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Example 1
		//Object o = new String("Welcome");
		//StringBuffer sb=(StringBuffer) o;// rule 3 fail bcoz no relation between String and StringBuffer
		
		//Example 2
		//String s = new String("welcome");
		//StringBuffer sb=(StringBuffer) s;// rule 1 fails not relationship
		
		//Example 3
	//	Object o =new String("welcome");
		//StringBuffer sb=(String) o;//rule 2 faild 
		
		//Example 4
		//String s = new String("welcome");
		//StringBuffer sb=(String) s;// rule2 failed
		
		//Example 5
		Object o  = new String("welcome");
		String s  = (String) o;//valid
		System.out.println(s);
	}

}
