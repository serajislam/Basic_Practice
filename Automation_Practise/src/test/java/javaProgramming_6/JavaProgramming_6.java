package javaProgramming_6;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class JavaProgramming_6 {

	public static void main(String[] args) {

		
/*
		String str ="Interview";
		str=str.trim().toLowerCase();
		
		Map<Character, Integer> map = new HashMap<Character, Integer>();
		
		if(str == null || str.isEmpty()) {
			System.out.println("Empty String");
			return;
		}
		
		for(char ch :str.toCharArray()) {
			if(ch !=' ') {
				map.put(ch, map.getOrDefault(ch, 0)+1);
			}
		}
		
		System.out.println(map);
		

		
		String str ="Interview";
		str=str.trim().toLowerCase();
		
		int count =0;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)=='r') {
				count++;
			}
		}
		
		System.out.println(count);
		

		
		int [] arr1= {20,3,100,7,10};
		int [] arr2= {20,3,100,7,1};
		
		if(Arrays.equals(arr1, arr2)) {
			System.out.println("Equal");
		}
		
		else
		System.out.println("Not Equal");
		

		
		int [] arr1= {20,3,100,7,10};
		int [] arr2= {20,3,100,7,1};
		
		boolean status =true;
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
			System.out.println("Equal");
		}
		else {
			System.out.println("Not Equal");
		}
		

		
		int [] arr= {20,3,100,7,10,};
		int max=arr[0];
		int min=arr[0];
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			
			if(arr[i]<min) {
				min=arr[i];
			}
		}
	
	
		System.out.println(max);
		System.out.println(min);
		
*/
		int [] arr= {20,30,1000,700,10,};
		int max =Integer.MIN_VALUE;
		int secMax = Integer.MIN_VALUE;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				secMax=max;
				max=arr[i];
			}
			else if(arr[i]>secMax && arr[i] !=max) {
				secMax=arr[i];
			}
		}
		System.out.println(secMax);
		
	}
	

	}


