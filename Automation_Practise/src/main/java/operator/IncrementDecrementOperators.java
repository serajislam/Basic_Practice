package operator;

public class IncrementDecrementOperators {

	public static void main(String[] args) {
		
		//Increment & Decrement operators  ++  --
		
		int i = 5;
		//Post Increment (i++)
		//i++;
		//System.out.println(i);
		// when save i value in another variable, it will print original value of i
		// cause post increment first initialize then increment
		//int b = i++;
		//System.out.println(b);
		
		
		//Pre Increment,First increment then initialize
		//int c = ++i;
		//System.out.println(c);
		
		i--;
		System.out.println(i);


	}

}
