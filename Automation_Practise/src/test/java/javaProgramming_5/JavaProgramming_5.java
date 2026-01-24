package javaProgramming_5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.hpsf.Array;

public class JavaProgramming_5 {

	public static void main(String[] args) {

/*
		int num =2385415;
		int evenNum=0;
		int oddNum =0;
		while(num!=0) {
			int rem =num%10;
			if(rem%2==0) {
				evenNum++;
			}
			else {
				oddNum++;
			}
			num=num/10;
		}
		
		System.out.println("Total even no " + evenNum);
		System.out.println("Total odd no " + oddNum);
		

		int num =5;
		long fac=1;
		for(int i=1;i<=num;i++) {
			fac=fac*i;
		}
		
		System.out.println(fac);
		

		int arr []= {1,2,3,6,10,4,7};
		
		List<Integer> even = new ArrayList<Integer>();
		List<Integer> odd = new ArrayList<Integer>();
		
		int evenCount =0;
		int oddCount =0;
		
		for(int a:arr) {
			if(a%2==0) {
				even.add(a);
				evenCount++;
			}
			else {
				odd.add(a);
				oddCount++;
			}
		}
		
		System.out.println(even + "| Even count " +evenCount);
		System.out.println(odd + "| Odd count " +oddCount);
		

		
		int arr []= {1,2,3,6,10};
		Arrays.sort(arr);
		
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i+1] != arr[i]+1) {
				for(int j=arr[i]+1;j<arr[i+1];j++) {
					System.out.println(j);
				}
			}
		}
		
*/
		
		int arr []= {1,2,3};
		int sum=0;
		for(int sumValue:arr) {
			sum=sum+sumValue;
		}
		
		System.out.println(sum);
		
	}


}
