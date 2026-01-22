package classObject;

public class Student {

	int sID;
	String sName;
	double sGrade;

	public void setStudentData(int id, String name, double grade) {

		sID = id;
		sName = name;
		sGrade = grade;
		
		System.out.println(id);
		System.out.println(name);
		System.out.println(grade);

	}
	
	public void display() {
		System.out.println(sID);
		System.out.println(sName);
		System.out.println(sGrade);
		
	}
	
	
	public Student(int id, String name, double grade) {

		sID = id;
		sName = name;
		sGrade = grade;
	

	}

}
