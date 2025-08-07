package capgemini;

import java.io.IOException;
import java.nio.file.*;
import java.util.stream.Stream;

public class ListFilesExample {
    public static void main(String[] args) {
        // Specify the directory path
        Path dir = Paths.get(""
        		+ ""); // Change this to your actual directory

        try (Stream<Path> stream = Files.list(dir)) {
            stream
                .filter(Files::isRegularFile) // Filter only files, not directories
                .forEach(path -> System.out.println(path.getFileName())); // Print file names
        } catch (IOException e) {
            System.out.println("Error reading directory: " + e.getMessage());
        }
    }
}

