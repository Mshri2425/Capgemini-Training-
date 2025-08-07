package capgemini;
import java.util.*;

public class max_in_array_using_recursion {
	 public static int findMax(int[] arr, int index, int currentMax) {
	        if (index == arr.length)
	            return currentMax;

	        if (arr[index] > currentMax)
	            currentMax = arr[index];

	        return findMax(arr, index + 1, currentMax);
	    }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = findMax(arr, 0, arr[0]);
        System.out.println("Maximum element in the array is: " + max);
	}

}
