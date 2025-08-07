package capgemini;

import java.util.List;
import java.lang.reflect.Array;
import java.util.Arrays;

public class array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] cities= {"krr","kmu","cbe","ede"};
		//enhanced loop
		//for(element : array)
		for(String city:cities) {
			System.out.print(city+" ");
		}
		System.out.println();
		List list=Arrays.asList("cbe","ede","kmu","krr");
		list.forEach(city -> System.out.print(city+" "));
		
		System.out.println();
		list.forEach(System.out::print);
		list.forEach(array::print);
	}
	private static void print(Object object1) {
		String str=object1.toString();
		System.out.println(str.toUpperCase());
	}

}
