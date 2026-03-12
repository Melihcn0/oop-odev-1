package com.comu.oop.dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.comu.oop.model.User;
import com.comu.oop.database.DatabaseConnection;

public class UserDAO {

    public void addUser(User user) throws SQLException {

        String sql = "INSERT INTO users (first_name,last_name,email) VALUES (?,?,?)";

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, user.getFirstName());
        ps.setString(2, user.getLastName());
        ps.setString(3, user.getEmail());
        ps.executeUpdate();

        System.out.println("User added successfully");
    }

    public List<User> getAllUsers() throws SQLException {

        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";

        Connection conn = DatabaseConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        
        while (rs.next()) {
            User u = new User();
            u.setId(rs.getInt("id"));
            u.setFirstName(rs.getString("first_name"));
            u.setLastName(rs.getString("last_name"));
            u.setEmail(rs.getString("email"));
            users.add(u);
        }
        return users;
    }

    public User getUserById(int id) throws SQLException {

        String sql = "SELECT * FROM users WHERE id = ?";

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            User u = new User();
            u.setId(rs.getInt("id"));
            u.setFirstName(rs.getString("first_name"));
            u.setLastName(rs.getString("last_name"));
            u.setEmail(rs.getString("email"));
            return u;
        }
        return null;
    }
    
    public void updateUser(User user) throws SQLException {

        String sql = "UPDATE users SET first_name = ?, last_name = ?, email = ? WHERE id = ?";

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, user.getFirstName());
        ps.setString(2, user.getLastName());
        ps.setString(3, user.getEmail());
        ps.setInt(4, user.getId());
        ps.executeUpdate();

        System.out.println("User updated successfully");            
    }

    public void deleteUserById(int id) throws SQLException {
        String sql = "DELETE FROM users WHERE id = ?";

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, id);
        ps.executeUpdate();

        System.out.println("User deleted successfully");
        
    }

    public void deleteUser(User user) throws SQLException {
        String sql = "DELETE FROM users WHERE id = ?";

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, user.getId());
        ps.executeUpdate();

        System.out.println("User deleted successfully");
        
    }
}

