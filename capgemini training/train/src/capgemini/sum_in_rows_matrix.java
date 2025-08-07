package capgemini;
import java.util.*;

public class sum_in_rows_matrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        // Input matrix size
	        System.out.print("Enter number of rows: ");
	        int rows = sc.nextInt();
	        System.out.print("Enter number of columns: ");
	        int cols = sc.nextInt();

	        int[][] matrix = new int[rows][cols];

	        // Input matrix elements
	        System.out.println("Enter elements of the matrix:");
	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                matrix[i][j] = sc.nextInt();
	            }
	        }

	        // Calculate and print sum of each row
	        System.out.println("Sum of each row:");
	        for (int i = 0; i < rows; i++) {
	            int sum = 0;
	            for (int j = 0; j < cols; j++) {
	                sum += matrix[i][j];
	            }
	            System.out.println("Row " + (i + 1) + ": " + sum);
	        }
	}

}
