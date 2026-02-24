importjava.sql.*;
import java.util.

public class Main {
    static class repository {
        try {
            conn = DriveManager.getConnection("jdbc:sqlite:students.db);
            string sql ="CREATE TABLE IF NOT EXIST students ("+ "id INTERGER PRIMARY KEY AUTOINCREMENT"+ "name TEXT NOT NULL)";
            conn.createStatement().execute(sq;);
            } CATCH (SQLException e) {
                w.printStackTrace();
        
        public List <Student>
        getAllStudents() {
            
            List<Student> list = new ArrayList<>();
            try {
                String Sql = "SELECT + FROM students";
                ResultSet rs= conn.createStatement().executeQuery(sql);
                while (rs.next()) {
                    Student student = new Student.Builder()
                    .withid(rs.getint("id"))
                    .withName(rs.getString("name"))
                    .build();
                    list.add(student);


                } catch (SQLException e) {
                    e.printStackTrace();

                    return list;
                }
            }
        }
            }
    }
}
