/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

import java.sql.ResultSet;
import quizcraft.BLL.Log;

public class LogDAL extends ConnectDatabase {

    public LogDAL() {
        try {
            connect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public int getID() {
        int maxTestID = 0;
        try {
            connect();
            String sql = "SELECT MAX(logID) FROM logs";
            ResultSet rs = executeQuery(sql);
            if (rs.next()) {
                maxTestID = rs.getInt(1);
            }
            disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return maxTestID + 1;
    }

    public void createLog(Log l) {
        try {
            connect();
            String sql = "INSERT INTO logs(logID, logContent, logUserID, logExCode, logDate) VALUES ('"
                    + l.getLogID() + "', '"
                    + l.getLogContent().replace("'", "''") + "', '"
                    + l.getLogUserID() + "', '"
                    + l.getLogExCode() + "', '"
                    + l.getLogDate() + "')";
            executeUpdate(sql);
            disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
