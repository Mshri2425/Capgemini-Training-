package capgemini;

public class BinarySearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {2, 4, 7, 10, 15, 20, 25};
        int key = 10;
        int result = binarySearch(arr, key);

        if (result == -1)
            System.out.println("Element not found.");
        else
            System.out.println("Element found at index: " + result);
	}
	
	 public static int binarySearch(int[] arr, int key) {
	        int low = 0, high = arr.length - 1;

	        while (low <= high) {
	            int mid = (low + high) / 2;

	            if (arr[mid] == key)
	                return mid;
	            else if (arr[mid] < key)
	                low = mid + 1;
	            else
	                high = mid - 1;
	        }

	        return -1;
	    }

}
