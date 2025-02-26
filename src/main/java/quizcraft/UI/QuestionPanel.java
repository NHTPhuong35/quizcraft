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
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.net.URL;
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
import javax.swing.filechooser.FileNameExtensionFilter;
import quizcraft.BLL.Answer;
import quizcraft.BLL.Question;

/**
 *
 * @author ADMIN
 */
public class QuestionPanel extends JPanel {
    private JPanel pnToolbar;
    private JLabel lblID;
    private JButton btnImageQuestion, btnLevel, btnDelete;
    private JPopupMenu popupLevel; //menu chọn level
    
    private JTextArea txtQuestion;
    private JLabel lblQuestionImage; //Hiển thị ảnh câu hỏi
    
    private JTextArea[] txtAnswers;
    private JRadioButton[] radioButtons;
    private ButtonGroup group;
    private JLabel[] lblAnswerImages; //Hiển thị ảnh các câu trả lời
    private JButton[] btnImageAnswers; //các nút chọn ảnh câu trả lời   
    
    //Câu giá trị không đổi
    private final int numAnswer = 5; //số câu trả lời tối đa của mỗi câu hỏi
    private String ma[]={"A","B","C","D","E"}; 
    private String[] choices = {"Dễ", "Trung bình", "Khó"}; //level câu hỏi
    
    private String imQuestion; //Lưu ảnh câu hỏi
    private  String[] imAnswers = new String[numAnswer]; // Lưu ảnh câu trả lời
    
    private QuestionGUI parent; //container chứa các câu hỏi

    public QuestionPanel(QuestionGUI parent) {
        this.parent = parent;   
        init();
    }

    public QuestionPanel() {
        init();
    }
       
    public void init(){
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        pnToolbar = new JPanel();
        pnToolbar.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));

        lblID = new JLabel("Câu 1.");
        
        //khung hiển thị ảnh câu hỏi
        lblQuestionImage = new JLabel();
        lblQuestionImage.setPreferredSize(new Dimension(150, 100));
        lblQuestionImage.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        lblQuestionImage.setHorizontalAlignment(JLabel.CENTER);

        // Chọn ảnh câu hỏi
        btnImageQuestion = createImageButton();
        btnImageQuestion.addActionListener(e -> chooseImage(lblQuestionImage)); // Thêm sự kiện chọn ảnh

        // Nút chọn độ khó
        ImageIcon iconLevel = new ImageIcon(getClass().getResource("/images/tag.png")); // Cập nhật đường dẫn
        Image imLevel = iconLevel.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        iconLevel = new ImageIcon(imLevel);
        btnLevel = new JButton(iconLevel);
        btnLevel.setPreferredSize(new Dimension(45, 25));
        btnLevel.setBackground(Color.WHITE);
        btnLevel.setOpaque(true);
        btnLevel.setFocusPainted(false);
        btnLevel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Tạo menu popup
        popupLevel = new JPopupMenu();
        
        for (String choice : choices) {
            JMenuItem item = new JMenuItem(choice);
            item.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    btnLevel.setText(choice); // Đổi tên nút theo lựa chọn
                    btnLevel.setPreferredSize(new Dimension(100, 25));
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
        btnDelete.setPreferredSize(new Dimension(45,25));
        btnDelete.setBackground(Color.WHITE);
        btnDelete.setOpaque(true);
        btnDelete.setFocusPainted(false);
        btnDelete.addActionListener(e -> parent.removeQuestionPanel(this));
        
        pnToolbar.add(lblID);
        pnToolbar.add(btnImageQuestion);
        pnToolbar.add(btnLevel);
        pnToolbar.add(btnDelete);

        //Cau hoi
        JPanel pnQuestion = new JPanel(new BorderLayout());
        txtQuestion = new JTextArea(2, 30);
        txtQuestion.setLineWrap(true); // Xuống dòng tự động
        txtQuestion.setWrapStyleWord(true); // Xuống dòng theo từ
        txtQuestion.setBorder(BorderFactory.createTitledBorder("Câu hỏi"));
        JScrollPane QuestionScrollPane = new JScrollPane(txtQuestion); // Cuộn nếu văn bản dài
        
        pnQuestion.add(lblQuestionImage, BorderLayout.WEST);
        pnQuestion.add(QuestionScrollPane, BorderLayout.CENTER);
//        pnQuestion.add(pnToolbar,BorderLayout.NORTH);
       
        //dap an
        JPanel pnAnswer = new JPanel(new GridLayout(numAnswer, 1, 5, 5));
        txtAnswers = new JTextArea[numAnswer];
        lblAnswerImages = new JLabel[numAnswer];
        btnImageAnswers = new JButton[numAnswer];
        radioButtons = new JRadioButton[numAnswer];
        group = new ButtonGroup(); //group button để chọn 1 dáp án
       
        for (int i = 0; i < numAnswer; i++) {
            JPanel singleAnswerPanel = new JPanel(new BorderLayout(10,10));
            
            lblAnswerImages[i] = new JLabel();
            lblAnswerImages[i].setPreferredSize(new Dimension(80, 80));
            lblAnswerImages[i].setBorder(BorderFactory.createLineBorder(Color.BLACK));
            lblAnswerImages[i].setHorizontalAlignment(JLabel.CENTER);
            
            btnImageAnswers[i] = createImageButton();
            int index = i;
            btnImageAnswers[i].addActionListener(e -> chooseImage(lblAnswerImages[index]));
            
            txtAnswers[i] = new JTextArea(1, 25);
            txtAnswers[i].setBorder(BorderFactory.createTitledBorder(ma[i]));
            txtAnswers[i].setLineWrap(true); // Xuống dòng tự động
            txtAnswers[i].setWrapStyleWord(true); // Xuống dòng theo từ
            JScrollPane answerScrollPane = new JScrollPane(txtAnswers[i]); // Cuộn nếu văn bản dài
            
            radioButtons[i] = new JRadioButton();
            group.add(radioButtons[i]);

            JPanel leftPanel = new JPanel(new BorderLayout());
            leftPanel.add(radioButtons[i], BorderLayout.WEST);
            leftPanel.add(lblAnswerImages[i], BorderLayout.CENTER);
            leftPanel.add(btnImageAnswers[i], BorderLayout.EAST);
            
            singleAnswerPanel.add(answerScrollPane, BorderLayout.CENTER);
            singleAnswerPanel.add(leftPanel, BorderLayout.WEST);
            pnAnswer.add(singleAnswerPanel);
        }
        radioButtons[0].setSelected(true);

        add(pnToolbar, BorderLayout.NORTH);
        add(pnQuestion,BorderLayout.CENTER);
        add(pnAnswer,BorderLayout.SOUTH);
    }
    
    private JButton createImageButton(){
        JButton btn = new JButton();
        btn.setBackground(Color.WHITE);
        btn.setOpaque(true);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(45,25));
        
        // Kiểm tra và load ảnh
        ImageIcon icon = new ImageIcon(getClass().getResource("/images/img.png")); // Cập nhật đường dẫn
        Image iconImage = icon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        btn.setIcon(new ImageIcon(iconImage));
        
        return btn;
    }
    
    private void chooseImage(JLabel label) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "png", "gif"));

        int result = fileChooser.showOpenDialog(null);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            ImageIcon icon = new ImageIcon(selectedFile.getAbsolutePath());
            Image img = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
            label.setIcon(new ImageIcon(img)); // Cập nhật ảnh vào JLabel
            if (label == lblQuestionImage) {
                imQuestion = (String)selectedFile.getName();
            } else {
                for (int i = 0; i < lblAnswerImages.length; i++) {
                    if (label == lblAnswerImages[i]) {
                        imAnswers[i] = selectedFile.getName();
                        break;
                    }
                }
            }

        }
    }
    

    // Lấy nội dung câu hỏi
    public String getQuestion() {
        return txtQuestion.getText().trim();
    }

    // Lấy nội dung 5 đáp án
    public String[] getAnswers() {
        String[] answers = new String[numAnswer];
        for (int i = 0; i < numAnswer; i++) {
            answers[i] = txtAnswers[i].getText().trim();
        }
        return answers;
    }

    // Lấy đáp án đúng
    public int getCorrectAnswerIndex() {
        for (int i = 0; i < numAnswer; i++) {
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

    public String[] getImAnswers() {
        return imAnswers;
    }

    public void setQuestionID(int id) {
        lblID.setText("Câu " + id + ".");     
    }
          
    public void setDataQuestion(Question question){
        setQuestionID(question.getqID());
        btnLevel.setText(question.getqLevel());
        btnLevel.setPreferredSize(new Dimension(100, 25));
        btnLevel.setIcon(null);
        
        //ảnh câu hỏi nếu có
        if(question.getqPictures() != null && !question.getqPictures().trim().isEmpty() && !question.getqPictures().equalsIgnoreCase("null")){
            URL imageUrl = getClass().getResource("/images/"+ question.getqPictures());
            if (imageUrl != null) { 
                ImageIcon icon = new ImageIcon(imageUrl);
                Image iconImage = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
                lblQuestionImage.setIcon(new ImageIcon(iconImage));
            } else {
                System.out.println("Không tìm thấy ảnh: " + question.getqPictures());
            }
        }

        //Nội dung câu hỏi
        txtQuestion.setText(question.getqContent());
        
        for(int i=0; i<question.getAwList().size(); i++){
            String imAnswer = question.getAwList().get(i).getAwPictures();
            if(imAnswer != null && !imAnswer.trim().isEmpty() && !imAnswer.equalsIgnoreCase("null")){
                URL answerImageUrl = getClass().getResource("/images/" + imAnswer);
                if (answerImageUrl != null) {
                    ImageIcon iconAnswer = new ImageIcon(answerImageUrl);
                    Image iconImageAnswer = iconAnswer.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
                    lblAnswerImages[i].setIcon(new ImageIcon(iconImageAnswer));
                } else {
                    System.out.println("Không tìm thấy ảnh đáp án: " + imAnswer);
                }
            }
            
            txtAnswers[i].setText(question.getAwList().get(i).getAwContent());

            if(question.getAwList().get(i).getIsRight() == 1){
                radioButtons[i].setSelected(true);
            }
        }
        
        int n = question.getAwList().size();
        while(n < numAnswer){
            radioButtons[n].setVisible(false);
            lblAnswerImages[n].setVisible(false);
            btnImageAnswers[n].setVisible(false);
            txtAnswers[n].setVisible(false);
            n++;
        }
        
        setGUIQuestion();
    }
    
    public void setGUIQuestion(){
        txtQuestion.setEditable(false);
        for (JTextArea txtAnswer : txtAnswers) {
            txtAnswer.setEditable(false);
        }

        btnImageQuestion.setEnabled(false);
        for (JButton btnImageAnswer : btnImageAnswers) {
            btnImageAnswer.setEnabled(false);
        }
        
        btnLevel.setEnabled(false);

        for (JRadioButton radioButton : radioButtons) {
            radioButton.setEnabled(false);
        }

        btnDelete.setVisible(false);
    }
    
    
    
    public static void main(String[] args) {
        JFrame f = new JFrame();
        f.setSize(500, 500);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        QuestionPanel pn = new QuestionPanel();
        f.add(pn);
        f.setVisible(true);
    }
}
