/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.util.ArrayList;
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
        init();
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

    public String randomQuestions(int easy, int medium, int hard, ArrayList<Question> dsQuestion) {
        ArrayList<Question> selectedQuestions = new ArrayList<>();
        Random rand = new Random();

        // Lọc danh sách câu hỏi theo từng cấp độ
        List<Question> easyQuestions = dsQuestion.stream().filter(q -> "easy".equals(q.getqLevel())).collect(Collectors.toList());
        List<Question> mediumQuestions = dsQuestion.stream().filter(q -> "medium".equals(q.getqLevel())).collect(Collectors.toList());
        List<Question> hardQuestions = dsQuestion.stream().filter(q -> "diff".equals(q.getqLevel())).collect(Collectors.toList());

        // Chọn câu hỏi ngẫu nhiên theo số lượng yêu cầu
        selectRandomQuestions(easyQuestions, easy, selectedQuestions, rand);
        selectRandomQuestions(mediumQuestions, medium, selectedQuestions, rand);
        selectRandomQuestions(hardQuestions, hard, selectedQuestions, rand);

        // Trả về danh sách ID câu hỏi đã chọn
        return selectedQuestions.stream()
                .map(q -> String.valueOf(q.getqID()))
                .collect(Collectors.joining(","));
    }

    private void selectRandomQuestions(List<Question> source, int count, List<Question> target, Random rand) {
        for (int i = 0; i < count && !source.isEmpty(); i++) {
            int randomIndex = rand.nextInt(source.size());
            target.add(source.get(randomIndex));
            source.remove(randomIndex);
        }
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

}
