package capgemini;
import java.util.*;


class Person {
    String name;
    int age;
    double salary;

    Person(String n, int a, double s) {
        name = n;
        age = a;
        salary = s;
    }

    public String toString() {
        return name + ":" + age + ":" + salary;
    }
}

public class lambda_comparator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        List<Person> list = new ArrayList<>();

        System.out.print("Enter number of persons: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name, age, salary: ");
            String name = sc.next();
            int age = sc.nextInt();
            double salary = sc.nextDouble();
            list.add(new Person(name, age, salary));
        }

        list.sort(
            Comparator.comparingInt((Person p) -> p.age)
                      .thenComparing((Person p) -> -p.salary)
                      .thenComparing(p -> p.name)
        );

        System.out.println("\nSorted List:");
        for (Person p : list) {
            System.out.println(p);
        }
	}

}
