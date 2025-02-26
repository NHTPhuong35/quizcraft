/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

import quizcraft.BLL.Test;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TestDAL extends ConnectDatabase {

    public TestDAL() {
        try {
            connect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Test> readListTest() {
        String query = "SELECT * FROM test";
        ResultSet rs = executeQuery(query);
        ArrayList<Test> list = new ArrayList<>();

        if (rs != null) {
            try {
                while (rs.next()) {
                    Test s = new Test(rs.getInt("testID"), rs.getString("testCode"), rs.getString("testTitle"), rs.getInt("testTime"), rs.getInt("tpID"), rs.getInt("num_easy"), rs.getInt("num_medium"), rs.getInt("num_diff"), rs.getInt("testLimit"), Date.valueOf(rs.getString("testDate")), rs.getInt("testStatus"));
                    list.add(s);
                }
            } catch (SQLException ex) {
                Logger.getLogger(UserDAL.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return list;
    }

    public void createTest(Test test) {
        try {
            connect();
            String sql = "INSERT INTO test(testID, testCode, testTitle, testTime, tpID, num_easy, num_medium, num_diff, testLimit, testDate, testStatus) VALUES('"
                    + test.getTestID() + "', '"
                    + test.getTestCode() + "', '"
                    + test.getTestTitle() + "', '"
                    + test.getTestTime() + "', '"
                    + test.getTpID() + "', '"
                    + test.getNum_easy() + "', '"
                    + test.getNum_medium() + "', '"
                    + test.getNum_diff() + "', '"
                    + test.getTestLimit() + "', '"
                    + test.getTestDate() + "', '"
                    + test.getTestStatus() + "')";
            executeUpdate(sql);
            disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getID() {
        int maxTestID = 0;
        try {
            connect();
            String sql = "SELECT MAX(testID) FROM test";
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

    public void updateStatus(int testID, int t) {
        try {
            connect();
            String sql = "UPDATE Test SET testStatus= " + t + " WHERE testID=" + testID;
            executeUpdate(sql);
            disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        TestDAL dal = new TestDAL();
        Test t = new Test(1, "T001", "Bài kiểm tra Toán", 60, 1, 5, 5, 5, 3, Date.valueOf("2025-02-17"), 1);
        dal.createTest(t);
    }
}
