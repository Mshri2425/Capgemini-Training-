package cap;
import java.sql.*;

public class StudentDB {
    private String id, name, dept, place;
    private int age, sno;

    private final String URL = "jdbc:mysql://localhost:3306/school";
    private final String USER = "root";
    private final String PASSWORD = "Mshri@2425"; // change to your password

    public StudentDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setDept(String dept) { this.dept = dept; }
    public void setPlace(String place) { this.place = place; }
    public void setSno(int sno) { this.sno = sno; }

    public void insertStudent() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "INSERT INTO student (id, name, age, dept, place) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, dept);
            ps.setString(5, place);
            ps.executeUpdate();
            System.out.println("Student inserted successfully!");
        } catch (Exception e) {
            System.out.println("Insert failed.");
            e.printStackTrace();
        }
    }

    public void updateStudent() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "UPDATE student SET name=?, age=?, dept=?, place=? WHERE sno=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, dept);
            ps.setString(4, place);
            ps.setInt(5, sno);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Student updated successfully!");
            else
                System.out.println("No record found for SNO: " + sno);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "DELETE FROM student WHERE sno=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, sno);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Student deleted successfully!");
            else
                System.out.println("No record found with SNO: " + sno);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void renameColumn(String oldCol, String newCol) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = con.createStatement()) {

            String sql = "ALTER TABLE student CHANGE " + oldCol + " " + newCol + " VARCHAR(50)";
            stmt.executeUpdate(sql);
            System.out.println("Column renamed successfully.");
        } catch (SQLException e) {
            System.out.println("Error renaming column: " + e.getMessage());
        }
    }

    public void displayStudents() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM student")) {

            System.out.println("\n--- Student Records ---");
            System.out.printf("%-5s %-10s %-15s %-5s %-10s %-10s%n", "SNO", "ID", "Name", "Age", "Dept", "Place");
            while (rs.next()) {
                System.out.printf("%-5d %-10s %-15s %-5d %-10s %-10s%n",
                        rs.getInt("sno"),
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("dept"),
                        rs.getString("place"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

