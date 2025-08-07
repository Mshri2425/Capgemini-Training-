package capgemini;
import java.util.*;

public class QN_11_CODING_TEST {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a month : ");
		int n=sc.nextInt();
		
		
			if(n==12 || n==1 || n==2) {
				System.out.println("Winter Season");
				
			}
			else if(n==3 || n==4 || n==5) {
				System.out.println("Spring Season");
				
			}
			else if(n==6 || n==7 || n==8) {
				System.out.println("Summer Season");
				
			}
			else if(n==9 || n==10 || n==1) {
				System.out.println("Autumn Season");
			}
			else {
				System.out.println("Invalid number..please check!!!!");
			}
		
		
	}

}
