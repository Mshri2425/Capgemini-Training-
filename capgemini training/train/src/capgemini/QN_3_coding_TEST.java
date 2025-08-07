package capgemini;

public class QN_3_coding_TEST {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1, 2, 3, 3, 4, 1, 4, 5, 1, 2};
		int n=arr.length;
		
		boolean[] visited=new boolean[n];
		for (int i=0;i<n;i++) {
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
			
			System.out.println(arr[i]+" occurs "+ count + " times");
		}
	}
	

}
