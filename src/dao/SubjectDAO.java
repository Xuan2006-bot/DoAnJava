package dao;

import model.Subject;
import java.sql.*;
import java.util.ArrayList;

public class SubjectDAO {

    // Lấy tất cả môn học
    public static ArrayList<Subject> getAllSubjects() {
        ArrayList<Subject> list = new ArrayList<>();
        String sql = "SELECT * FROM subject";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Subject(
                        rs.getInt("subject_id"),
                        rs.getString("subject_name")
                ));
            }

        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    // Lấy môn học theo ID
    public static Subject getSubjectById(int subjectId) {
        Subject s = null;
        String sql = "SELECT * FROM subject WHERE subject_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, subjectId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                s = new Subject(
                        rs.getInt("subject_id"),
                        rs.getString("subject_name")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return s;
    }

    // Thêm môn học
    public static boolean insertSubject(String subjectName) {
        String sql = "INSERT INTO subject(subject_name) VALUES (?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, subjectName);
            return ps.executeUpdate() > 0;

        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    // Cập nhật môn học
    public static boolean updateSubject(int subjectId, String subjectName) {
        String sql = "UPDATE subject SET subject_name=? WHERE subject_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, subjectName);
            ps.setInt(2, subjectId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    // Xóa môn học
    public static boolean deleteSubject(int subjectId) {
        String sql = "DELETE FROM subject WHERE subject_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, subjectId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) { e.printStackTrace(); return false; }
    }
}
