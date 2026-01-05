package dao;

import model.Score;
import java.sql.*;
import java.util.ArrayList;

public class ScoreDAO {

    // Lấy tất cả điểm
    public static ArrayList<Score> getAllScores() {
        ArrayList<Score> list = new ArrayList<>();
        String sql = "SELECT * FROM score";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Score(
                        rs.getInt("score_id"),
                        rs.getInt("student_id"),
                        rs.getInt("subject_id"),
                        rs.getFloat("score")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Thêm điểm mới
    public static boolean insertScore(int studentId, int subjectId, float score) {
        String sql = "INSERT INTO score(student_id, subject_id, score) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, subjectId);
            ps.setFloat(3, score);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Cập nhật điểm
    public static boolean updateScore(int scoreId, int studentId, int subjectId, float score) {
        String sql = "UPDATE score SET student_id=?, subject_id=?, score=? WHERE score_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, subjectId);
            ps.setFloat(3, score);
            ps.setInt(4, scoreId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Xóa điểm
    public static boolean deleteScore(int scoreId) {
        String sql = "DELETE FROM score WHERE score_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, scoreId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Tìm kiếm điểm theo lớp và môn (subjectId = null = tất cả môn)
    public static ArrayList<Score> searchScores(Integer classId, Integer subjectId) {
        ArrayList<Score> list = new ArrayList<>();
        String sql = "SELECT s.* FROM score s " +
                "JOIN student st ON s.student_id = st.student_id " +
                "WHERE 1=1";

        if (classId != null) sql += " AND st.class_id=?";
        if (subjectId != null) sql += " AND s.subject_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            int index = 1;
            if (classId != null) ps.setInt(index++, classId);
            if (subjectId != null) ps.setInt(index++, subjectId);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Score(
                        rs.getInt("score_id"),
                        rs.getInt("student_id"),
                        rs.getInt("subject_id"),
                        rs.getFloat("score")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
