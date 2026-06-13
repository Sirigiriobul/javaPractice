package collections;

import java.util.HashMap;
import java.util.Map;

public class Occurrence {
	
	public static void main(String[] args) {
		int[] num= {1,2,4,3,2,1};
		
		HashMap<Integer,Integer>map=new HashMap<>();
		
		for(int arr:num) {
			map.put(num, map.getOrDefault(num, 0)+1);		
		}
		
	}

}
