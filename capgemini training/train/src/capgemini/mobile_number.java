package capgemini;
import java.util.*;
import java.util.regex.Pattern;


public class mobile_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter mobile number: ");
        String mobile = sc.nextLine();

        // Regular expression to validate mobile number
        String reg = "^[19]\\d{9}$";

        // Pattern matching
        if (Pattern.matches(reg, mobile)) {
            System.out.println("Valid mobile number.");
        } else {
            System.out.println("Invalid mobile number.");
        }
	}

}
