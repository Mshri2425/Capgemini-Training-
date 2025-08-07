package capgemini;
import java.util.*;

public class count_consonents_recursion {

	public static int countConsonants(String str, int index) {
        if (index == str.length()) {
            return 0; // base case
        }

        char ch = str.charAt(index);

        // Convert to lowercase to handle capital letters
        ch = Character.toLowerCase(ch);

        // Check if it's a consonant (alphabet but not a vowel)
        if (ch >= 'a' && ch <= 'z' && 
            ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u') {
            return 1 + countConsonants(str, index + 1); // count and move forward
        } else {
            return countConsonants(str, index + 1); // just move forward
        }
    }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        int result = countConsonants(input, 0);
        System.out.println("Number of consonants: " + result);
	}

}
