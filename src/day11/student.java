package day11;

public class student {

	int sid;
	String sname;
	char grad;
	
	void printStudentData()
	{
		System.out.println(sid +" "+sname+ " "+grad);
	}
	
	void setStudentData(int id,String name, char gr)
	{
		sid=id;
		sname=name;
		grad=gr;
	}
	
	student(int id,String name, char gr)
	{
		sid=id;
		sname=name;
		grad=gr;
	}
}
