/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

import quizcraft.BLL.User;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author hp
 */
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
                    User s = new User(rs.getInt("userID"),rs.getString("userName"), rs.getString("userFullName"), rs.getString("userEmail"), rs.getString("userPassword"), rs.getInt("isAdmin"));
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
        try {
            connect();
            String query = " UPDATE users SET userName='" + u.getName()+ "', userEmail='"+u.getEmail()+"', userPassword = '"+u.getPassword()+"', userFullName = '"+u.getFullName()+"', isAdmin = "+u.getIsAdmin()+" WHERE userID=" + u.getId()+ "";
            executeUpdate(query);
            disconnect();
        } catch (SQLException e) {
        }
    }
}
