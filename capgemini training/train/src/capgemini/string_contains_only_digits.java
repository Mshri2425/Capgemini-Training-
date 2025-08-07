package capgemini;

public class string_contains_only_digits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "123456";
        
        boolean isOnlyDigits = str.matches("\\d+");
        
        System.out.println("Contains only digits? " + isOnlyDigits);
	}

}
