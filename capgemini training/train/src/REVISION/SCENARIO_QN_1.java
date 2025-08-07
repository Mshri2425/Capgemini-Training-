package REVISION;
import java.util.*;

public class SCENARIO_QN_1 {
	
	static int luggage(int[] weights,int t) {
		int total=0;
		for(int weight:weights) {
			if(weight>t) {
				total+=2;
			}else {
				total+=1;
			}
		}
		return total;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("enter number of luggages....");
		int n=sc.nextInt();
		int[] weights=new int[n];
		System.out.print("enter the luggages weights for "+ n +" elements......");
		for(int i=0;i<n;i++) {
			weights[i]=sc.nextInt();
		}
		int t=sc.nextInt();
		int result=luggage(weights,t);
		System.out.print("result is : "+result);
	}

}
