package capgemini;
import java.util.*;

public class length_of_str_recursion {
	 public static int findLength(String str) {
	        if (str.equals("")) {
	            return 0;
	        }
	        // Remove first character and call function on remaining
	        return 1 + findLength(str.substring(1));
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        
        int length = findLength(input);
        System.out.println("Length of the string is: " + length);
	}

}

