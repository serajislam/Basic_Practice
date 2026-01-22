package loop;

public class ForLoop {

	public static void main(String[] args) {
		
		
		System.out.println("----------printing for loop value--------------");
		for(int i=1;i<=5;i++) {
			System.out.println(i);
		}
		
		System.out.println("----------printing even number from 1-10--------------");
		
		
		//print even number 1---10
		for(int j=2;j<=10;j+=2) {
			if(j%2==0) {
				System.out.println(j);
			}
		}
		
		System.out.println("----------printing odd number from 1-10--------------");
		//print odd number 1---10
		for(int k =1;k<=10;k+=1) {
			if(k%2!=0) {
				System.out.println(k);
			}
		}

	}

}
