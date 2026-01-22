package classObject;

public class EmployeeMain {

	public static void main(String[] args) {
		
		
		//creating object of Employee class
		//Employee emp = new Employee();
		
		//assign data using object reference variable
		
	/*
		emp.eID = 101;
		emp.eName = "Satveek Islam";
		emp.eSal= 10000;
		emp.display();
*/		
		//assign data using user defined method
		//emp.empData(1001, "Bina", 20000);
		
		
		//assign data using constructor
		Employee emp = new Employee(101, "Satveek Islam", 30000);
		emp.display();
		

	}
	
	
	
	

}
