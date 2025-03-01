/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.net.URL;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import quizcraft.BLL.Answer;
import quizcraft.BLL.Question;
import quizcraft.BLL.QuestionBLL;

public class ShowExamGUI extends JFrame {

    private JPanel pnHeader, pnMain, pnQuestion;
    private JLabel lbTestTitle, lbTime;
    private ArrayList<Question> questionList;
    private String ids = "";
    private int status;
    private int time;

    public ShowExamGUI(String title, int time, String ids, int status) {
        this.ids = ids;
        this.status = status;
        this.time = time;
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        pnHeader = new JPanel(new BorderLayout());
        pnHeader.setBackground(Color.WHITE);
        pnHeader.setBackground(Color.decode("#F7F0F2"));
        pnHeader.setBorder(new EmptyBorder(10, 10, 10, 10));

        QuestionBLL bll = new QuestionBLL();
        questionList = bll.getQuestionAnsById(ids);
        pnMain = new JPanel();
        pnMain.setLayout(new BoxLayout(pnMain, BoxLayout.Y_AXIS));
        pnMain.setBackground(Color.WHITE);
        pnMain.setBorder(new EmptyBorder(20, 20, 20, 20));

        add(pnHeader, BorderLayout.NORTH);
        add(new JScrollPane(pnMain), BorderLayout.CENTER);
        setupHeader(title);
        showAllQuestions();
        setVisible(true);
    }

    private JLabel createJlabel(String txt, int fontSize) {
        JLabel lbl = new JLabel(txt);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, fontSize));
        return lbl;
    }

    private void setupHeader(String title) {
        pnHeader.setLayout(new BorderLayout(10, 10));
       

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(Color.decode("#F7F0F2"));

        lbTestTitle = createJlabel(title, 24);
        lbTestTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lbTestTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        lbTime = createJlabel("Thời gian: " + time , 18);
        lbTime.setForeground(Color.RED);
        lbTime.setAlignmentX(Component.LEFT_ALIGNMENT);

        titlePanel.add(lbTestTitle);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(lbTime);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(Color.decode("#F7F0F2"));

        JButton btnPrint = createStyledButton("In", new Color(52, 152, 219));
        JButton btnCancel = createStyledButton("Hủy", new Color(231, 76, 60));

        btnPrint.addActionListener(e -> {
            ExportExam exportExam = new ExportExam();
            exportExam.ExportExamToDocx(title, "19", ids);
            JOptionPane.showMessageDialog(null, "In đề thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        });

        btnCancel.addActionListener(e -> dispose());

        buttonPanel.add(btnPrint);
        buttonPanel.add(btnCancel);

        pnHeader.add(titlePanel, BorderLayout.WEST);

        if (status == 2) {
            pnHeader.add(buttonPanel, BorderLayout.EAST);
        }
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);
        button.setBorderPainted(false);

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });

        return button;
    }

    private void showAllQuestions() {
        for (int i = 0; i < questionList.size(); i++) {
            Question q = questionList.get(i);
            String qLevel = switch (q.getqLevel()) {
                case "easy" ->
                    "Dễ";
                case "medium" ->
                    "Trung bình";
                default ->
                    "Khó";
            };

            JPanel questionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT)); 
            questionPanel.setBackground(Color.WHITE);
            questionPanel.setBorder(new EmptyBorder(10, 0, 5, 0));

            JLabel lbQuestion = new JLabel();
            if (!q.getqContent().equals("")) {
                lbQuestion.setText("Câu " + (i + 1) + ": " + q.getqContent() + " (" + qLevel + ")");
            } else {
                lbQuestion.setText("Câu " + q.getqID() + ": " + " (" + qLevel + ")");
            }

            lbQuestion.setFont(new Font("Segoe UI", Font.PLAIN, 17));
            questionPanel.add(lbQuestion);

            if (q.getqPictures() != null && !q.getqPictures().isEmpty()) {
                String imagePath = "/images/" + q.getqPictures();
                URL imgUrl = getClass().getResource(imagePath);
                if (imgUrl != null) {
                    ImageIcon icon = new ImageIcon(imgUrl);
                    Image img = icon.getImage().getScaledInstance(400, 250, Image.SCALE_SMOOTH);
                    JLabel lbImage = new JLabel(new ImageIcon(img));
                    questionPanel.add(lbImage);
                } else {
                    System.err.println("Không tìm thấy ảnh: " + imagePath);
                }
            }

            JPanel answerPanel = new JPanel(new GridLayout(0, 2, 5, 5)); 
            answerPanel.setBackground(Color.WHITE);
            answerPanel.setBorder(new EmptyBorder(5, 10, 10, 10));

            ButtonGroup answerGroup = new ButtonGroup();
            for (Answer ans : q.getAwList()) {
                JPanel ansPanel = new JPanel();
                ansPanel.setLayout(new BoxLayout(ansPanel, BoxLayout.Y_AXIS));
                ansPanel.setBackground(Color.WHITE);

                JRadioButton rb = new JRadioButton(ans.getAwContent());
                rb.setBackground(Color.WHITE);
                rb.setFont(new Font("Segoe UI", Font.PLAIN, 16));
                answerGroup.add(rb);
                rb.setEnabled(false);
                rb.setAlignmentX(Component.LEFT_ALIGNMENT);
                ansPanel.add(rb);

                if (ans.getAwPictures() != null && !ans.getAwPictures().isEmpty()) {
                    String ansImagePath = "/images/" + ans.getAwPictures();
                    URL ansImgUrl = getClass().getResource(ansImagePath);
                    if (ansImgUrl != null) {
                        ImageIcon ansIcon = new ImageIcon(ansImgUrl);
                        Image ansImg = ansIcon.getImage().getScaledInstance(250, 125, Image.SCALE_SMOOTH);
                        JLabel lbAnsImage = new JLabel(new ImageIcon(ansImg));
                        ansPanel.add(lbAnsImage);
                    } else {
                        System.err.println("Không tìm thấy ảnh đáp án: " + ansImagePath);
                    }
                }
                answerPanel.add(ansPanel);
            }

            pnMain.add(questionPanel);
            pnMain.add(answerPanel);
        }
    }

}

