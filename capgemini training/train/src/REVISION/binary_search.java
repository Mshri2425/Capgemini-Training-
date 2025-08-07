package REVISION;
import java.util.*;

public class binary_search {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of array ");
		int n=sc.nextInt();
		
		int arr[]=new int[n];
		
		System.out.println("array elements are..........");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		Arrays.sort(arr);
		
		System.out.println("enter the element to search........");
		int target=sc.nextInt();
		
		int low=0;int high=n-1;
		boolean found=false;
		
		while(low<=high) {
			int mid=(high+low)/2;
			if(arr[mid]==target) {
				System.out.println("element is found at index "+mid);
				found=true;
				break;
			}else if(arr[mid]<target){
				low=mid+1;
			}else {
				high=mid-1;
			}
		}
		if(!found) {
			System.out.println("element is not found.....");
		}
	}

}
