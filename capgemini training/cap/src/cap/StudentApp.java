package cap;
import java.util.Scanner;

public class StudentApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDB db = new StudentDB();
        int choice;

        do {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. Insert Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Rename Column");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    db.setId(sc.nextLine());
                    System.out.print("Enter Name: ");
                    db.setName(sc.nextLine());
                    System.out.print("Enter Age: ");
                    db.setAge(sc.nextInt());
                    sc.nextLine();
                    System.out.print("Enter Department: ");
                    db.setDept(sc.nextLine());
                    System.out.print("Enter Place: ");
                    db.setPlace(sc.nextLine());
                    db.insertStudent();
                    break;

                case 2:
                    System.out.print("Enter SNO to update: ");
                    db.setSno(sc.nextInt());
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    db.setName(sc.nextLine());
                    System.out.print("Enter New Age: ");
                    db.setAge(sc.nextInt());
                    sc.nextLine();
                    System.out.print("Enter New Department: ");
                    db.setDept(sc.nextLine());
                    System.out.print("Enter New Place: ");
                    db.setPlace(sc.nextLine());
                    db.updateStudent();
                    break;

                case 3:
                    System.out.print("Enter SNO to delete: ");
                    db.setSno(sc.nextInt());
                    sc.nextLine();
                    db.deleteStudent();
                    break;

                case 4:
                    System.out.print("Enter old column name: ");
                    String oldCol = sc.nextLine();
                    System.out.print("Enter new column name: ");
                    String newCol = sc.nextLine();
                    db.renameColumn(oldCol, newCol);
                    break;

                case 5:
                    db.displayStudents();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 6);

        sc.close();
    }
}

