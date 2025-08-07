package capgemini;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

public class ConcurrentWordCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> sentences = Arrays.asList(
                "hello world",
                "hello",
                "world of concurrency",
                "concurrency in java"
        );

        ConcurrentHashMap<String, Integer> wordCount = new ConcurrentHashMap<>();

        // Process sentences in parallel
        sentences.parallelStream()
                .flatMap(s -> Arrays.stream(s.split("\\s+")))   // split into words
                .forEach(word -> 
                        wordCount.merge(word, 1, Integer::sum)  // atomic update
                );

        // Display word frequencies
        wordCount.forEach((word, count) -> System.out.println(word + " -> " + count));
	}

}
