package capgemini;
import java.util.*;

public class QN_12_CODING_TEST {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        int T = sc.nextInt(); // number of test cases

	        for (int i = 0; i < T; i++) {
	            int N = sc.nextInt();
	            int count = 0;

	            // Count how many times 5, 25, 125, etc. divide N
	            while (N > 0) {
	                N = N / 5;
	                count = count + N;
	            }

	            System.out.println(count);
	        }
	}

}
