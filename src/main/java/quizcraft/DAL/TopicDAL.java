/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import quizcraft.BLL.Topic;
import quizcraft.BLL.User;

/**
 *
 * @author hp
 */
public class TopicDAL extends ConnectDatabase {

    public TopicDAL() {
        try {
            connect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Topic> readListTopic() {
        String query = "SELECT * FROM topics";
        ResultSet rs = executeQuery(query);
        ArrayList<Topic> list = new ArrayList<>();

        if (rs != null) {
            try {
                while (rs.next()) {
                    Topic s = new Topic(rs.getInt("tpID"), rs.getString("tpTitle"), rs.getInt("tpParent"), rs.getInt("tpStatus"));
                    list.add(s);
                }
            } catch (SQLException ex) {
                Logger.getLogger(UserDAL.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return list;
    }
    
    public void add(Topic u){
        try {
            connect();
            String sql = "INSERT INTO topics (tpID, tpTitle, tpParent, tpStatus) VALUES ("
                    + u.getTpID()+ ", '"
                    + u.getTpTitle()+ "', "
                    + u.getTpParent()+ ", "
                    + u.getTpStatus()+ ")";
            executeUpdate(sql);
            disconnect();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
