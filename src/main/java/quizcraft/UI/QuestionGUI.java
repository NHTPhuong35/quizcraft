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
import quizcraft.BLL.Answer;
import quizcraft.BLL.Question;

public class QuestionGUI extends JFrame {

    private JPanel questionContainer; // Chứa danh sách các câu hỏi
    private JScrollPane scrollPane;
    private JButton btnAddQuestion, btnSave;
    private ArrayList<QuestionPanel> questionPanels = new ArrayList<>();
    private JPanel pnHeader;

    private ArrayList<Question> questionsList;
    private TopicGUI parentTopic;

    public QuestionGUI(TopicGUI parentTopic) {
        this.parentTopic = parentTopic;
        init();
    }

    public QuestionGUI() {
        init();
    }
    

    public ArrayList<Question> getQuestionsList() {
        if (questionsList == null) {
            questionsList = new ArrayList<>();
        }
        return questionsList;
    }

    public void setQuestionsList(ArrayList<Question> questionsList) {
        this.questionsList = questionsList;
    }

    public void init() {
        this.setTitle("Nhập câu hỏi trắc nghiệm");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setSize(700, 700);
        this.setLayout(new BorderLayout());

        // Panel chứa danh sách câu hỏi
        questionContainer = new JPanel();
        questionContainer.setLayout(new BoxLayout(questionContainer, BoxLayout.Y_AXIS));

        scrollPane = new JScrollPane(questionContainer);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        // Panel điều khiển
        JPanel controlPanel = new JPanel();
        btnAddQuestion = new JButton("Thêm câu hỏi");
        btnSave = new JButton("Lưu câu hỏi");

        btnAddQuestion.addActionListener(e -> addNewQuestion());
        btnSave.addActionListener(e -> saveQuestions());

        controlPanel.add(btnAddQuestion);
        controlPanel.add(btnSave);

        add(controlPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
        setLocationRelativeTo(null);
    }

    // Thêm một câu hỏi mới vào danh sách
    private void addNewQuestion() {
        QuestionPanel qp = new QuestionPanel(this);
        qp.setPreferredSize(new Dimension(600,600));
        qp.setQuestionID(questionPanels.size() + 1);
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

            if (qp.checkQuestion()) {
                Question q = qp.getQuestion();
                if (q != null) {
                    questionsList.add(q);
                }
            } else {
                // Nếu có câu hỏi không hợp lệ, không đóng cửa sổ
                return;
            }
        }

        // Gửi danh sách câu hỏi về TopicGUI nếu có ít nhất một câu hỏi hợp lệ
        if (!questionsList.isEmpty() && parentTopic != null) {
            parentTopic.createQuestion(questionsList);
        }

        // Chỉ đóng cửa sổ sau khi lưu xong toàn bộ câu hỏi hợp lệ
        this.dispose();

    }

    private void showGUI() {
        String ma[] = {"A", "B", "C", "D"};
        StringBuilder result = new StringBuilder();
        for (Question q : questionsList) {
            result.append(q.toString());
        }
        JOptionPane.showMessageDialog(this, "Dữ liệu câu hỏi:\n" + result.toString());

    }
    
    public static void main(String[] args) {
        QuestionGUI t = new QuestionGUI();
    }

}
