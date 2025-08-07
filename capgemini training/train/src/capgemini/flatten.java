package capgemini;
import java.util.*;
import java.util.stream.Collectors;

public class flatten {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 List<List<Integer>> nested = Arrays.asList(
	                Arrays.asList(1, 2, 3),
	                Arrays.asList(3, 4, 5),
	                Arrays.asList(5, 6, 7)
	        );

	        List<Integer> flatSortedList = nested.stream()
	                .flatMap(List::stream)      
	                .distinct()                 
	                .sorted()                   
	                .collect(Collectors.toList());

	        System.out.println(flatSortedList);
	}

}
