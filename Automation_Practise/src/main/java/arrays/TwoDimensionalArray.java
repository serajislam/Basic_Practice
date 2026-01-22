package arrays;

public class TwoDimensionalArray {

	public static void main(String[] args) {
		
		//decalring array
		//approach 1: decalring array
		int a [][] = new int [5][2];
		//assing value into array
/*
		a [0][0]=100;
		a [0][1]=200;
		
		a [1][0]=300;
		a [1][1]=400;
		
		a [2][0]=500;
		a [2][1]=600;
		
		a [3][0]=700;
		a [3][1]=800;
		
		a [4][0]=900;
		a [4][1]=1000;
		
*/		
		
		//approach 2
		//decalring array and assing value into array
		int b [][] = { 
				{100,200}, 
				{300,400}, 
				{500,600}, 
				{700,800}, 
				{900,1000} };
		
		//find size of array
		//System.out.println(b[2].length); //returns no of rows in specific column
		//System.out.println(b.length); //returns no of rows 
		
		//read single value from array
		//System.out.println(b[2][0]);
		
		// read all the value from array
		//first approach
/*
		for(int i =0;i<5;i++) {
			for(int j =0;j<2;j++) {
				
				//original statement 
				//System.out.println(b[i][j]);
				
				// to print value in same as array value
				System.out.print(b[i][j] + " ");
			}
			//this statement will return same as array value 
			System.out.println();
			
		}
*/
		
/*
		//second approach
		for(int i =0;i<b.length;i++) {
			for(int j=0;j<b[i].length;j++)
			{
				//original statement
				//System.out.println(b[i][j]);
				// to print value in same as array value
				System.out.print(b[i][j] + " ");
			}
			//this statement will return same as array value 
			System.out.println();
		}
		
*/
		
		//recomemded for loop to used in array
		//enhance/each for loop
		for(int i[]:b) {
			for(int j:i) {
				
				//original statement
				//System.out.println(j);
				// to print value in same as array value
				System.out.print(j + " ");
			}
			//this statement will return same as array value 
			System.out.println();
		}
	
	}

}
