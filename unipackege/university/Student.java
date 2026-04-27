package university;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Student {

    public static void addStudent(int id, String name, String department, String section, int year) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO students(id,name,department,section,year) VALUES(?,?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, id);
            pst.setString(2, name);
            pst.setString(3, department);
            pst.setString(4, section);
            pst.setInt(5, year);

            pst.executeUpdate();
            System.out.println("Student added successfully to MySQL!");

        } catch (Exception e) {
            System.out.println("Error adding student!");
            e.printStackTrace();
        }
    }

    public static void showStudents() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM students";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            System.out.println("\n--- Student List (From MySQL) ---");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Section: " + rs.getString("section"));
                System.out.println("Year: " + rs.getInt("year"));
                System.out.println("---------------------");
            }

        } catch (Exception e) {
            System.out.println("Error showing students!");
            e.printStackTrace();
        }
    }
}