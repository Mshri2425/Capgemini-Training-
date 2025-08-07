package capgemini;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.StringJoiner;

public class custom_Collector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

	        // Custom collector using StringJoiner
	        Collector<Integer, StringJoiner, String> toArrowString = Collector.of(
	                () -> new StringJoiner(" -> "),          // supplier
	                (j, n) -> j.add(n.toString()),           // accumulator
	                (j1, j2) -> j1.merge(j2),                // combiner
	                StringJoiner::toString                   // finisher
	        );

	        String result = numbers.stream().collect(toArrowString);
	        System.out.println(result);
	}

}
