package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountDAO {

    public static boolean checkLogin(String username, String password) {
        String sql = "SELECT * FROM taikhoan WHERE username = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();  // Nếu có bản ghi → login đúng

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
