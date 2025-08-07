package capgemini;
import java.util.*;

public class QN_4_coding_TEST {

	static int eqnsolver(int a,int b,int c) {
		int result=(a*a*a)+(3*a*a*b)+(3*a*b*b)+(b*b*b);
		return result;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value of a : ");
		int a=sc.nextInt();
		System.out.println("enter the value of b : ");
		int b=sc.nextInt();
		System.out.println("enter the value of c : ");
		int c=sc.nextInt();
		
		int result=eqnsolver(a,b,c);
		System.out.println("result of the given equation is : "+result);
	}

}
