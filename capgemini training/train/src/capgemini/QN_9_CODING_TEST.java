package capgemini;
import java.util.*;

public class QN_9_CODING_TEST {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        // Read number of items
        int n = Integer.parseInt(sc.nextLine());

        String[] names = new String[n];
        int[] discounts = new int[n];

        // Read each item detail
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine(); // input like "mobile,10000,20"
            String[] parts = line.split(",");

            String name = parts[0];
            int price = Integer.parseInt(parts[1]);
            int percent = Integer.parseInt(parts[2]);

            int discount = (price * percent) / 100;

            names[i] = name;
            discounts[i] = discount;
        }

        // Find minimum discount value
        int minDiscount = discounts[0];
        for (int i = 1; i < n; i++) {
            if (discounts[i] < minDiscount) {
                minDiscount = discounts[i];
            }
        }

        // Print item(s) with the minimum discount
        for (int i = 0; i < n; i++) {
            if (discounts[i] == minDiscount) {
                System.out.println(names[i]);
            }
        }
	}
}
