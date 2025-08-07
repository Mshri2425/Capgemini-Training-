package REVISION;
import java.util.*;

public class SCENARIO_QN_4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number ............");
		int n=sc.nextInt();
		sc.nextLine();
		String path=sc.next();
		
		int current=0;
		int valley=0;
		int sealevel=0;
		for(int i=0;i<path.length();i++) {
			char c=path.charAt(i);
			if(c=='U'||c=='u') {
				current++;
				if(current==sealevel) {
					valley++;
				}
			}else {
				current--;
			}
		}
		System.out.println("the valley is...."+valley);
	}

}
