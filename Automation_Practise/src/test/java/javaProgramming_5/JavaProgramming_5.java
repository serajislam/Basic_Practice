package javaProgramming_5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.hpsf.Array;

public class JavaProgramming_5 {

	public static void main(String[] args) {

		
/*
		int num=87641;
		int even =0;
		int odd =0;
		String evenDigit ="";
		String oddDigit ="";
		while(num!=0) {
			int rem =num%10;
			if(rem%2==0) {
				even++;
				evenDigit= rem+ " " + evenDigit;
				
			}
			else {
				odd++;
				
				oddDigit=rem+ " " + oddDigit;
			}
			num=num/10;
		}
		
		System.out.println("Total even no: " + even + " | even digits: " + evenDigit);
		System.out.println("Total odd no: " + odd + " | odd digits: " + oddDigit);
		

		
		// factorial number
		int num =5;
		long fac =1;
		for(int i=1;i<=num;i++) {
			fac =fac*i;
		}
		
		System.out.println(fac);
		
		

		// find missing number in a array
		int arr [] = {1,2,5,8,9,10};
		Arrays.sort(arr);
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i+1] != arr[i] +1) {
				for(int j=arr[i]+1;j<arr[i+1];j++) {
					System.out.println(j);
				}
			}
		}
		

		//print even or odd number from an array
		int arr [] = {1,2,5,8,9,10};
		List<Integer> even = new ArrayList<Integer>();
		List<Integer> odd = new ArrayList<Integer>();
		
		for(int input:arr) {
			if(input%2==0) {
				even.add(input);
			}
			else {
				odd.add(input);
			}
		}
		
		System.out.println("Even no: " + even);
		System.out.println("Odd no: " + odd);
		
*/
		
		int arr [] = {1,2};
		int sum=0;
		for(int value:arr) {
			sum=sum+value;
		}
		System.out.println(sum);
		
	}


}
