package javaProgramming_8;

public class FindingMinAndMaxValueFrom2DArray {

	public static void main(String[] args) {
		
		int arr [] [] = {
				{2,2,3},
				{ 20, 30, 10, 7, 10},
				{ 20, 0, 60, -7, 1000}
				};
		int max = arr [0] [0];
		int min = arr[0] [0];
		
		for(int [] row:arr) {
			for(int i: row ) {
				if(i>max) {
					max=i;
				}
				if(i<min) {
					min=i;
				}
			}
		}
		
		System.out.println(max);
		System.out.println(min);

	}

}
