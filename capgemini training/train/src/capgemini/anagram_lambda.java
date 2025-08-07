package capgemini;
import java.util.*;
import java.util.stream.Collectors;

public class anagram_lambda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 List<String> words = Arrays.asList("listen", "silent", "enlist", "hello", "below", "elbow");

	        // Group words by their sorted character sequence
	        Map<String, List<String>> anagramGroups = words.stream()
	                .collect(Collectors.groupingBy(
	                        w -> w.chars()
	                              .sorted()
	                              .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
	                              .toString()
	                ));

	        // Display results
	        anagramGroups.forEach((key, group) -> System.out.println(group));
	}

}
