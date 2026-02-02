package javaProgramming_6;

import java.util.Arrays;

public class FindingEqualityOfTwoArrays {

	public static void main(String[] args) {
		int [] arr1= {20,3,100,7,10};
		int [] arr2= {20,3,100,7,1};

/*
		//approach 1
		if(Arrays.equals(arr1, arr2)) {
			System.out.println("Arrays is equal");
		}
		else {
			System.out.println("Arrays is not equal");
		}
		
*/
		//approach 2
		boolean status = true;
		
		if(arr1.length==arr2.length) {
			for(int i=0;i<arr1.length;i++) {
				
				if(arr1[i] != arr2[i]) {
					status=false;
				}
			}
		}
		
		else {
			status=false;
		}
		
		if(status==true) {
			System.out.println("Arrays are equal");
		}
		else
		System.out.println("Arrays are not equal");
		
		
		

	}

}
