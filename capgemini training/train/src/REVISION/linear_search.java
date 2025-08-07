package REVISION;
import java.util.*;

public class linear_search {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of array: ");
		int n=sc.nextInt();
		int arr[]=new int[n];
		
		System.out.println("array elements are..........");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("enter the element to search........");
		int target=sc.nextInt();
		
		boolean found=false;
		for(int i=0;i<n;i++) {
			if(arr[i]==target) {
				System.out.println("search element "+target+" is found at the position "+i);
				found=true;
			}
		}
		if(!found) {
			System.out.println("not found");
		}
	}

}
