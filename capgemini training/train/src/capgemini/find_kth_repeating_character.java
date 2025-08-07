package capgemini;
import java.util.*;

public class find_kth_repeating_character {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);

        // Step 1: Get the input string
        System.out.print("Enter a string: ");
        String str = s.next(); // Read and clean input

        // Step 2: Ask for the value of k
        System.out.print("Enter the value of k (1 for 1st repeating, 2 for 2nd, etc.): ");
        int k = s.nextInt();

        int len = str.length();
        char repeatChar = ' ';
        boolean found = false;
        String checked = ""; // To keep track of already checked characters
        int count = 0;       // To count how many repeating characters we've found

        for (int i = 0; i < len; i++) {
            char ch = str.charAt(i);

            // Skip already checked characters
            if (checked.indexOf(ch) != -1) {
                continue;
            }

            for (int j = i + 1; j < len; j++) {
                if (ch == str.charAt(j)) {
                    count++; // found another repeating character
                    checked = checked + ch; // mark it as checked
                    if (count == k) {
                        repeatChar = ch;
                        found = true;
                    }
                    break; // break inner loop after finding a repeat
                }
            }

            if (found) {
                break; // break outer loop when k-th repeating character is found
            }
        }

        if (found) {
            System.out.println(k + "-th repeating character: " + repeatChar);
        } else {
            System.out.println("Less than " + k + " repeating characters found.");
        }


	}

}
