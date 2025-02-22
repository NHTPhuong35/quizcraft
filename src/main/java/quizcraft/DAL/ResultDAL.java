/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

import quizcraft.BLL.Result;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ResultDAL extends ConnectDatabase {

    public ResultDAL() {
        try {
            connect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Result> readListResult() {
        String query = "SELECT * FROM result";
        ResultSet rs = executeQuery(query);
        ArrayList<Result> list = new ArrayList<>();

        if (rs != null) {
            try {
                while (rs.next()) {

                    Result s = new Result(
                            rs.getInt("rs_num"),
                            rs.getInt("userID"),
                            rs.getString("exCode"),
                            rs.getString("rs_anwsers"),
                            rs.getInt("rs_mark"),
                            new Date(rs.getTimestamp("rs_Date").getTime()) // Chuyển timestamp thành Date
                    );
                    list.add(s);
                }
            } catch (SQLException ex) {
                Logger.getLogger(UserDAL.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return list;
    }

    public void createResult(Result result) {
        try {
            connect();
            String sql = "INSERT INTO result(rs_num, userID, exCode, rs_anwsers, rs_mark, rs_date) VALUES ('"
                    + result.getRs_num() + "', '"
                    + result.getUserID() + "', '"
                    + result.getExCode() + "', '"
                    + result.getRs_anwsers() + "')"
                    + result.getRs_mark() + "')"
                    + result.getRs_date() + "')";
            executeUpdate(sql);
            disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

    }
}
