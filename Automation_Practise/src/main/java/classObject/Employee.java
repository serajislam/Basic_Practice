package classObject;

public class Employee {
	
	int eID;
	String eName;
	int eSal;
	
	

	//creating method to display Employee data
	public void display() {
		System.out.println("Employee ID: " + eID);
		System.out.println("Employee ID: " + eName);
		System.out.println("Employee ID: " + eSal);
	}
	
	//creating method to set Employee data & assign to display method
	public void empData(int id,String name, int salary) {
		eID =id;
		eName =name;
		eSal = salary;
		
		System.out.println(id);
		System.out.println(name);
		System.out.println(salary);
	}
	
	//creating constructor to set Employee data & assign to display method
	public Employee(int id,String name, int salary) {
		eID =id;
		eName =name;
		eSal = salary;
	}
	
	
	
	
	
	
	

}
