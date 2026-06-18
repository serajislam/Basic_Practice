package javaProgramming_6;

public class FindingMinAndMaxValueInArray {

	public static void main(String[] args) {

		int[] arr = { 20, 3, 100, 7, 10, };

		int max = arr[0];
		int min = arr[0];
		
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
			if (arr[i] < min) {
				min = arr[i];
			}
		}
		System.out.println(max);
		System.out.println(min);

		
/*
		int[] arr = { 20, 3, 100, 7, 10 };

		int max = arr[0];
		int min = arr[0];

		for (int i : arr) {
			if (i > max) {
				max = i;
			}
			if (i < min) {
				min = i;
			}
		}

		System.out.println(max);
		System.out.println(min);
		
*/

	}

}
