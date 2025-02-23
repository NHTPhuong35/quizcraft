/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import quizcraft.DAL.Answer;
import quizcraft.DAL.Question;

public class QuestionGUI extends JPanel {
    private JPanel questionContainer; // Chứa danh sách các câu hỏi
    private JScrollPane scrollPane;
    private JButton btnAddQuestion, btnSave, btnTopic;
    private ArrayList<QuestionPanel> questionPanels = new ArrayList<>();
    private JPanel pnHeader;
    
    private ArrayList<Question> questionsList;
    
    public QuestionGUI() {
        init();
    }

    public void init() {
        this.setLayout(new BorderLayout());
        this.setPreferredSize(new Dimension(500, 500));
        
        // Panel chứa danh sách câu hỏi
        questionContainer = new JPanel();
        questionContainer.setLayout(new BoxLayout(questionContainer, BoxLayout.Y_AXIS));

        scrollPane = new JScrollPane(questionContainer);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        add(scrollPane, BorderLayout.CENTER);

        // Panel điều khiển
        JPanel controlPanel = new JPanel();
        btnAddQuestion = new JButton("Thêm câu hỏi");
        btnSave = new JButton("Lưu câu hỏi");
        btnTopic = new JButton("Chọn chủ đề");

        btnAddQuestion.addActionListener(e -> addNewQuestion());
        btnSave.addActionListener(e -> saveQuestions());
        
        controlPanel.add(btnTopic);
        controlPanel.add(btnAddQuestion);
        controlPanel.add(btnSave);
        add(controlPanel, BorderLayout.NORTH);
    }


    // Thêm một câu hỏi mới vào danh sách
    private void addNewQuestion() {
        QuestionPanel qp = new QuestionPanel(this);
        qp.setQuestionID(questionPanels.size()+1);
        questionPanels.add(qp);
        questionContainer.add(qp);
        questionContainer.revalidate();
        questionContainer.repaint();
    }

    // Xử lý khi nhấn "Xóa câu hỏi"
    public void removeQuestionPanel(QuestionPanel qp) {
        questionPanels.remove(qp);
        questionContainer.remove(qp);
        questionContainer.revalidate();
        questionContainer.repaint();
    }
    
    // Lưu dữ liệu câu hỏi
    private void saveQuestions() {
        questionsList = new ArrayList<>();
            
        for (int i = 0; i < questionPanels.size(); i++) {
            QuestionPanel qp = questionPanels.get(i);
            
            ArrayList<Answer> answersList = new ArrayList<>();
            
            //Khởi tạo danh sách câu trả lời riêng cho mỗi câu hỏi
            Question q = new Question(qp.getQuestionID(), qp.getQuestion(), qp.getImQuestion(), 0, qp.getLevel(), 1);
                                 
            String[] answers = qp.getAnswers();
            int index = qp.getCorrectAnswerIndex();
            
            for (int j = 0; j < 4; j++) {
                boolean isCorrect = (index == j);
                Answer a = new Answer(j + 1, qp.getQuestionID(), answers[j], "null", isCorrect ? 1 : 0, 1);
                answersList.add(a);
            }
            q.setAwList(answersList);
            questionsList.add(q);
        }
        showGUI();
        questionContainer.removeAll();
        questionContainer.revalidate();
        questionContainer.repaint();
    }
    
    private void showGUI(){
        String ma[]={"A","B","C","D"};
        StringBuilder result = new StringBuilder();
        for(Question q: questionsList){
            result.append(q.toString());
        }
        JOptionPane.showMessageDialog(this, "Dữ liệu câu hỏi:\n" + result.toString());
        
    }

 
    public static void main(String[] args) {
        JFrame f = new JFrame();
        f.setSize(500, 500);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        QuestionGUI pn = new QuestionGUI();
        f.add(pn);
        f.setVisible(true);
    }
}
