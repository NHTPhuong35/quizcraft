/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

import quizcraft.BLL.Test;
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
                    Test s = new Test(rs.getInt("testID"), rs.getString("testCode"), rs.getString("testTitle"), rs.getInt("testTime"), rs.getInt("testLimit"), rs.getDate("testDate"), rs.getInt("testStatus"));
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
            String sql = "INSERT INTO test(testID, testCode, testTitle, testTime, testLimit, testDate, testStatus) VALUES('"
                    + test.getTestID() + "', '"
                    + test.getTestCode() + "', '"
                    + test.getTestTitle() + "', '"
                    + test.getTestTime() + "', '"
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

    public String getMaxTestCode() {
        try {
            connect();
            String sql = "SELECT testCode FROM test ORDER BY CAST(SUBSTRING(testCode, 5, LENGTH(testCode) - 4) AS UNSIGNED) DESC LIMIT 1";
            ResultSet rs = executeQuery(sql);
            if (rs != null && rs.next()) {
                return rs.getString("testCode");
            }
            disconnect();
        } catch (SQLException ex) {
            Logger.getLogger(UserDAL.class.getName()).log(Level.SEVERE, null, ex);
        }
        return "";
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

    public ArrayList<Test> getTestsWithResults() {
        ArrayList<Test> list = new ArrayList<>();
        // Chỉ lấy các test có ít nhất 1 exam và có kết quả (result)
        String query = "SELECT DISTINCT t.testCode, t.testTitle "
                + "FROM test t "
                + "JOIN exams e ON t.testCode = e.testCode "
                + "JOIN result r ON e.exCode = r.exCode";
        try {
            connect();
            ResultSet rs = executeQuery(query);
            while (rs.next()) {
                String testCode = rs.getString("testCode");
                String testTitle = rs.getString("testTitle");
                list.add(new Test(testCode, testTitle));
            }
            rs.close();
            disconnect();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }

    public static void main(String[] agrs) {
        TestDAL dal = new TestDAL();
        System.out.println(dal.getMaxTestCode());
//       Test t = new Test(dal.getID(), "testCode1", "Ktra", 10, 2, java.sql.Date.valueOf("2025-09-01"), 1);
//       dal.createTest(t);
//        ArrayList<Test> list = dal.readListTest();
//
//        for (Test t : list) {
//            System.out.println(t.getTestID());
//        }
    }
}
