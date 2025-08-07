package capgemini;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class extract_words_from_sentences {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String sentence = "Hello, this is a test sentence with 5 words!";

        // Define the regex pattern to match words
        Pattern pattern = Pattern.compile("\\b\\w+\\b");
        
        // Create a matcher object
        Matcher matcher = pattern.matcher(sentence);
        
        // List to store extracted words
        ArrayList<String> words = new ArrayList<>();
        
        // Find and collect words
        while (matcher.find()) {
            words.add(matcher.group());
        }

        // Output the result
        System.out.println("Extracted words: " + words);
	}

}
