package capgemini;
import java.util.*;

public class sum_of_digits_using_recursion {

	public static int sumDigits(int num) {
        if (num == 0)
            return 0;
        return num % 10 + sumDigits(num / 10);
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int sum = sumDigits(number);
        System.out.println("Sum of digits: " + sum);
	}

}
