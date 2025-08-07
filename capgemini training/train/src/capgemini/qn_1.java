package capgemini;

public class qn_1 {

	static void moveHash(String str,int len) {
		String text="";
		String hash="";
		 for (int i = 0; i < len; i++) {
	            char ch = str.charAt(i);  // Get each character
	            if (ch == '#') {
	                hash += "#";   // Add to hash string
	            } else {
	                text += ch;    // Add to text string
	            }
	        }

	        String result = hash + text;  // Combine both parts
	        System.out.println(result); 
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input="Move#Hash#to#Front";
		int len=input.length();
		moveHash(input,len);
	}

}
