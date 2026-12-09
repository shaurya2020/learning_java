package hasmap;

import java.util.HashMap;
import java.util.Map;

public class HasMAp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<Integer, String> map = new HashMap<>();

		map.put(1, "Apple");
		map.put(2, "Banana");
		map.put(3, "Mango");
		map.remove(2);
		for (Integer key : map.keySet()) {
			System.out.println(key + "=" + map.get(key));
		}
	}

}
