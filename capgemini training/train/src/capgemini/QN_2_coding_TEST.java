package capgemini;

public class QN_2_coding_TEST {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String input = "aabbbbeeeeffggg";
        compress(input);
	}
	static void compress(String str) {
		int len = str.length();
        String result = "";  // To store final result
        int count = 1;       // Start with count = 1

        for (int i = 0; i < len -1; i++) {
            // If current char == next char, increase count
            if (str.charAt(i) == str.charAt(i + 1)) {
                count++;
            } else {
                // Add character to result
                result += str.charAt(i);
                // If count > 1, add count
                if (count > 1) {
                    result += count;
                }
                count = 1; // Reset count
            }
        }

        // For the last character or group
        result += str.charAt(len - 1);
        if (count > 1) {
            result += count;
        }

        // Print the compressed result
        System.out.println(result);
    }
}
