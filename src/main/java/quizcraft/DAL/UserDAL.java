/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

import java.sql.PreparedStatement;
import quizcraft.BLL.User;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UserDAL extends ConnectDatabase {
    
    public UserDAL() {
        try {
            connect();
        } catch (SQLException ex) {
            Logger.getLogger(UserDAL.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
     public ArrayList<User> readUsers(){
        String query = "SELECT * FROM users";
        ResultSet rs = executeQuery(query);
        ArrayList<User> list = new ArrayList<>();

        if (rs != null) {
            try {
                while (rs.next()) {
                    User s = new User(rs.getInt("userID"),
                            rs.getString("userName"), 
                            rs.getString("userFullName"), 
                            rs.getString("userEmail"), 
                            rs.getString("userPassword"), 
                            rs.getInt("isAdmin"));
                    list.add(s);
                }
            } catch (SQLException ex) {
                Logger.getLogger(UserDAL.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return list;
    }
     
    public void add(User u){
        try {
            connect();
            String sql = "INSERT INTO users (userName, userEmail, userPassword, userFullName, isAdmin) VALUES ('"
                    + u.getName()+ "', '"
                    + u.getEmail()+ "', '"
                    + u.getPassword()+ "', '"
                    + u.getFullName()+ "', "
                    + u.getIsAdmin()+ ")";
            executeUpdate(sql);
            disconnect();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void update(User u) {
    String query = "UPDATE users SET userName = ?, userEmail = ?, userPassword = ?, userFullName = ?, isAdmin = ? WHERE userID = ?";
    try {
        connect(); 
        PreparedStatement stmt = getConnection().prepareStatement(query);
        stmt.setString(1, u.getName());
        stmt.setString(2, u.getEmail());
        stmt.setString(3, u.getPassword());
        stmt.setString(4, u.getFullName());
        stmt.setInt(5, u.getIsAdmin());
        stmt.setInt(6, u.getId());

        int rowsUpdated = stmt.executeUpdate();
        if (rowsUpdated > 0) {
            System.out.println("Cập nhật thành công!");
        } else {
            System.out.println("Không tìm thấy user để cập nhật.");
        }
        
        stmt.close();
        disconnect();
    } catch (SQLException e) {
        e.printStackTrace(); // Log lỗi chi tiết
    }
}

}
