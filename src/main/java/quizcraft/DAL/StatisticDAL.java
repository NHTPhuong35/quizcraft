/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

import java.sql.*;
import java.util.*;
import quizcraft.BLL.Test;

public class StatisticDAL extends ConnectDatabase {

    public StatisticDAL() {
        try {
            connect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Lấy tổng số lượt thi theo mã đề cho một testCode cụ thể
    public Map<String, Integer> getExamAttempts(String testCode) {
        Map<String, Integer> data = new LinkedHashMap<>();
        String query = "SELECT e.exCode, COUNT(r.exCode) AS so_luot_thi "
                + "FROM result r "
                + "JOIN exams e ON r.exCode = e.exCode "
                + "WHERE e.testCode = '" + testCode + "' "
                + "GROUP BY e.exCode "
                + "ORDER BY e.exCode";
        try {
            connect();
            ResultSet rs = executeQuery(query);
            while (rs.next()) {
                data.put(rs.getString("exCode"), rs.getInt("so_luot_thi"));
            }
            rs.close();
            disconnect();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return data;
    }


    public Map<String, int[]> getPassFailCounts(String testCode) {
        Map<String, int[]> data = new LinkedHashMap<>();
        String query = "SELECT exam_data.exCode, "
                + "SUM(CASE WHEN exam_data.rs_mark >= exam_data.pass_mark THEN 1 ELSE 0 END) AS so_dat, "
                + "SUM(CASE WHEN exam_data.rs_mark < exam_data.pass_mark THEN 1 ELSE 0 END) AS so_khong_dat "
                + "FROM ( "
                + "    SELECT r.exCode, r.rs_mark, "
                + "           CEIL((LENGTH(e.ex_quesIDs) - LENGTH(REPLACE(e.ex_quesIDs, ',', '')) + 1) / 2) AS pass_mark "
                + "    FROM result r "
                + "    JOIN exams e ON r.exCode = e.exCode "
                + "    WHERE e.testCode = '" + testCode + "'"
                + ") AS exam_data "
                + "GROUP BY exam_data.exCode";

        try {
            connect();
            ResultSet rs = executeQuery(query);
            while (rs.next()) {
                String exCode = rs.getString("exCode");
                int so_dat = rs.getInt("so_dat");
                int so_khong_dat = rs.getInt("so_khong_dat");
                data.put(exCode, new int[]{so_dat, so_khong_dat});
            }
            rs.close();
            disconnect();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return data;
    }

    // Lấy số lần thi lại trung bình theo mã đề cho một testCode cụ thể
    public Map<String, Double> getRetakeRates(String testCode) {
        Map<String, Double> data = new LinkedHashMap<>();
        String query = "SELECT e.exCode, ROUND(AVG(attempts), 2) AS trung_binh_so_lan_thi "
                + "FROM ( "
                + "    SELECT userID, exCode, COUNT(*) AS attempts "
                + "    FROM result "
                + "    GROUP BY userID, exCode "
                + ") AS user_attempts "
                + "JOIN exams e ON user_attempts.exCode = e.exCode "
                + "WHERE e.testCode = '" + testCode + "' "
                + "GROUP BY e.exCode";
        try {
            connect();
            ResultSet rs = executeQuery(query);
            while (rs.next()) {
                data.put(rs.getString("exCode"), rs.getDouble("trung_binh_so_lan_thi"));
            }
            rs.close();
            disconnect();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return data;
    }
}
