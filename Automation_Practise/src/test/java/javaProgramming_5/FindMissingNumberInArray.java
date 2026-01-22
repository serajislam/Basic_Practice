package javaProgramming_5;

import java.util.Arrays;

public class FindMissingNumberInArray {

	public static void main(String[] args) {
		int a [] = {1,2,3,5,6};
		
		Arrays.sort(a);
		
		for(int i=0;i<a.length-1;i++) {
			if(a [i+1] != a[i] +1) {
				for (int j = a[i] + 1; j < a[i + 1]; j++) {
                    System.out.println(j);
                }
				
			}
		}

	}

}
