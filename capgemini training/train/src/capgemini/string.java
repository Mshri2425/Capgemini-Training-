package capgemini;

public class string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="josephs engineering college";
		str=str.toLowerCase();
		int count=0;
		for(char c:str.toCharArray()) {
			if("aeiou".indexOf(c)!=-1)
				count++;
		}
		System.out.println("vowel count "+count);
		
		System.out.println("--------------------------------");

		//reverse string but not character
		String[] arr=str.split(" ");
		for(int i=arr.length-1; i>=0; i--) {
			System.out.print(arr[i]);
		}
		System.out.println();
		System.out.println("--------------------------------");


		//reverse character in string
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
		
		int cnt=0;
		char[] chr=str.toCharArray();
		for(char c:chr) {
			count++;
		}
		System.out.println("length of a string is "+count);

	}
}


