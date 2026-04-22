/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

import java.sql.ResultSet;
import java.util.ArrayList;
import quizcraft.BLL.Exam;
import quizcraft.BLL.Test;

public class ExamDAL extends ConnectDatabase {

    public ExamDAL() {
        try {
            connect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void createExam(Exam exam) {
        try {
            connect();
            String sql = "INSERT INTO exams(testCode, exOrder, exCode, ex_quesIDs) VALUES ('"
                    + exam.getTestCode() + "', '"
                    + exam.getExOrder() + "', '"
                    + exam.getExCode() + "', '"
                    + exam.getEx_quesIDs() + "')";
            executeUpdate(sql);
            disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public ArrayList<Exam> ListExams() {
        ArrayList<Exam> list = new ArrayList<>();
        try {
            connect();
            String sql = "SELECT t.testID, t.testCode, t.testTitle, t.testTime, "
                    + "t.testLimit, t.testDate, t.testStatus, "
                    + "e.exOrder, e.exCode, e.ex_quesIDs "
                    + "FROM test t "
                    + "LEFT JOIN exams e ON t.testCode = e.testCode";
            ResultSet rs = executeQuery(sql);
            while (rs.next()) {
                Test t = new Test(
                        rs.getInt("testID"),
                        rs.getString("testCode"),
                        rs.getString("testTitle"),
                        rs.getInt("testTime"),
                        rs.getInt("testLimit"),
                        rs.getDate("testDate"),
                        rs.getInt("testStatus"));
                Exam e = new Exam(rs.getString("testCode"), rs.getString("exOrder"), rs.getString("exCode"), rs.getString("ex_quesIDs"), t);
                list.add(e);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public static void main(String[] agrs){
        ExamDAL dal = new ExamDAL();
        ArrayList<Exam> list = dal.ListExams();
        for(Exam e : list){
            System.out.println(e.getTest().getTestTitle() + " " + e.getEx_quesIDs());
        }
    }
}
