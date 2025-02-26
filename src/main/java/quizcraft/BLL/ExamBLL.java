/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.util.ArrayList;
import quizcraft.DAL.ExamDAL;

public class ExamBLL {
    
    public void createExam(Exam exam){
        ExamDAL dal = new ExamDAL();
        dal.createExam(exam);
    }
    
    public ArrayList<Exam> listAll(){
        ExamDAL dal = new ExamDAL();
        ArrayList<Exam> list = dal.listAll();
        return list;
    }
}
