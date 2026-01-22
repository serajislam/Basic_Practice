package loop;

public class WhileLoop {

	public static void main(String[] args) {
		
		System.out.println("-----------While Loop------------");
		int i =1;
		while(i<=5) {
			System.out.println(i);
			i++;
		}
		//print even number 1---10
		System.out.println("---------print even number 1---10--------------");
		int j=2;
		while(j<=10) {
			if(j%2==0) {
				System.out.println(j);
				j+=2;
			}
			
		}
		
		
		//print odd number 1---10
		System.out.println("---------print odd number 1---10--------------");
		int k=1;
		while(k<=10) {
			if(k%2!=0) {
				System.out.println(k);
			}
			k++;
		}
	
		
	}

}
