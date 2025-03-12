/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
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

    public int addQuestion(Question question) {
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

    public ArrayList<Question> searchQuestionsByTopicID(int topicID) {
        QuestionDAL dao = new QuestionDAL();
        return dao.searchQuestionsByTopicID(topicID);
    }

    public Question searchQuestionByQuestionID(int qID) {
        QuestionDAL dao = new QuestionDAL();
        list = dao.readQuestions();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getqID() == qID) {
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

    public ArrayList<Question> getQuestionbyID(int id) {
        QuestionDAL dal = new QuestionDAL();
        ArrayList<Question> listQuestionByID = new ArrayList<>();
        ArrayList<Question> list = dal.readQuestions();
        for (Question q : list) {
            if (q.getqTopicID() == id) {
                listQuestionByID.add(q);
            }
        }
        return listQuestionByID;
    }

    public String randomQuestions(List<Test_structure> listTestStructure) {
        StringBuilder result = new StringBuilder();
        QuestionBLL questionBLL = new QuestionBLL();
        for (Test_structure testStructure : listTestStructure) {
            ArrayList<Question> listQuestion = questionBLL.getQuestionbyID(testStructure.getTpID());
            int easy = testStructure.getNum_easy();
            int medium = testStructure.getNum_medium();
            int diff = testStructure.getNum_diff();

            // Tạo danh sách câu hỏi theo mức độ
            List<Question> easyQuestions = new ArrayList<>();
            List<Question> mediumQuestions = new ArrayList<>();
            List<Question> diffQuestions = new ArrayList<>();

            for (Question q : listQuestion) {
                if (q.getqLevel().equals("Dễ")) {
                    easyQuestions.add(q);
                } else if (q.getqLevel().equals("Trung bình")) {
                    mediumQuestions.add(q);
                } else if (q.getqLevel().equals("Khó")) {
                    diffQuestions.add(q);
                }
            }

            // Trộn ngẫu nhiên danh sách câu hỏi
            Collections.shuffle(easyQuestions);
            Collections.shuffle(mediumQuestions);
            Collections.shuffle(diffQuestions);

            // Chọn câu hỏi theo số lượng yêu cầu
            List<Question> selectedQuestions = new ArrayList<>();
            selectedQuestions.addAll(easyQuestions.stream().limit(easy).collect(Collectors.toList()));
            selectedQuestions.addAll(mediumQuestions.stream().limit(medium).collect(Collectors.toList()));
            selectedQuestions.addAll(diffQuestions.stream().limit(diff).collect(Collectors.toList()));

            // Ghép danh sách ID câu hỏi vào chuỗi kết quả
            if (!selectedQuestions.isEmpty()) {
                if (result.length() > 0) {
                    result.append(",");
                }
                result.append(selectedQuestions.stream()
                        .map(q -> String.valueOf(q.getqID()))
                        .collect(Collectors.joining(",")));
            }
        }

        return result.toString();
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

    public static void main(String[] agrs) {
        QuestionBLL bll = new QuestionBLL();
//        ArrayList<Question> list = bll.getQuestionbyID(17);
//       
//        for(Question q: list){
//            System.out.println(q.getqContent());
//        }
        ArrayList<Test_structure> listTestStructure = new ArrayList<>();
        Test_structure t1 = new Test_structure("testCodeT", 14, 1, 1, 0);
        Test_structure t2 = new Test_structure("testCodeT", 17, 1, 0, 0);
        listTestStructure.add(t1);
        listTestStructure.add(t2);
        System.out.println("Chuoi" +  bll.randomQuestions(listTestStructure));
    }

}
