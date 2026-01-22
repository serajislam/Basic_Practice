package thisKeyword;

public class ThisKeyword {

	
	
	
/*	
	//instance variable 
	int a,b;
	
	public void setData( int x, int y) // x & y local variable
	{
		a = x;
		b = y;
		
	}
	
	public void displayData()
	{
		System.out.println(a+"  "+b);
		
	}
	
*/
	
	
	// using this kewword. when we want to keep same name for instance and local variable, need to use this keyword
	// this is always reference to class
	
	//instance variable 
		int a,b;
		
		public void setData( int a, int b) // x & y local variable
		{
			
			this.a = a;
			this.b = b;
			
		}
		
		public void displayData()
		{
			System.out.println(a+"  "+b);
			
		}
		
	

}
