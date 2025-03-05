/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

import java.sql.*;
import java.util.*;
import quizcraft.BLL.Test;

public class StatisticDAL {
    private final ConnectDatabase connectDatabase;

    public StatisticDAL() {
        connectDatabase = new ConnectDatabase();
    }

    // Lấy tổng số lượt thi theo mã đề cho một testCode cụ thể
    public Map<String, Integer> getExamAttempts(String testCode) {
        Map<String, Integer> data = new LinkedHashMap<>();
        String query = "SELECT e.exCode, COUNT(r.exCode) AS so_luot_thi " +
                       "FROM result r " +
                       "JOIN exams e ON r.exCode = e.exCode " +
                       "WHERE e.testCode = '" + testCode + "' " +
                       "GROUP BY e.exCode " +
                       "ORDER BY e.exCode";
        try {
            connectDatabase.connect();
            ResultSet rs = connectDatabase.executeQuery(query);
            while (rs.next()) {
                data.put(rs.getString("exCode"), rs.getInt("so_luot_thi"));
            }
            rs.close();
            connectDatabase.disconnect();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return data;
    }

    // Lấy số lượng đạt/không đạt theo mã đề cho một testCode cụ thể
    public Map<String, int[]> getPassFailCounts(String testCode) {
        Map<String, int[]> data = new LinkedHashMap<>();
        String query = "SELECT e.exCode, " +
                       "SUM(CASE WHEN max_mark >= 5 THEN 1 ELSE 0 END) AS so_dat, " +
                       "SUM(CASE WHEN max_mark < 5 THEN 1 ELSE 0 END) AS so_khong_dat " +
                       "FROM ( " +
                       "    SELECT userID, exCode, MAX(rs_mark) AS max_mark " +
                       "    FROM result " +
                       "    GROUP BY userID, exCode " +
                       ") AS user_best_scores " +
                       "JOIN exams e ON user_best_scores.exCode = e.exCode " +
                       "WHERE e.testCode = '" + testCode + "' " +
                       "GROUP BY e.exCode";
        try {
            connectDatabase.connect();
            ResultSet rs = connectDatabase.executeQuery(query);
            while (rs.next()) {
                String exCode = rs.getString("exCode");
                int so_dat = rs.getInt("so_dat");
                int so_khong_dat = rs.getInt("so_khong_dat");
                data.put(exCode, new int[]{so_dat, so_khong_dat});
            }
            rs.close();
            connectDatabase.disconnect();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return data;
    }

    // Lấy số lần thi lại trung bình theo mã đề cho một testCode cụ thể
    public Map<String, Double> getRetakeRates(String testCode) {
        Map<String, Double> data = new LinkedHashMap<>();
        String query = "SELECT e.exCode, ROUND(AVG(attempts), 2) AS trung_binh_so_lan_thi " +
                       "FROM ( " +
                       "    SELECT userID, exCode, COUNT(*) AS attempts " +
                       "    FROM result " +
                       "    GROUP BY userID, exCode " +
                       ") AS user_attempts " +
                       "JOIN exams e ON user_attempts.exCode = e.exCode " +
                       "WHERE e.testCode = '" + testCode + "' " +
                       "GROUP BY e.exCode";
        try {
            connectDatabase.connect();
            ResultSet rs = connectDatabase.executeQuery(query);
            while (rs.next()) {
                data.put(rs.getString("exCode"), rs.getDouble("trung_binh_so_lan_thi"));
            }
            rs.close();
            connectDatabase.disconnect();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return data;
    }
}
