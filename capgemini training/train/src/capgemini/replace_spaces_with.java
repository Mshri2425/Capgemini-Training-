package capgemini;

public class replace_spaces_with {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="josephs engineering college";
		String n=str.replaceAll(" ", "_");
		System.out.print("original string : "+str);
		System.out.println("");
		System.out.print("after : "+n);
	}

}
