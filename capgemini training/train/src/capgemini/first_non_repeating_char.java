package capgemini;

public class first_non_repeating_char {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="josephs engineering college";
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			boolean isRepeated=false;
			
			for(int j=0;j<str.length();j++) {
				if(i != j && c == str.charAt(j)) {
					isRepeated=true;
					break;
				}
			}
			if(!isRepeated) {
				System.out.println("1st non repeated character is : "+c);
				return;
			}
		}
		System.out.println("no non-repeated character");
	}

}
