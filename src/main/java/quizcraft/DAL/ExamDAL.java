/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

import quizcraft.BLL.Exam;

public class ExamDAL extends ConnectDatabase{
    
    public ExamDAL() {
        try{
            connect();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    public void createExam(Exam exam) {
        try{
            connect();
            String sql = "INSERT INTO exams(testCode, exOrder, exCode, ex_quesIDs) VALUES ('"
             + exam.getTestCode() + "', '"  
             + exam.getExOrder() + "', '"  
             + exam.getExCode() + "', '"    
             + exam.getEx_quesIDs() + "')";
            executeUpdate(sql);
            disconnect();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
     public static void main(String []args) {
        ExamDAL dal = new ExamDAL();
        Exam e = new Exam("testCode", "e", "exCode", "ex_quesIDs");
        dal.createExam(e);
    }
}
