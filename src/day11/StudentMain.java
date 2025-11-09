package day11;

public class StudentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//student stu = new student();
		
		//1. using object reference variable
		/*stu.sid=101;
		stu.sname="john";
		stu.grad='A';*/
		
		//2.using method
		//stu.setStudentData(102, "david", 'B');
		//stu.printStudentData();
		
		//3 using constructor.
		student stu = new student(103,"Nayva",'A');
		stu.printStudentData();
}

}
