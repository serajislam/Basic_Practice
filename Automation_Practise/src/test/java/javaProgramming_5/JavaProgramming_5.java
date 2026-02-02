package javaProgramming_5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.hpsf.Array;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSourceType;

public class JavaProgramming_5 {

	public static void main(String[] args) {

/*

		int num =5466;
		int even =0;
		int odd =0;
		
		String evenDigit ="";
		String oddDigit ="";
		
		while(num!=0) {
			int rem =num%10;
			if(rem%2==0) {
				even++;
				evenDigit= rem + " " + evenDigit;
			}
			else {
				odd++;
				oddDigit= rem + " " + oddDigit;
			}
			num=num/10;
		}
		
		System.out.println("Total Even: " + even + "|Number of even digit: " + evenDigit);
		System.out.println("Total Odd: " + odd + "|Number of odd digit: " + oddDigit);
		

		
		int num =5;
		long fac =1;
		for(int i=1;i<=num;i++) {
			fac=fac*i;
		}
		
		System.out.println(fac);
		

		int arr [] = {2,5,8};
		
		Arrays.sort(arr);
		
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i+1] != arr[i]+1) {
				for(int j=arr[i]+1;j<arr[i+1];j++) {
					System.out.println(j);
				}
			}
		}
		

		
		int arr [] = {2,5,8};
		
		List<Integer> even = new ArrayList<Integer>();
		List<Integer> odd = new ArrayList<Integer>();
		
		for(int i:arr) {
			if(i%2==0) {
				even.add(i);
			}
			else {
				odd.add(i);
			}
		}
		
		System.out.println(even);
		System.out.println(odd);
		
*/
		
		int arr [] = {2,5,8};
		int sum=0;
		
		for(int a:arr) {
			sum=sum+a;
			
		}
		
		System.out.println(sum);
	
	}


}
