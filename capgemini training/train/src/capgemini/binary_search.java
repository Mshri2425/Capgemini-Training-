package capgemini;
import java.lang.reflect.Array;
import java.util.*;

public class binary_search {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {10,20,15,8,8,20};
		Arrays.sort(arr);
		for(int i:arr) {
			System.out.println(i+" ");
		}
		int result=Arrays.binarySearch(arr,15);
		System.out.println("result "+result);
	}

}
