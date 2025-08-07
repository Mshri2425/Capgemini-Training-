package REVISION;
import java.util.*;

public class PDF_QN_1_Array_List {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number of elements : ");
		int n=sc.nextInt();

		ArrayList<Integer> list=new ArrayList<>();
		System.out.println("enter "+n+" elements......");
		for(int i=0;i<n;i++) {
			list.add(sc.nextInt());
		}
		
		Set<Integer> set=new HashSet<>(list);         //remove duplicate elements.......
		
		ArrayList<Integer> result=new ArrayList<>(set);
		Collections.sort(result);                           // sort elements.................
		
		System.out.println("the elements in array after removing duplicates and sorting................");
		for(int num: result) {
			System.out.println(num+" ");
		}
	}

}
