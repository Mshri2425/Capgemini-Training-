package capgemini;
import java.util.*;

public class first_char_print_twice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		
		if(!s.isEmpty()) {
			char first=s.charAt(0);
			System.out.print(first+" "+first);
			
		}
	}

}
