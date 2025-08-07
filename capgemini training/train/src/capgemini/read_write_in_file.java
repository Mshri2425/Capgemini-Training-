package capgemini;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class read_write_in_file {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String inputFile = "input.txt";
	        String outputFile = "output.txt";

	        // Step 1: Create the input file and write sample data
	        try (BufferedWriter writer = new BufferedWriter(new FileWriter(inputFile))) {
	            writer.write("Hello, this is a test file.");
	            writer.newLine();
	            writer.write("This content will be copied to another file.");
	            System.out.println("Sample data written to input.txt");
	        } catch (IOException e) {
	            System.out.println("Error writing to input file: " + e.getMessage());
	        }

	        // Step 2: Read from input.txt and copy to output.txt
	        try (
	            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
	            BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))
	        ) {
	            String line;
	            while ((line = reader.readLine()) != null) {
	                writer.write(line);
	                writer.newLine();
	            }
	            System.out.println("Data successfully copied to output.txt");
	        } catch (IOException e) {
	            System.out.println("Error copying data: " + e.getMessage());
	        }
	    }
	}
