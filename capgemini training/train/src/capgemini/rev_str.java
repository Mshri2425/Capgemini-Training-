package capgemini;

public class rev_str {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="josephs engineering college";
		str=str.toLowerCase();
		
		String[] arr=str.split(" ");
		for(int i=arr.length-1; i>=0; i--) {
			System.out.println(arr[i]);
		}
		System.out.println();
	}

}
