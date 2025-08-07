package capgemini;

interface stringoperation{
	void operation(String str);
}



public class lambda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		stringoperation upper=(str) -> System.out.println(str.toUpperCase());
		stringoperation reverse=(str) -> System.out.println(new StringBuilder(str).reverse());
		
		upper.operation("Hello");
		reverse.operation("Hello");

	}

}
