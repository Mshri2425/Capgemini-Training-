package REVISION;
import java.util.*;

public class PDF_QN_3_char_frequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string..........");
		String str=sc.nextLine().toLowerCase();
		
		LinkedHashMap<Character,Integer> map=new LinkedHashMap<>();
		
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch==' ') {
				continue;
			}
			if(map.containsKey(ch)) {
				map.put(ch, map.get(ch)+1);
			}else {
				map.put(ch, 1);
			}
		}
		for(char c:map.keySet()) {
			System.out.println(c+" = "+map.get(c));
		}
		
	}

}
