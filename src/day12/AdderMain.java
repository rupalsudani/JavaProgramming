package day12;

public class AdderMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Adder addobj= new Adder();
		addobj.sum(); //1
		addobj.sum(10,20);//2
		addobj.sum(10.5,20);//4
		addobj.sum(10,20.5);//3
		addobj.sum(10,20,30);//5
		
	}

}
