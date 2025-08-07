package capgemini;

public class rev_character_in_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="josephs engineering college";
		str=str.toLowerCase();
		
		String rev="";
		for(int i=0;i<str.length();i++) {
			rev=str.charAt(i)+rev;
		}
		System.out.println(rev);	
		System.out.println("--------------------------------");
		
		
		//another reverse character in a string program
		String rever="";
		for(int i=str.length()-1; i>=0; i--) {
			rever=rever+str.charAt(i);
		}
		System.out.println(rever);
		System.out.println("--------------------------------");

	}

}
