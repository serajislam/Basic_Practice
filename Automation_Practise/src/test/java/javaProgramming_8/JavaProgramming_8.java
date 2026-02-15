package javaProgramming_8;

import java.util.HashMap;
import java.util.Map;

public class JavaProgramming_8 {

	public static void main(String[] args) {


		String word ="I am learning java";
		String words [] = word.split(" ");
		
		Map<String,Integer> map = new HashMap<String,Integer>();
		
		for(String str:words) {
			map.put(str, map.getOrDefault(str, 0)+1);
		}
		
		System.out.println(map);
	
	}

}
