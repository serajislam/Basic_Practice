package javaProgramming_8;

import java.util.HashMap;
import java.util.Map;

public class CountEachOccuranceOfWordInString {

	public static void main(String[] args) {
		
		String wordCount = "I am learning java";
		String words []=wordCount.split(" ");
		
		Map<String,Integer> map = new HashMap<String,Integer>();
		
		for(String str:words) {
			map.put(str, map.getOrDefault(str, 0)+1);
		}
		
		System.out.println(map);

	}

}
