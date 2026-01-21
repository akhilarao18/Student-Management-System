import java.sql.Connection;
import java.sql.PreparedStatement;

public class StudentDAO {

    public void addStudent(Student s) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO students VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, s.id);
            ps.setString(2, s.name);
            ps.setString(3, s.department);
            ps.setInt(4, s.marks);

            ps.executeUpdate();
            System.out.println("Student added successfully!");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
    

