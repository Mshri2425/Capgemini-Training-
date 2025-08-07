package capgemini;

public class length_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="josephs engineering college";
		int cnt=0;
		char[] chrarr=str.toCharArray();
		for(char c:chrarr) {
			cnt++;
		}
		System.out.println("length of a string is "+cnt);
	}

}
