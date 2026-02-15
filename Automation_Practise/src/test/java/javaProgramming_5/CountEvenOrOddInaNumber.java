package javaProgramming_5;

public class CountEvenOrOddInaNumber {

	public static void main(String[] args) {

		int num = 2345678;
		int even = 0;
		int odd = 0;
		// print number
		String evenDigit = "";
		String oddDigit = "";

		while (num != 0) {
			int rem = num % 10;
			if (rem % 2 == 0) {
				even++;
				// print number
				evenDigit = rem + " " + evenDigit;
			} else {
				odd++;
				// print number
				oddDigit = rem + " " + oddDigit;
			}
			num = num / 10;
		}
		System.out.println("Even digit:  " + even + "| Even digit: " + evenDigit);
		System.out.println("Odd digit:  " + odd + "| Odd digit: " + oddDigit);

		
		/*
		 * int num = 65436; String s = String.valueOf(Math.abs(num));
		 * 
		 * // Replace all odd digits with empty space and get the length
		 * System.out.println(s.replaceAll("[13579]", "").length()); // Even count
		 * 
		 * // Replace all even digits with empty space and get the length
		 * System.out.println(s.replaceAll("[02468]", "").length()); // Odd count
		 */
	}

}
