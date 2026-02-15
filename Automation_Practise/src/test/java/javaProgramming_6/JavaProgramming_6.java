package javaProgramming_6;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class JavaProgramming_6 {

	public static void main(String[] args) {

/*
		String st ="interview";
		
		Map<Character,Integer> map = new HashMap<>();
		
		for(char ch:st.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0)+1);
		}
		
		System.out.println(map);
		

		String wordOccurance = "Hi! how are you?";
		String str [] =wordOccurance.split(" ");
		
		Map<String,Integer> map = new HashMap<>();
		for(String st:str) {
			map.put(st, map.getOrDefault(st, 0)+1);
		}
		
		System.out.println(map);
		
		

		String st ="interview";
		int count =0;
		for(int i=0;i<st.length();i++) {
			if(st.charAt(i)=='i') {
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
		int [] arr2= {20,3,100,7,10};
		boolean status =true;
		
		if(arr1.length==arr2.length) {
			for(int i=0;i<arr1.length;i++) {
				if(arr1[i] != arr2[i]) {
					status =false;
				}
			}
		}
		else {
			status =false;
		}
		
		if(status==true) {
			System.out.println("Equal");
		}
		else
			System.out.println("Not Equal");
			

		
		int[] arr = { 20, 30, 100, 7, 10, };
		
		int max=arr[0];
		int min=arr[0];
		
		for(int i:arr) {
			if(i>max) {
				max=i;
			}
			if(i<min) {
				min=i;
			}
		}
		
		System.out.println(max);
		System.out.println(min);
		
*/
		int[] arr = { 20, 300, 100, 7, 10, };
		int max=Integer.MIN_VALUE;
		int secMax =Integer.MIN_VALUE;
		
		for(int i:arr) {
			if(i>max) {
				secMax=max;
				max=i;
			}
			else if(i>secMax && i!=max) {
				secMax=i;
			}
		}
		
		System.out.println(secMax);
		
	}
	

	}


