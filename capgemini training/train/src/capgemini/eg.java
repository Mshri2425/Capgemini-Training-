package capgemini;
import java.util.*;
import java.io.*;

public class eg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("enter size of array : ");
		int size=sc.nextInt();
		int[] arr=new int[size];
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		//display array elements
		for(int i=0;i<size;i++) {
			System.out.print(arr[i]+" ");
		}
		//find max and min in array
		int max=arr[0];
		int min=arr[0];
		int sum=arr[0];
		for(int i=1;i<size;i++) {
			//to find maximum
			if(arr[i]>max) {
				max=arr[i];
			}
			//to find minimum
			if(arr[i]<min) {
				min=arr[i];
			}
			sum+=arr[i];          //to calculate sum
		}
		double avg=(double)sum/size;
		System.out.println("maximum element in array is : "+max);
		System.out.println("minimum element in array is : "+min);
		System.out.println("sum of array is : "+sum);
		System.out.println("average of array is : "+avg);
		System.out.println("reverse of array is : ");
		
		//to reverse the array elements
		for(int i=size-1;i>=0;i--) {
			System.out.print(arr[i]+" ");
		}
		
	}

}
