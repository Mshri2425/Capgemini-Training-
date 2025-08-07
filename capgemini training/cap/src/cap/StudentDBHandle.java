package cap;
import java.sql.*;

public class StudentDBHandle {
    private String name;
    private int age;
    private int id;

    String URL = "jdbc:mysql://localhost:3306/student_db";
    String USER = "root";
    String PASSWORD = "Mshri@2425"; // Change to your MySQL password

    public StudentDBHandle() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setId(int id) { this.id = id; }

    public void insertStudent() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.executeUpdate();
            System.out.println("Inserted successfully!");
        } catch (Exception e) {
            System.out.println("Insert failed. ID might already exist.");
            e.printStackTrace();
        }
    }

    public void updateStudent() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "UPDATE students SET name = ?, age = ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setInt(3, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Updated successfully!");
            else
                System.out.println("No record found with ID: " + id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "DELETE FROM students WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Deleted successfully!");
            else
                System.out.println("No record found with ID: " + id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void retrieveStudents() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "SELECT * FROM students";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n--- Student Records ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                                   ", Name: " + rs.getString("name") +
                                   ", Age: " + rs.getInt("age"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

