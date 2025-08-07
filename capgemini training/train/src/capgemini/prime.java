package capgemini;
import java.io.*;
import java.util.*;

public class prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		boolean isPrimr=true;
		if(n==0 || n==1) {
			isPrimr=false;
		}
		else {
			for(int i=2;i<=n/2;i++) {
				if(n%i != 0) {
					isPrimr=true;

				}
			}
		}
		if(isPrimr)
			System.out.println("prime");
		else
			System.out.println("not prime");

	}

}
