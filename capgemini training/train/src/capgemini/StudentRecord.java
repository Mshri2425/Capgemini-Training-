package capgemini;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class StudentRecord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String fileName = "students.txt";
        Scanner scanner = new Scanner(System.in);

        // Step 1: Write 5 student records
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Enter details for Student " + i + ":");

                System.out.print("Name: ");
                String name = scanner.nextLine();

                System.out.print("Email: ");
                String email = scanner.nextLine();

                System.out.print("Course: ");
                String course = scanner.nextLine();

                System.out.print("Marks (out of 100): ");
                int marks = Integer.parseInt(scanner.nextLine());

                // Write record to file
                writer.write(i + "," + name + "," + email + "," + course + "," + marks);
                writer.newLine();
            }
            System.out.println("All student records written to " + fileName);
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        // Step 2: Read and display students with marks > 80
        System.out.println("\nStudents with marks > 80:");
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                int marks = Integer.parseInt(data[4]);
                if (marks > 80) {
                    System.out.println("S.No: " + data[0] + ", Name: " + data[1] + ", Email: " + data[2] +
                                       ", Course: " + data[3] + ", Marks: " + data[4]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
	}

}
