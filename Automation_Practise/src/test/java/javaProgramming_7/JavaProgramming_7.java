package javaProgramming_7;


public class JavaProgramming_7 {

	public static void main(String[] args) {

/*

		int num=5;
		for(int i=num;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		

		int one ="A".length();
		int ten ="AAAAAAAAAA".length();
		
		for(int i=one;i<=ten;i++) {
			System.out.println(i);
		}
		

		Integer arr [] = {2,4,3,1,2,5,4};
		System.out.println("Before removing: " + Arrays.toString(arr));
		
		List<Integer> list = new LinkedList<>(Arrays.asList(arr));
		
		Set<Integer> set = new LinkedHashSet<>();
		
		System.out.println("After removing");
		for(Integer i: list) {
			if(!set.add(i)) {
				System.out.print(i + " ");
			}
			
		}
		

		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(2,1,3,2,4,3,1,2,5,4));
		
		Set<Integer> set = new LinkedHashSet<>(list);
		
		ArrayList<Integer> result = new ArrayList<>(set);
		System.out.println(result);
		
		
*/
		String word = "I am leaning java";
		String arr [] =word.split(" ");
		
		for(String st:arr) {
			for(int i=st.length()-1;i>=0;i--) {
				System.out.print(st.charAt(i));
			}
			System.out.print(" ");
		}
		
	}

}
