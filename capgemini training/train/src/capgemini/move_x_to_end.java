package capgemini;
import java.util.*;

public class move_x_to_end {

	public static String moveX(String str) {
        if (str.length() == 0)
            return "";

        char ch = str.charAt(0);
        String remaining = moveX(str.substring(1)); // Recursive call on remaining string

        if (ch == 'x') {
            return remaining + ch; // put 'x' at the end
        } else {
            return ch + remaining; // keep other characters in front
        }
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        String output = moveX(input);
        System.out.println("Output: " + output);
	}

}
