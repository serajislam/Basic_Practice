package javaProgramming_5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.hpsf.Array;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSourceType;

public class JavaProgramming_5 {

	public static void main(String[] args) {

/*
		int num =65671;
		int even =0;
		int odd =0;
		
		String evenDigit="";
		String OddDigit="";
		
		while(num!=0) {
			int rem =num%10;
			if(rem%2==0) {
				even++;
				evenDigit=rem + " " + evenDigit;
			}
			else {
				odd++;
				OddDigit = rem + " " + OddDigit;
			}
			num=num/10;
		}
		
		System.out.println("Total Even number: " + even  + " | even digit " + evenDigit);
		System.out.println("Total odd number: " + odd + " | odd digit " + OddDigit);
		

		int num =5;
		long fac =1;
		
		for(int i=1;i<=num;i++) {
			fac= fac*i;
		}
		
		System.out.println(fac);
		

		int arr [] = {2,4,7};
		
		Arrays.sort(arr);
		
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i+1] != arr[i] +1) {
				for(int j=arr[i] +1;j<arr[i+1];j++) {
					System.out.println(j);
				}
			}
		}
		

		
		int arr [] = {2,4,7,1,10,6};
		
		List<Integer> even = new ArrayList<Integer>();
		List<Integer> odd = new ArrayList<Integer>();
		
		int evenCount =0;
		int oddCount =0;
		
		for(int i:arr) {
			if(i%2==0) {
				even.add(i);
				evenCount++;
			}
			else {
				odd.add(i);
				oddCount++;
			}
		}
		
		System.out.println(even + " Total even count : " + evenCount);
		System.out.println(odd + " Total odd count : " + oddCount);
		
*/
		
		
		int arr [] = {2,10};
		int sum =0;
		for(int i:arr) {
			sum=sum+i;
		}
		
		System.out.println(sum);
		
	}


}
