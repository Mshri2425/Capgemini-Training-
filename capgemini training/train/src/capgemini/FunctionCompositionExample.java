package capgemini;
import java.util.function.Function;


public class FunctionCompositionExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input = "lambda";

        // f1: convert to uppercase
        Function<String, String> f1 = s -> s.toUpperCase();

        // f2: reverse the string
        Function<String, String> f2 = s -> new StringBuilder(s).reverse().toString();

        // f3: append the length of the original string
        Function<String, String> f3 = s -> s + " (" + input.length() + ")";

        // Compose the functions
        Function<String, String> composed = f1.andThen(f2).andThen(f3);

        // Apply to input
        System.out.println(composed.apply(input));
	}

}
