package javaProgramming_5;


public class JavaProgramming_5 {

	public static void main(String[] args) {

/*
		int num =97656;
		int even =0;
		int odd =0;
		
		String evenDigit ="";
		String oddDigit ="";
		
		while(num!=0) {
			int rem = num%10;
			if(rem%2==0) {
				even++;
				
				evenDigit= rem + " " + evenDigit;
			}
			else {
				odd++;
				oddDigit= rem + " " + oddDigit;
			}
			num=num/10;
		}
		
		System.out.println("Total even number: " + even  + " | Even digit " + evenDigit);
		System.out.println("Total odd number: " + odd + " | Odd digit " + oddDigit);
		

		int num =5;
		long fac =1;
		for(int i=1;i<=num;i++) {
			fac= fac*i;
		}
		System.out.println(fac);
		

		
		int arr [] = {1,3,5,7};
		
		Arrays.sort(arr);
		
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i+1] != arr[i] +1) {
				for(int j=arr[i]+1;j<arr[i+1];j++) {
					System.out.println(j);
				}
			}
		}
		

		
		int arr [] []= {
				{1,3,5,7,9,6},
				{1,0,10,7,90,6},
				{1,9,50,70,9,6}
		       };
		
		List<Integer> even = new ArrayList<>();
		List<Integer> odd = new ArrayList<>();
		
		for(int [] row: arr) {
			for(int i:row) {
				if(i%2==0) {
					even.add(i);
				}
				else {
					odd.add(i);
				}
			}
		}
		
				
		System.out.println(even);
		System.out.println(odd);
		
*/
		
		
		int arr [] = {1,3,5,7};
		int sum=0;
		for(int i:arr) {
			sum=sum+i;
		}
		
		System.out.println(sum);
	}

}
