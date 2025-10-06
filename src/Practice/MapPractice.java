package Practice;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MapPractice {
	
	public static void main(String args[]) {
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		
		for(int i=0;i<5;i++) {
			map.put((1+i),(101+i));
		}
		
//		System.out.println(map.get(5));
//		
//		if(map.containsKey(2)) {
//			System.out.println(map.get(2));
//		}
//		
//		if(map.containsValue(101)) {
//			System.out.println(map.get(1));
//		}
		
		for(int j=1;j<=map.size();j++) {
			System.out.println(map.get(j));
		}
		Set<Integer> setInt = map.keySet();
		
		Iterator itr = setInt.iterator();
		
		while(itr.hasNext()) {
			System.out.println(map.get(itr));
		}
	}

}
