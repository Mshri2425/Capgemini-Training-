package capgemini;
import java.util.*;
import java.util.stream.Collectors;

class Employee {
    String name;
    int birthYear;
    double salary;

    Employee(String n, int y, double s) {
        name = n;
        birthYear = y;
        salary = s;
    }
}

public class FilterTransformEmployees {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> employees = Arrays.asList(
                new Employee("Alice", 1995, 60000),
                new Employee("Bob", 1985, 70000),
                new Employee("Charlie", 1992, 45000),
                new Employee("David", 1993, 80000)
        );

        // Filter and transform using streams
        List<String> result = employees.stream()
                .filter(e -> e.salary > 50000 && e.birthYear > 1990) // filter condition
                .map(e -> e.name.toUpperCase())                      // transform to uppercase names
                .collect(Collectors.toList());                       // collect result

        System.out.println(result);
	}

}
