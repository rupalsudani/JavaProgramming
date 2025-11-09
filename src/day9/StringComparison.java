package day9;

public class StringComparison {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//case 1
		/*String s1="welcome";
		String s2="welcome";
		System.out.println(s1==s2);	//true
		System.out.println(s1.equals(s2));	//true*/
		
		
		//case 2
		/*String s1=new String("welcome");
		String s2=new String("welcome");
		System.out.println(s1);	//welcome
		System.out.println(s2); //welcome
		System.out.println(s1==s2);	//false
		System.out.println(s1.equals(s2));	//true*/
		
		//case3
		/*String s1="abc";
		String s2=new String("abc");
		System.out.println(s1==s2);//false
		System.out.println(s1.equals(s2));//true*/
		
		//case 4
		String s1="abc";
		String s2=new String("abc");
		String s3=s2;
		System.out.println(s1==s2); //false
		System.out.println(s1.equals(s2));//true
		System.out.println(s2==s3);//true bcoz objects are same
		System.out.println(s2.equals(s3));//true bocz value of objects are same
		
		System.out.println(s1==s3);//false
		System.out.println(s1.equals(s3));//true
	}

}
