package capgemini;
import java.util.*;

public class factorial_recursion {
	    public static int factorial(int n) {
	        if (n == 0 || n == 1)
	            return 1;
	        return n * factorial(n - 1);
	    }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in); 
		System.out.println("enter the number to find factorial : ");
		int num = sc.nextInt();
	    int result = factorial(num);
	    System.out.println("Factorial of " + num + " is: " + result);
	}

}
