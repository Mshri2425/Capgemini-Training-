package capgemini;
import java.util.*;

public class first_upper_case_in_str_recursion {
	 public static char findUppercase(String str, int index) {
	        if (index >= str.length()) {
	            return ' '; // base case: no uppercase found
	        }

	        char ch = str.charAt(index);
	        if (Character.isUpperCase(ch)) {
	            return ch; // found uppercase
	        }

	        return findUppercase(str, index + 1); // check next character
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        char result = findUppercase(input, 0);

        if (result != ' ') {
            System.out.println("First uppercase letter is: " + result);
        } else {
            System.out.println("No uppercase letter found.");
        }
	}

}
