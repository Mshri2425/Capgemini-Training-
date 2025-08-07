package capgemini;
import java.util.*;
import java.util.stream.Collectors;

class Transaction {
    String id, type;
    double amount;

    Transaction(String id, String type, double amount) {
        this.id = id;
        this.type = type;
        this.amount = amount;
    }

    public String toString() {
        return id + ":" + type + ":" + amount;
    }
}

public class lambda_streams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        List<Transaction> transactions = new ArrayList<>();

        System.out.print("Enter number of transactions: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter id, type, amount: ");
            String id = sc.next();
            String type = sc.next();
            double amount = sc.nextDouble();
            transactions.add(new Transaction(id, type, amount));
        }

        Map<String, Double> totalByType = transactions.stream()
                .collect(Collectors.groupingBy(
                        t -> t.type,
                        Collectors.summingDouble(t -> t.amount)
                ));

        System.out.println("\nTotal Amount by Type:");
        totalByType.forEach((type, total) -> 
                System.out.println(type + " -> " + total));
	}

}
