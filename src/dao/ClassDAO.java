package dao;

import model.Class;
import java.sql.*;
import java.util.ArrayList;

public class ClassDAO {

    // Lấy tất cả lớp
    public static ArrayList<Class> getAllClass() {
        ArrayList<Class> list = new ArrayList<>();
        String sql = "SELECT * FROM class";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Class(
                        rs.getInt("class_id"),
                        rs.getString("class_name")
                ));
            }

        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    // Lấy tên lớp theo ID
    public static String getClassNameById(int classId) {
        String name = "";
        String sql = "SELECT class_name FROM class WHERE class_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, classId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                name = rs.getString("class_name");
            }
        } catch (Exception e) { e.printStackTrace(); }
        return name;
    }

    // Thêm lớp
    public static boolean insertClass(String className) {
        String sql = "INSERT INTO class(class_name) VALUES (?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, className);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    // Cập nhật lớp
    public static boolean updateClass(int classId, String className) {
        String sql = "UPDATE class SET class_name=? WHERE class_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, className);
            ps.setInt(2, classId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    // Xóa lớp
    public static boolean deleteClass(int classId) {
        String sql = "DELETE FROM class WHERE class_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, classId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }
}
