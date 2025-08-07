package capgemini;

public class ove_whitespace {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="josephs engineering college";
		String nowhitespace=str.replaceAll("\\s", "");
		System.out.print("original string : "+str);
		System.out.println("");
		System.out.print("after removing white spaces : "+nowhitespace);
				
	}

}
