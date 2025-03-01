/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.stream.Collectors;
import quizcraft.DAL.QuestionDAL;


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

    public void init() {
        QuestionDAL dao = new QuestionDAL();
        list = dao.readQuestions();
    }

    public int addQuestion(Question question){
        QuestionDAL dao = new QuestionDAL();
        list.add(question);
        return dao.addQuestion(question);
    }

    public boolean updateQuestion(Question question) {
        QuestionDAL dao = new QuestionDAL();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getqID() == question.getqID()) {
                list.set(i, question);
                return dao.updateQuestion(question);
            }
        }
        return false;
    }

    public boolean deleteQuestion(int id) {
        QuestionDAL dao = new QuestionDAL();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getqID() == id) {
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

    public ArrayList<Question> getListQuestion(String ids) {
        QuestionDAL questionDal = new QuestionDAL();
        ArrayList<Question> list = new ArrayList<>();
        HashSet<Integer> questionIds = new HashSet<>();


        try {
            String[] idArray = ids.split(",");

            for (String idStr : idArray) {
                int tpID = Integer.parseInt(idStr.trim());


                ArrayList<Question> questions = questionDal.getAllQuestion(tpID);

                for (Question q : questions) {
                    if (!questionIds.contains(q.getqID())) {
                        list.add(q);
                        questionIds.add(q.getqID());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public String randomQuestions(int easy, int medium, int hard, ArrayList<Question> dsQuestion) {
        ArrayList<Question> selectedQuestions = new ArrayList<>();
        Random rand = new Random();

        for (int i = 0; i < easy + medium + hard; i++) {
            if (dsQuestion.isEmpty()) {
                break;
            }
            int randomIndex = rand.nextInt(dsQuestion.size());
            selectedQuestions.add(dsQuestion.get(randomIndex));
            dsQuestion.remove(randomIndex);
        }

        return selectedQuestions.stream()
                .map(q -> String.valueOf(q.getqID()))
                .collect(Collectors.joining(","));
    }

    public ArrayList<Question> getQuestionAnsById(String ids) {
        QuestionDAL questionDal = new QuestionDAL();
        ArrayList<Question> list = new ArrayList<>();
        try {
            String[] idArray = ids.split(",");

            for (String idStr : idArray) {
                int tpID = Integer.parseInt(idStr.trim());
                Question questions = questionDal.getQuestionAnsById(tpID);
                list.add(questions);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public static void main(String[] args) {
        QuestionBLL q = new QuestionBLL();
        ArrayList<Question> list = new ArrayList<>();
        list = q.getList();

        // Tạo danh sách đáp án
        ArrayList<Answer> awList = new ArrayList<>();
        awList.add(new Answer(0, 0, "hungry", "null", 0, 1));  // ID sẽ tự tạo
        awList.add(new Answer(0, 0, "happy", "null", 0, 1));
        awList.add(new Answer(0, 0, "full", "null", 0, 1));
        awList.add(new Answer(0, 0, "student", "null", 1, 1));

        // Tạo câu hỏi (qID tự động sinh)
        Question ques = new Question(10, "What do you do?", "anh3.png", 1, "Khó", 1, awList);

//        for(Question x: list){
//            System.out.println(x.toString());
//        }
        if (q.deleteQuestion(10)) {
            System.out.println("thanh cong");
        }
        
//        if (q.deleteQuestion(10)) {
//            System.out.println("thanh cong");
//        }
    }


    public ArrayList<Question> filterQuestions(Integer qID, String qContent) {
        ArrayList<Question> filteredQuestions = new ArrayList<>();

        for (Question q : list) {
            boolean matchQID = (qID == null || q.getqID() == qID.intValue()); // So sánh int với Integer
            boolean matchContent = (qContent == null || q.getqContent().toLowerCase().contains(qContent.toLowerCase()));

            if (matchQID && matchContent) {
                filteredQuestions.add(q);

            }
        }

        return filteredQuestions;
    }

    public ArrayList<Question> findQuestionsByNameTopic(String topicName) {
        ArrayList<Question> filteredQuestions = new ArrayList<>();

        // Tìm danh sách topicID có path chứa topicName
        TopicBLL tBLL = new TopicBLL();
        HashSet<Integer> matchingTopicIDs = new HashSet<>();
        for (Topic tp : tBLL.getList()) {
            String path = tBLL.getTopicPath(tp.getTpID());
            if (path.toLowerCase().contains(topicName.toLowerCase())) {
                matchingTopicIDs.add(tp.getTpID());
            }
        }

        // Lọc câu hỏi theo các topicID tìm được
        for (Question q : list) {
            if (matchingTopicIDs.contains(q.getqTopicID())) {
                filteredQuestions.add(q);
            }
        }

        return filteredQuestions;
    }
    
    

}
