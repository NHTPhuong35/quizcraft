/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

import quizcraft.BLL.Answer;
import quizcraft.BLL.Question;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;

public class QuestionDAL extends ConnectDatabase {

    public QuestionDAL() {
        try {
            connect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Question> readQuestions() {
        String query = "SELECT * FROM questions WHERE qStatus != 2";
        ArrayList<Question> list = new ArrayList<>();

        try {
            connect();
            ResultSet rs = executeQuery(query);
            while (rs.next()) {
                int qID = rs.getInt("qID");
                String qContent = rs.getString("qContent");
                String qPictures = rs.getString("qPictures");
                int qTopicID = rs.getInt("qTopicID");
                String qLevel = rs.getString("qLevel");
                int qStatus = rs.getInt("qStatus");

                ArrayList<Answer> awList = readAnswersByQuestionID(qID);

                Question question = new Question(qID, qContent, qPictures, 
                        qTopicID, qLevel, qStatus, awList);
                list.add(question);
            }
            disconnect();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public ArrayList<Answer> readAnswersByQuestionID(int qID) {
        String query = "SELECT * FROM answers WHERE qID = " + qID;
        ArrayList<Answer> list = new ArrayList<>();

        try {
            ResultSet rs = executeQuery(query);
            while (rs.next()) {
                int awID = rs.getInt("awID");
                String awContent = rs.getString("awContent");
                String awPictures = rs.getString("awPictures");
                int isRight = rs.getInt("isRight");
                int awStatus = rs.getInt("awStatus");

                Answer answer = new Answer(awID, qID, awContent, awPictures,
                        isRight, awStatus);
                list.add(answer);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public int addQuestion(Question question) {
        int generatedQID = -1;
        String query = "INSERT INTO questions (qContent, qPictures, qTopicID, qLevel, qStatus) "
                + "VALUES (?, ?, ?, ?, ?)";
        try {
            connect();
            PreparedStatement ps = super.getConnection()
                    .prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, question.getqContent());
            ps.setString(2, question.getqPictures());
            ps.setInt(3, question.getqTopicID());
            ps.setString(4, question.getqLevel());
            ps.setInt(5, question.getqStatus());

            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    generatedQID = rs.getInt(1);  // Lấy qID mới được tạo
                    rs.close();

                    // Thêm danh sách câu trả lời vào bảng answers
                    for (Answer answer : question.getAwList()) {
                        addAnswer(generatedQID, answer);
                    }
                }
                disconnect();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return generatedQID;
    }

    public boolean addAnswer(int qID, Answer answer) {
        String query = "INSERT INTO answers "
            + "(qID, awContent, awPictures, isRight, awStatus) "
                +"VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement ps = super.getConnection().prepareStatement(query);
            ps.setInt(1, qID);
            ps.setString(2, answer.getAwContent());
            ps.setString(3, answer.getAwPictures());
            ps.setInt(4, answer.getIsRight());
            ps.setInt(5, answer.getAwStatus());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateQuestion(Question question) {
        boolean result = false;
        String query = "UPDATE questions SET qContent = ?, qPictures = ?, qTopicID = ?,"
                + " qLevel = ?, qStatus = ? WHERE qID = ?";
        try {
            connect();
            PreparedStatement ps = super.getConnection().prepareStatement(query);

            ps.setString(1, question.getqContent());
            ps.setString(2, question.getqPictures());
            ps.setInt(3, question.getqTopicID());
            ps.setString(4, question.getqLevel());
            ps.setInt(5, question.getqStatus());
            ps.setInt(6, question.getqID());

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                deleteAnswersByQuestionID(question.getqID()); //xoá tất cả đáp án

                for (Answer answer : question.getAwList()) {
                    if (addAnswer(question.getqID(), answer)) { //thêm mới các đáp án
                        result = true;
                    }
                }

            }

            disconnect();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    //xoá tất cả câu trả lời của 1 câu hỏi
    public void deleteAnswersByQuestionID(int qID) {
        String query = "DELETE FROM answers WHERE qID = ?";
        try {
            PreparedStatement ps = super.getConnection().prepareStatement(query);
            ps.setInt(1, qID);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean deleteQuestion(int qID) {
        try {
            connect();
            String query = "UPDATE questions SET qStatus = ? WHERE qID = ?";
            PreparedStatement ps = super.getConnection().prepareStatement(query);
            ps.setInt(1, 2);
            ps.setInt(2, qID);

            int affectedRows = ps.executeUpdate();
            disconnect(); // Đóng kết nối

            return affectedRows > 0; // Trả về true nếu xóa thành công
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public ArrayList<Question> searchQuestionsByTopicID(int topicID) {
        String query = "SELECT * FROM questions WHERE qTopicID = ? AND qStatus != 2";
        ArrayList<Question> list = new ArrayList<>();

        try {
            connect();
            PreparedStatement ps = super.getConnection().prepareStatement(query);
            ps.setInt(1, topicID);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int qID = rs.getInt("qID");
                String qContent = rs.getString("qContent");
                String qPictures = rs.getString("qPictures");
                int qTopicID = rs.getInt("qTopicID");
                String qLevel = rs.getString("qLevel");
                int qStatus = rs.getInt("qStatus");

                ArrayList<Answer> awList = readAnswersByQuestionID(qID);

                Question question = new Question(qID, qContent, qPictures, qTopicID, qLevel, qStatus, awList);
                list.add(question);
            }
            disconnect();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }


    public ArrayList<Question> getAllQuestion(int tpID) {
        ArrayList<Question> list = new ArrayList<>();
        try {
            connect();
            String sql = "WITH RECURSIVE TopicHierarchy AS ("
                    + " SELECT tpID FROM topics WHERE tpID = " + tpID
                    + " UNION ALL "
                    + " SELECT t.tpID FROM topics t "
                    + " INNER JOIN TopicHierarchy th ON t.tpParent = th.tpID "
                    + ") "
                    + "SELECT q.qID, q.qContent, q.qPictures, q.qTopicID, q.qLevel, q.qStatus, "
                    + " a.awID, a.awContent, a.awPictures, a.isRight "
                    + "FROM questions q "
                    + "LEFT JOIN answers a ON q.qID = a.qID "
                    + "WHERE q.qTopicID IN (SELECT tpID FROM TopicHierarchy) AND q.qStatus = 1 "
                    + "ORDER BY q.qID, a.awID;";

            ResultSet rs = executeQuery(sql);
            HashMap<Integer, Question> questionMap = new HashMap<>();

            while (rs.next()) {
                int qID = rs.getInt("qID");

                Question question = questionMap.get(qID);
                if (question == null) {
                    question = new Question(
                            qID,
                            rs.getString("qContent"),
                            rs.getString("qPictures"),
                            rs.getInt("qTopicID"),
                            rs.getString("qLevel"),
                            rs.getInt("qStatus"),
                            new ArrayList<>()
                    );
                    questionMap.put(qID, question);
                    list.add(question);
                }

                int awID = rs.getInt("awID");
                if (!rs.wasNull()) {
                    Answer answer = new Answer(
                            awID,
                            rs.getString("awContent"),
                            rs.getString("awPictures"),
                            rs.getInt("isRight")
                    );
                    question.getAwList().add(answer);
                }
            }
            disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Question getQuestionAnsById(int questionId) {
        String sql = "SELECT q.qID, q.qContent, q.qPictures, q.qTopicID, q.qLevel, q.qStatus, "
                + "a.awID, a.awContent, a.awPictures, a.isRight "
                + "FROM questions q "
                + "LEFT JOIN answers a ON q.qID = a.qID "
                + "WHERE q.qID = " + questionId + " "
                + "ORDER BY a.awID";

        Question question = null;
        ArrayList<Answer> answersList = new ArrayList<>();

        try {  
            connect();
            ResultSet rs = executeQuery(sql);
            while (rs.next()) {
                if (question == null) {
                    int qID = rs.getInt("qID");
                    String qContent = rs.getString("qContent");
                    String qPictures = rs.getString("qPictures");
                    int qTopicID = rs.getInt("qTopicID");
                    String qLevel = rs.getString("qLevel");
                    int qStatus = rs.getInt("qStatus");

                    question = new Question(qID, qContent, qPictures, qTopicID, qLevel, qStatus, answersList);
                }

                int awID = rs.getInt("awID");
                if (!rs.wasNull()) { 
                    String awContent = rs.getString("awContent");
                    String awPictures = rs.getString("awPictures");
                    int isRight = rs.getInt("isRight");

                    answersList.add(new Answer(awID, awContent, awPictures, isRight));
                }
            }
            disconnect();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return question;
    }

    public static void main(String[] args) {
        QuestionDAL q = new QuestionDAL();

        // Tạo danh sách đáp án
        ArrayList<Answer> awList = new ArrayList<>();
        awList.add(new Answer( "hungry2", "null", 0, 1));  // ID sẽ tự tạo
        awList.add(new Answer( "happy2", "null", 0, 1));
        awList.add(new Answer( "full2", "null", 0, 1));
        awList.add(new Answer( "student2", "null", 1, 1));

        // Tạo câu hỏi (qID tự động sinh)
        Question ques = new Question( "What do you do?11111", "anh3.png", 1, "Khó", 1, awList);

        System.out.println(q.addQuestion(ques));

//        ArrayList<Question> list = q.searchQuestionsByTopicID(4);
//        for(Question x: list){
//            System.out.println(x.toString());
//        }
    }
}
