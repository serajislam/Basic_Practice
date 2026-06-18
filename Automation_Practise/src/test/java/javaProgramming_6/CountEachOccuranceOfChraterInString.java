package javaProgramming_6;

import java.util.HashMap;
import java.util.Map;

public class CountEachOccuranceOfChraterInString {

	public static void main(String[] args) {
		
		String str ="I am learning java";
		
		Map<Character,Integer> map = new HashMap<Character,Integer>();
		
		for(char ch:str.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0)+1);
			
		}

		System.out.println(map);
		
		
	}

}
