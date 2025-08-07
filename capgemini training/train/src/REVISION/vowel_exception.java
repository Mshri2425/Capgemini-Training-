package REVISION;
import java.util.*;

class novowelException extends Exception{
	public novowelException(String message) {
		super(message);
	}
}

public class vowel_exception {	
	public static void checkvowel(String input) throws novowelException{
		input=input.toLowerCase();
		if(!(input.contains("a")||input.contains("e")||input.contains("i")||input.contains("o")||input.contains("u"))) {
			throw new novowelException("the string noo contains vowel......");
		}else {
			System.out.println("the string has vowels..........");
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string...............");
		String str=sc.next();
		
		try {
			checkvowel(str);
		}catch(novowelException e) {
			System.out.println("exception : "+e.getMessage());
		}
	}

}
