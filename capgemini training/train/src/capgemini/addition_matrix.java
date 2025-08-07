package capgemini;
import java.util.*;

public class addition_matrix {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Input matrix dimensions
	        System.out.print("Enter number of rows: ");
	        int rows = sc.nextInt();
	        System.out.print("Enter number of columns: ");
	        int cols = sc.nextInt();

	        // Input first matrix
	        int[][] matrix1 = new int[rows][cols];
	        System.out.println("Enter elements of first matrix:");
	        for(int i = 0; i < rows; i++) {
	            for(int j = 0; j < cols; j++) {
	                matrix1[i][j] = sc.nextInt();
	            }
	        }

	        // Input second matrix
	        int[][] matrix2 = new int[rows][cols];
	        System.out.println("Enter elements of second matrix:");
	        for(int i = 0; i < rows; i++) {
	            for(int j = 0; j < cols; j++) {
	                matrix2[i][j] = sc.nextInt();
	            }
	        }

	        // Add the matrices
	        int[][] sum = new int[rows][cols];
	        for(int i = 0; i < rows; i++) {
	            for(int j = 0; j < cols; j++) {
	                sum[i][j] = matrix1[i][j] + matrix2[i][j];
	            }
	        }

	        // Display the result
	        System.out.println("Sum of the two matrices:");
	        for(int i = 0; i < rows; i++) {
	            for(int j = 0; j < cols; j++) {
	                System.out.print(sum[i][j] + " ");
	            }
	            System.out.println();
	        }

	 }

}
