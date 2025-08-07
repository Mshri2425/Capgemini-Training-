package capgemini;
import java.util.*;

public class QN_10_CODING_TEST {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new 	Scanner(System.in);
		System.out.print("enter number of course : ");
		int n=sc.nextInt();
		sc.nextLine();
		
		if(n<=0 || n>20) {
			System.out.println("invalid range");
			return;
		}
		String[] courses=new String[n];
		System.out.println("Enter course names:");
        for (int i = 0; i < n; i++) {
            courses[i] = sc.nextLine();
        }
        
        System.out.println("Enter the course to be searched:");
        String searchCourse = sc.nextLine();
        
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (courses[i].equals(searchCourse)) {
                found = true;
                break;
            }
        }
        
        if (found) {
            System.out.println(searchCourse + " course is available");
        } else {
            System.out.println(searchCourse + " course is not available");
        }
		
		
	}

}
