package capgemini;

public class highest_occurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="josephs engineering college";

        int maxCount = 0;
        char maxChar = ' ';

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            int count = 0;

            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(j) == c) {
                    count++;
                }
            }

            if (count > maxCount) {
                maxCount = count;
                maxChar = c;
            }
        }

        System.out.println("Highest occurring character: " + maxChar);
        System.out.println("Occurrence: " + maxCount);

	}

}
