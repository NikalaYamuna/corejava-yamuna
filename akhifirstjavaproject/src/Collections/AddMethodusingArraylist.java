package Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class AddMethodusingArraylist {

	public static void main(String[] args) {
		Collection<String> info = new ArrayList<>();
		Map<String, Integer> m = new HashMap<>();
		Collection<Object> mixedInfo = new ArrayList<>();
		info.add("Akhila");
		info.add("B.Tech-JBREC");
		info.add("CSE");
		m.put("Yamu", 4);

		mixedInfo.add("Akhila");
		mixedInfo.add(4);
		mixedInfo.add(8.9f);

		System.out.println(info);
		System.out.println(m);

		System.out.println(mixedInfo);

	}
}
