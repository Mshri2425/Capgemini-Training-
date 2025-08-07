package REVISION;
import java.util.*;

public class SCENARIO_QN_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		boolean[] visited=new boolean[n];
		for(int i=0;i<n;i++) {
			if(visited[i]==true) {
				continue;
			}
			int count=1;
			
			for(int j=i+1;j<n;j++) {
				if(arr[i]==arr[j]) {
					count++;
					visited[j]=true;
				}
			}
			System.out.println(arr[i]+" occurs "+count+" times ");

		}
	}

}
