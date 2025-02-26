/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.util.ArrayList;
import quizcraft.DAL.Answer;
import quizcraft.DAL.Question;
import quizcraft.DAL.QuestionDAL;

/**
 *
 * @author ADMIN
 */
public class QuestionBLL {
    private ArrayList<Question> list;

    public QuestionBLL() {
        list = new ArrayList<>();  
        init();
    }

    public ArrayList<Question> getList() {
        return list;
    }

    public void setList(ArrayList<Question> list) {
        this.list = list;
    }
    
    public void init(){
        QuestionDAL dao = new QuestionDAL();
        list = dao.readQuestions();
    }
    public int addQuestion(Question question){
        QuestionDAL dao = new QuestionDAL();
        list.add(question);
        return dao.addQuestion(question);
    }
    
    public boolean updateQuestion(Question question){
        QuestionDAL dao = new QuestionDAL();
        for(int i =0; i<list.size(); i++){
            if(list.get(i).getqID() == question.getqID()){
                list.set(i, question);
                return dao.updateQuestion(question);
            }
        }
        return false;
    }
    
    public boolean deleteQuestion(int id){
        QuestionDAL dao = new QuestionDAL();
        for(int i =0; i<list.size(); i++){
            if(list.get(i).getqID() == id){
                list.remove(i);
                return dao.deleteQuestion(id);
            }
        }
        return false;
    }
    
    public ArrayList<Question> searchQuestionsByTopicID(int topicID){
        QuestionDAL dao = new QuestionDAL();
        return dao.searchQuestionsByTopicID(topicID);
    }
    
    public Question searchQuestionByQuestionID(int qID){
        init();
        for(int i=0; i<list.size(); i++){
            if(list.get(i).getqID() == qID){
                return list.get(i);
            }
        }
        return null;
    }
    
    public static void main(String[] args) {
        QuestionBLL q = new QuestionBLL();
//        ArrayList<Question> list = new ArrayList<>();
//        list = q.getList();
//        
//        // Tạo danh sách đáp án
//        ArrayList<Answer> awList = new ArrayList<>();
//        awList.add(new Answer(0, 0, "hungry", "null", 0, 1));  // ID sẽ tự tạo
//        awList.add(new Answer(0, 0, "happy", "null", 0, 1));
//        awList.add(new Answer(0, 0, "full", "null", 0, 1));
//        awList.add(new Answer(0, 0, "student", "null", 1, 1));
//
//        // Tạo câu hỏi (qID tự động sinh)
//        Question ques = new Question(10, "What do you do?", "anh3.png", 1, "Khó", 1, awList);
//        
        ArrayList<Question> list = q.searchQuestionsByTopicID(4);
        for(Question x: list){
            System.out.println(x.toString());
        }
        
//        if (q.deleteQuestion(10)) {
//            System.out.println("thanh cong");
//        }
    }
}
