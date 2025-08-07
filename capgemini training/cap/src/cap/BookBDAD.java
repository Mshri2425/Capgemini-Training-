package cap;
import java.util.Scanner;

public class BookBDAD {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentDBHandle handler = new StudentDBHandle();
        int choice;

        do {
            System.out.println("\n--- Student DB Menu ---");
            System.out.println("1. Insert student");
            System.out.println("2. Update student");
            System.out.println("3. Delete student");
            System.out.println("4. View all students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    handler.setId(scanner.nextInt());
                    scanner.nextLine(); // consume newline
                    System.out.print("Enter name: ");
                    handler.setName(scanner.nextLine());
                    System.out.print("Enter age: ");
                    handler.setAge(scanner.nextInt());
                    scanner.nextLine(); // consume newline
                    handler.insertStudent();
                    break;
                    

                case 2:
                    System.out.print("Enter ID to update: ");
                    handler.setId(scanner.nextInt());
                    scanner.nextLine();
                    System.out.print("Enter new name: ");
                    handler.setName(scanner.nextLine());
                    System.out.print("Enter new age: ");
                    handler.setAge(scanner.nextInt());
                    scanner.nextLine();
                    handler.updateStudent();
                    break;

                case 3:
                    System.out.print("Enter ID to delete: ");
                    handler.setId(scanner.nextInt());
                    scanner.nextLine();
                    handler.deleteStudent();
                    break;

                case 4:
                    handler.retrieveStudents();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);

        scanner.close();
    }
}

