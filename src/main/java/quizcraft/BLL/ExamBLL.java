/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.util.ArrayList;
import quizcraft.DAL.ExamDAL;

public class ExamBLL {

    private ArrayList<Exam> listExams;

    public ExamBLL() {
        listExams = new ArrayList<>();
        init();
    }

    private void init() {
        ExamDAL dal = new ExamDAL();
        listExams = dal.ListExams();
    }

    public void createExam(Exam exam) {
        ExamDAL dal = new ExamDAL();
        dal.createExam(exam);
    }

    public ArrayList<Exam> getListExams() {
        return listExams;
    }

    public ArrayList<Exam> listUserExams() {
        ArrayList<Exam> listExam = new ArrayList<>();
        for (Exam e : listExams) {
            if (e.getTest().getTestStatus() == 1 && e.getTest().getTestLimit() > 0) {
                listExam.add(e);
            }
        }
        return listExam;
    }

    public static void main(String[] agrs) {
        ExamBLL exam = new ExamBLL();
        ArrayList<Exam> list = exam.getListExams();

        for (Exam e : list) {
            System.out.println(e.getTest().getTestCode() + " " + e.getEx_quesIDs());
        }
    }

}
