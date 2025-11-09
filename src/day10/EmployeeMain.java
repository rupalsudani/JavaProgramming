package day10;
public class EmployeeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp1= new Employee();	//object
		emp1.empid=101;
		emp1.name="john";
		emp1.job="Manager";
		emp1.sal=50000;
		emp1.display(); 
		
		Employee emp2= new Employee();	//object
		emp2.empid=102;
		emp2.name="david";
		emp2.job="Engineer";
		emp2.sal=80000;
		emp2.display(); 
	}

}
