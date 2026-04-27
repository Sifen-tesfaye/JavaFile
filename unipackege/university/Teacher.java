package university;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Teacher {

    public static void addTeacher(int id, String name, String department) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO teachers(id,name,department) VALUES(?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, id);
            pst.setString(2, name);
            pst.setString(3, department);

            pst.executeUpdate();
            System.out.println("Teacher added successfully to MySQL!");

        } catch (Exception e) {
            System.out.println("Error adding teacher!");
            e.printStackTrace();
        }
    }

    public static void showTeachers() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM teachers";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            System.out.println("\n--- Teacher List (From MySQL) ---");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("---------------------");
            }

        } catch (Exception e) {
            System.out.println("Error showing teachers!");
            e.printStackTrace();
        }
    }
}