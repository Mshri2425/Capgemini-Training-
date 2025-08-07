package REVISION;
import java.util.*;

public class SCENARIO_QN_3 {

	public static void pythog(int limit) {
		int m=2;
		
		while(true) {
			for(int n=1;n<m;n++) {
				int a=m*m-n*n;
				int b=2*m*n;
				int c=m*m+n*n;
				
				if(c>limit) {
					break;
				}
				if(a<=limit && b<=limit && c<=limit) {
					System.out.println(a+" "+b+" "+c);
				}
			}
			m++;
			if(m*m >limit) {
				break;
			}
		}
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int limit=sc.nextInt();
		pythog(limit);
	}

}
