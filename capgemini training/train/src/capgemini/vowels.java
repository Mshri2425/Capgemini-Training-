package capgemini;

public class vowels {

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
	}

}
