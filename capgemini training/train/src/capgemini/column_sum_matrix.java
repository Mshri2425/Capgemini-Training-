package capgemini;

import java.util.Scanner;

public class column_sum_matrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] a= {{1,2},{3,4}};
		int[][] b= {{5,6},{7,8}};
		int[][] sum=new int[2][2];
		
        // Calculate and print sum of each row
        System.out.println("Sum of each row:");
        for (int j = 0; j < 2; j++) {
            int colsum = 0;
            for (int i = 0; i < 2; i++) {
            	sum[i][j]=a[i][j] +b[i][j];
                colsum += sum[i][j];
            }
            System.out.println("Column " + (j+ 1) + ": " + colsum);
        }

	}

}
