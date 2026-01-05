package dao;

import model.Student;
import java.sql.*;
import java.util.ArrayList;

public class StudentDAO {

    // Lấy tất cả sinh viên
    public static ArrayList<Student> getAllStudents() {
        ArrayList<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM student";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Student(
                        rs.getInt("student_id"),
                        rs.getString("full_name"),
                        rs.getString("birth"),
                        rs.getString("gender"),
                        rs.getInt("class_id")
                ));
            }

        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    // Lấy sinh viên theo ID
    public static Student getStudentById(int studentId) {
        Student st = null;
        String sql = "SELECT * FROM student WHERE student_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                st = new Student(
                        rs.getInt("student_id"),
                        rs.getString("full_name"),
                        rs.getString("birth"),
                        rs.getString("gender"),
                        rs.getInt("class_id")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return st;
    }

    // Thêm sinh viên
    public static boolean insertStudent(Student st) {
        String sql = "INSERT INTO student(full_name,birth,gender,class_id) VALUES (?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, st.getFullName());
            ps.setString(2, st.getBirth());
            ps.setString(3, st.getGender());
            ps.setInt(4, st.getClassId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    // Cập nhật sinh viên
    public static boolean updateStudent(Student st) {
        String sql = "UPDATE student SET full_name=?, birth=?, gender=?, class_id=? WHERE student_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, st.getFullName());
            ps.setString(2, st.getBirth());
            ps.setString(3, st.getGender());
            ps.setInt(4, st.getClassId());
            ps.setInt(5, st.getStudentId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    // Xóa sinh viên
    public static boolean deleteStudent(int id) {
        String sql = "DELETE FROM student WHERE student_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) { e.printStackTrace(); return false; }
    }
}
