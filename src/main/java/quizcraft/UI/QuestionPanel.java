/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 *
 * @author ADMIN
 */
public class QuestionPanel extends JPanel {
    private JTextArea txtQuestion;
    private JTextArea[] txtAnswers;
    private JRadioButton[] radioButtons;
    private ButtonGroup group;
    private JPanel pnToolbar;
    private JButton btnImageQuestion, btnLevel, btnDelete;
    private JPopupMenu popupLevel;
    private String imQuestion;
    private ArrayList<String> imAnswers;
    private JLabel lblID;

    public QuestionPanel(QuestionGUI parent) {
        setLayout(new GridLayout(2, 1));
        
        pnToolbar = new JPanel();
        pnToolbar.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));

        lblID = new JLabel("Câu 1.");

        // Chọn ảnh câu hỏi
        btnImageQuestion = new JButton();
        btnImageQuestion.setBackground(Color.WHITE);
        btnImageQuestion.setOpaque(true);
        btnImageQuestion.setFocusPainted(false);
        btnImageQuestion.setCursor(new Cursor(Cursor.HAND_CURSOR));
        

        // Kiểm tra và load ảnh
        ImageIcon icon = new ImageIcon(getClass().getResource("/images/img.png")); // Cập nhật đường dẫn
        Image iconImage = icon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        btnImageQuestion.setIcon(new ImageIcon(iconImage));
        btnImageQuestion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setAcceptAllFileFilterUsed(false);
                fileChooser.addChoosableFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Image Files", "jpg", "png", "gif"));

                int result = fileChooser.showOpenDialog(null);
                if (result == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    imQuestion = (String)selectedFile.getName();
                }
            }
        });
     

        // Nút chọn độ khó
        ImageIcon iconLevel = new ImageIcon(getClass().getResource("/images/tag.png")); // Cập nhật đường dẫn
        Image imLevel = iconLevel.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        iconLevel = new ImageIcon(imLevel);
        btnLevel = new JButton(iconLevel);
        btnLevel.setBackground(Color.WHITE);
        btnLevel.setOpaque(true);
        btnLevel.setFocusPainted(false);
        btnLevel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        

        // Tạo menu popup
        popupLevel = new JPopupMenu();
        String[] choices = {"Dễ", "Trung bình", "Khó"};
        for (String choice : choices) {
            JMenuItem item = new JMenuItem(choice);
            item.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    btnLevel.setText(choice); // Đổi tên nút theo lựa chọn
                    btnLevel.setIcon(null);
                }
            });
            popupLevel.add(item);
        }

        // Hiển thị menu khi nhấn vào btnLevel
        btnLevel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                popupLevel.show(btnLevel, 0, btnLevel.getHeight());
            }
        });

        btnDelete = new JButton("X");
        btnDelete.setBackground(Color.WHITE);
        btnDelete.setOpaque(true);
        btnDelete.setFocusPainted(false);
        btnDelete.addActionListener(e -> parent.removeQuestionPanel(this));

        pnToolbar.add(lblID);
        pnToolbar.add(btnImageQuestion);
        pnToolbar.add(btnLevel);
        pnToolbar.add(btnDelete);

        //Cau hoi
        txtQuestion = new JTextArea(2, 30);
        txtQuestion.setLineWrap(true); // Xuống dòng tự động
        txtQuestion.setWrapStyleWord(true); // Xuống dòng theo từ
        JScrollPane QuestionScrollPane = new JScrollPane(txtQuestion); // Cuộn nếu văn bản dài
        txtQuestion.setBorder(BorderFactory.createTitledBorder("Câu hỏi"));
        
        JPanel toolbarQuestion = new JPanel();
        toolbarQuestion.setLayout(new BorderLayout());
        toolbarQuestion.add(pnToolbar,BorderLayout.NORTH);
        toolbarQuestion.add(txtQuestion,BorderLayout.CENTER);
        add(toolbarQuestion);

        //dap an
        txtAnswers = new JTextArea[4];
        radioButtons = new JRadioButton[4];
        group = new ButtonGroup(); //group button để chọn 1 dáp án
        JPanel answerPanel = new JPanel(new GridLayout(4, 1));

        String ma[]={"A","B","C","D"};
        for (int i = 0; i < 4; i++) {
            JPanel singleAnswerPanel = new JPanel(new BorderLayout());
            txtAnswers[i] = new JTextArea(1, 25);
            txtAnswers[i].setBorder(BorderFactory.createTitledBorder(ma[i]));
            txtAnswers[i].setLineWrap(true); // Xuống dòng tự động
            txtAnswers[i].setWrapStyleWord(true); // Xuống dòng theo từ

            radioButtons[i] = new JRadioButton();
            group.add(radioButtons[i]);

            singleAnswerPanel.add(txtAnswers[i], BorderLayout.CENTER);
            singleAnswerPanel.add(radioButtons[i], BorderLayout.WEST);
            answerPanel.add(singleAnswerPanel);
        }

        add(answerPanel);
    }

    // Lấy nội dung câu hỏi
    public String getQuestion() {
        return txtQuestion.getText().trim();
    }

    // Lấy nội dung 4 đáp án
    public String[] getAnswers() {
        String[] answers = new String[4];
        for (int i = 0; i < 4; i++) {
            answers[i] = txtAnswers[i].getText().trim();
        }
        return answers;
    }

    // Lấy đáp án đúng
    public int getCorrectAnswerIndex() {
        for (int i = 0; i < 4; i++) {
            if (radioButtons[i].isSelected()) {
                return i;
            }
        }
        return -1; // Nếu không chọn đáp án nào
    }
    
    public String getLevel(){
        String level = btnLevel.getText();
        return level;      
    }

    public String getImQuestion() {
        return imQuestion;
    }

    public ArrayList<String> getImAnswers() {
        return imAnswers;
    }

    public int getQuestionID() {
        String text = lblID.getText();
        int number = Integer.parseInt(text.replaceAll("\\D+", "")); // Loại bỏ tất cả ký tự không phải số
        return number;
    }

    public void setQuestionID(int id) {
        lblID.setText("Câu " + id + ".");
        
    }
       
    
    
    public static void main(String[] args) {
        JFrame f = new JFrame();
        f.setSize(500, 500);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

//        QuestionPanel pn = new QuestionPanel();
//        f.add(pn);
        f.setVisible(true);
    }
}
