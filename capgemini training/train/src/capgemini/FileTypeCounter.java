package capgemini;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Stream;

public class FileTypeCounter {
    public static void main(String[] args) {
        Path dir = Paths.get("C:\\Users\\Dell\\OneDrive\\Documents\\capgemini training\\train\\src\\capgemini"); // 🔁 Change to your directory path

        Map<String, Integer> fileTypeCount = new HashMap<>();

        try (Stream<Path> stream = Files.list(dir)) {
            stream.filter(Files::isRegularFile) // Only regular files
                  .forEach(path -> {
                      String fileName = path.getFileName().toString();
                      String extension = getExtension(fileName);

                      fileTypeCount.put(extension, fileTypeCount.getOrDefault(extension, 0) + 1);
                  });

            // Display the counts
            System.out.println("File type counts:");
            fileTypeCount.forEach((ext, count) ->
                System.out.println(ext + " : " + count));

        } catch (IOException e) {
            System.out.println("Error reading directory: " + e.getMessage());
        }
    }

    // Helper method to extract file extension
    private static String getExtension(String fileName) {
        int dotIndex = fileName.lastIndexOf(".");
        return (dotIndex == -1) ? "no_extension" : fileName.substring(dotIndex);
    }
}
