package day11;

public class GreetingsMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Greetings gr= new Greetings();
		gr.m1();//1
		
		
		String msg = gr.m2();//2
		System.out.println(msg);
		
		gr.m3("rupal");
		
		String msg1= gr.m4("navya");
		System.out.println(msg1);
	}

}
