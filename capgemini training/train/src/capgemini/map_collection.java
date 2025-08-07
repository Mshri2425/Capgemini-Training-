package capgemini;
import java.util.*;

public class map_collection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<String,String> hm=new HashMap<String, String>();
		hm.put("name","ram");
		hm.put("age", "52");
		hm.put("city","erode");
		int age=Integer.parseInt(hm.get("age"));
		
		Set<String> keys=hm.keySet();
		Collection<String> values=hm.values();
		Set both=hm.entrySet();
		System.out.println(age);
		System.out.println(keys);
		System.out.println(values);

	}

}
