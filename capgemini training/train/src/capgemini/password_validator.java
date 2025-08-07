package capgemini;

public class password_validator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String password="cAb@123";
		String regex = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{6,}$";

        boolean isValid = password.matches(regex);

        if (isValid) {
            System.out.println("Password is valid.");
        } else {
            System.out.println("Password is invalid.");
        }
	}

}
