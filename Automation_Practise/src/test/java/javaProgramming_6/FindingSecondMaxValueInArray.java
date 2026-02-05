package javaProgramming_6;

public class FindingSecondMaxValueInArray {

	public static void main(String[] args) {

		int[] arr = { 20, 3, 100, 7, 10, 120 };
		int max = Integer.MIN_VALUE;
		int secMax = Integer.MIN_VALUE;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > max) {
				secMax = max;
				max = arr[i];
			} else if (arr[i] > secMax && arr[i] != max) {
				secMax = arr[i];
			}
		}
		System.out.println(secMax);

		
/*
		int[] arr = { 200, 3, 100, 7, 10 };

		int max = Integer.MIN_VALUE;
		int secMax = Integer.MIN_VALUE;

		for (int i : arr) {
			if (i > max) {
				secMax = max;
				max = i;
			} else if (i > secMax && i != max) {
				secMax = i;
			}
		}

		System.out.println(secMax);
		
*/

	}

}
