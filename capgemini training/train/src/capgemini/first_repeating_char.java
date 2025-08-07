package capgemini;
import java.util.*;

public class first_repeating_char {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        System.out.println("Enter a string:");
	        String str = sc.nextLine();

	        char repeatingChar = ' ';
	        boolean found = false;

	        for (int i = 0; i < str.length(); i++) {
	            char ch = str.charAt(i);

	            for (int j = i + 1; j < str.length(); j++) {
	                if (ch == str.charAt(j)) {
	                    repeatingChar = ch;
	                    found = true;
	                    break; 
	                }
	            }

	            if (found) {
	                break; 
	            }
	        }

	        if (found) {
	            System.out.println("Earliest repeating character: " + repeatingChar);
	        } else {
	            System.out.println("No repeating character found.");
	        }
	        
	}

}
