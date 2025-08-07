package capgemini;

public class exception {

	static void cal(String[] arr) {
		int sum=0;
		try {
			for(String s:arr) {
				int num=Integer.parseInt(s);
				sum+=num;
			}
			int n=10/0;
			System.out.println("division"+n);
		}
		catch(NumberFormatException nf) {
			System.out.println("enter numbers only : ");
		}
		catch(ArithmeticException a) {
			System.out.println(a.getMessage());
		}
		finally {
			System.out.println("this block must execute : ");
		}
		System.out.println("sum "+sum);
	}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		cal(args);
		
	}

}
