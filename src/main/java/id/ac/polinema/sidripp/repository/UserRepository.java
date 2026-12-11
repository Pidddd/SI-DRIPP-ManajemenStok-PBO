package id.ac.polinema.sidripp.repository;

import id.ac.polinema.sidripp.PasswordHasher;
import id.ac.polinema.sidripp.config.DatabaseConnection;
import id.ac.polinema.sidripp.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRepository {

    public User findByUsername(String username) throws SQLException {
        String sql = "select id_user, username, password_hash, nama_lengkap from users where username = ?";
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("id_user"),
                            rs.getString("username"),
                            rs.getString("password_hash"),
                            rs.getString("nama_lengkap")
                    );
                }
            }
        }
        return null;
    }
    
    public User authenticate(String username, String plainPassword) throws SQLException{
        User user = findByUsername(username);
        if(user != null && user.getPasswordHash().equals(PasswordHasher.hash(plainPassword))){
            return user;
        }
        return null;
    }
}
