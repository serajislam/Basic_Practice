package exceptionHandle;

import java.util.Scanner;

public class ExceptionHandle {

	public static void main(String[] args) throws Exception {
		
		System.out.println("Program is started-----");
		Scanner sc = new Scanner(System.in);
/*		
		//exm 1
		
		int num = sc.nextInt();
		
		try {
			System.out.println(100/num);//ArithmeticException
		} catch (ArithmeticException ae) {
			
			System.out.println("Invalid intput provided");
			System.out.println(ae.getMessage());
			
		}
*/
		
		


/*
		//exm 2
		 // single exception handle
		  //Can be used when know about exception
		int a[]= new int [5];

			System.out.println("Enter possition (0-4) :"); //ArrayIndexOutOfBoundsException
		int pos = sc.nextInt();
		System.out.println(" Enter the value ");
		int value  = sc.nextInt();
		
		try {
			a[pos] = value;
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid position--");
			System.out.println(e.getMessage());
		}
		
	
*/	
		
/*
		//exm 3
		// single exception handle
		//Can be used when know about exception
		String s = "welcome";
		try {
			int num = Integer.parseInt(s);//NumberFormatException
			System.out.println(num );
		} catch (NumberFormatException e) {
			System.out.println("Invalid input");
			System.out.println(e.getMessage());
			
		}
		
		System.out.println("program is ended------");
		
*/	

	
		//exm 4
		
		//handle all type of exception using Exception
		// its parent class of all type of Exception
		String s = null;
		try {
			System.out.println(s.length());
			
		} 
		
		catch (Exception e) {
			System.out.println("Exception handle----");	
		}
/*
 * 
 *     // multiple exception handle by multiple catch
		//Can be used when know about exception
		catch (NumberFormatException e) {
			System.out.println("NumberFormatException");	
		}
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("ArrayIndexOutOfBoundsException");	
		}
		
		catch (NullPointerException e) {
			System.out.println("NullPointerException");	
		}
		
		
*/		
		System.out.println("program is ended------");
		
		

	}


}
