package day18;

public class FinallyBlock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				 System.out.println("program is started..");
				 String s=null;
				 try {
				 System.out.println(s.length());}
			
				 catch(NullPointerException e)
				 {
					 System.out.println("Catch block Handled exceptions..");
					 System.out.println(e.getMessage());
				 }
				 finally {
					 System.out.println("you entered into finally block");
				 }
				 System.out.println("program finished..");
			}


}
