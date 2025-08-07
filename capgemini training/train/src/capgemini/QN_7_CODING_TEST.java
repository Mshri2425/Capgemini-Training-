package capgemini;
import java.util.*;

public class QN_7_CODING_TEST {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number == 0) {
            System.out.println("No Factors");
            return;
        }
        number = Math.abs(number);

        System.out.print("Factors: ");
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                // To print commas between factors
                if (i == number) {          //for last number
                    System.out.print(i);
                } else {
                    System.out.print(i + ", ");
                }
            }
        }
	}

}
