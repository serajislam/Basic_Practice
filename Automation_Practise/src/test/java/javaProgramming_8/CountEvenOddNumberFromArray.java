package javaProgramming_8;

public class CountEvenOddNumberFromArray {

	public static void main(String[] args) {
		
		int arr [] = {2,4,7,1,10,6};
		int evenCount =0;
		int oddCount =0;
		
		for(int i:arr) {
			if(i%2==0) {
				evenCount++;
			}
			else {
				oddCount++;
			}
		}
		System.out.println(evenCount);
		System.out.println(oddCount);

	}

}
