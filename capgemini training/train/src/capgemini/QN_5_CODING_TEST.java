package capgemini;
import java.util.*;

public class QN_5_CODING_TEST {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number of dealerships: ");
        int n = sc.nextInt();
        
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter number of cars and bikes for dealership " + i + ": ");
            int cars = sc.nextInt();
            int bikes = sc.nextInt();
            
            int totalTyres = (cars * 4) + (bikes * 2);
        
            System.out.println(totalTyres);
        }
	}

}
