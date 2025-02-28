/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import com.toedter.calendar.JCalendar;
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
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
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
    private JMenuItem easyItem, mediumItem, difItem;
    private JComboBox<String> cbxAnswerFormat;

    private JPanel pnQA;

    private JPanel pnQuestion;
    private JTextArea txtQuestion;
    private JLabel lblQuestionImage; //Hiển thị ảnh câu hỏi

    private JPanel pnAnswer;
    private JScrollPane answerScrollPane;
    private JTextArea[] txtAnswers;
    private JRadioButton[] radioButtons;
    private ButtonGroup group;
    private JLabel[] lblAnswerImages; //Hiển thị ảnh các câu trả lời
    private JButton[] btnImageAnswers; //các nút chọn ảnh câu trả lời   

    //Câu giá trị không đổi
    private final int numAnswer = 5; //số câu trả lời tối đa của mỗi câu hỏi
    private String ma[] = {"A", "B", "C", "D", "E"};
    private String[] choices = {"Dễ", "Trung bình", "Khó"}; //level câu hỏi

    private String imQuestion; //Lưu ảnh câu hỏi
    private String[] imAnswers = new String[numAnswer]; // Lưu ảnh câu trả lời

    private QuestionGUI parent; //container chứa các câu hỏi

    private Question question = new Question();
    private boolean isText = true;

    public QuestionPanel(QuestionGUI parent) {
        this.parent = parent;
        init(numAnswer);
    }

    public QuestionPanel() {
        init(numAnswer);
    }

    public QuestionPanel(Question question) {
        if (question.getAwList() != null && !question.getAwList().isEmpty()) {
            String content = question.getAwList().get(0).getAwContent();
            if (content == null || content.trim().isEmpty()) {  // Kiểm tra null và rỗng
                System.out.println("rong");
                isText = false;
            }
        }

        init(question.getAwList().size());
        setDataQuestion(question);
    }

    public void init(int numAnswer) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        pnToolbar = new JPanel();
        pnToolbar.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));

        lblID = new JLabel("Câu 1.");

        //khung hiển thị ảnh câu hỏi
        lblQuestionImage = new JLabel();
        lblQuestionImage.setPreferredSize(new Dimension(300, 100));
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

        easyItem = new JMenuItem(choices[0]);
        mediumItem = new JMenuItem(choices[1]);
        difItem = new JMenuItem(choices[2]);

        popupLevel.add(easyItem);
        popupLevel.add(mediumItem);
        popupLevel.add(difItem);

        // Thêm sự kiện khi click
        easyItem.addActionListener(e -> handleLevelSelection(choices[0]));
        mediumItem.addActionListener(e -> handleLevelSelection(choices[1]));
        difItem.addActionListener(e -> handleLevelSelection(choices[2]));

        // Hiển thị menu khi nhấn vào btnLevel
        btnLevel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                popupLevel.show(btnLevel, e.getX(), e.getY());
            }
        });

        //Combobox chọn dạng đáp án (chữ/hình)
        cbxAnswerFormat = new JComboBox<>();
        cbxAnswerFormat.addItem("Đáp án chữ");
        cbxAnswerFormat.addItem("Đáp án hình");

        if (isText) {
            cbxAnswerFormat.setSelectedItem("Đáp án chữ");
        } else {
            cbxAnswerFormat.setSelectedItem("Đáp án hình");
        }

        cbxAnswerFormat.setPreferredSize(new Dimension(100, 25));
        cbxAnswerFormat.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selected = (String) cbxAnswerFormat.getSelectedItem();
                if (!selected.equals("")) {
                    answerScrollPane.getViewport().remove(pnAnswer);

                    if (selected.equals("Đáp án chữ")) {
                        pnAnswer = createTextAnswerPanel(numAnswer);
                    } else {
                        pnAnswer = createImageAnswerPanel(numAnswer);
                    }

                    answerScrollPane.setViewportView(pnAnswer);
                    answerScrollPane.revalidate();
                    answerScrollPane.repaint();
                }
            }
        });

        btnDelete = new JButton("X");
        btnDelete.setPreferredSize(new Dimension(45, 25));
        btnDelete.setBackground(Color.WHITE);
        btnDelete.setOpaque(true);
        btnDelete.setFocusPainted(false);
        btnDelete.addActionListener(e -> parent.removeQuestionPanel(this));

        pnToolbar.add(lblID);
        pnToolbar.add(btnImageQuestion);
        pnToolbar.add(btnLevel);
        pnToolbar.add(cbxAnswerFormat);
        pnToolbar.add(btnDelete);

        pnQA = new JPanel();
        pnQA.setLayout(new BoxLayout(pnQA, BoxLayout.Y_AXIS));
        //Cau hoi
        pnQuestion = new JPanel(new BorderLayout());
        pnQuestion.setMinimumSize(new Dimension(500, 200));
        pnQuestion.setPreferredSize(new Dimension(800, 150));
        pnQuestion.setMaximumSize(new Dimension(1500, 400));
        txtQuestion = new JTextArea(3, 30);
        txtQuestion.setLineWrap(true); // Xuống dòng tự động
        txtQuestion.setWrapStyleWord(true); // Xuống dòng theo từ
        txtQuestion.setBorder(BorderFactory.createTitledBorder("Câu hỏi"));
        JScrollPane QuestionScrollPane = new JScrollPane(txtQuestion); // Cuộn nếu văn bản dài

//        pnQuestion.add(lblQuestionImage, BorderLayout.WEST);
        pnQuestion.add(QuestionScrollPane, BorderLayout.CENTER);

        //dap an
        if (cbxAnswerFormat.getSelectedItem().equals("Đáp án chữ")) {
            pnAnswer = createTextAnswerPanel(numAnswer);
        } else {
            pnAnswer = createImageAnswerPanel(numAnswer);
        }

        answerScrollPane = new JScrollPane(pnAnswer);

        pnQA.add(pnQuestion);
        pnQA.add(Box.createVerticalStrut(10));
        pnQA.add(answerScrollPane);
        add(pnToolbar, BorderLayout.NORTH);
        add(pnQA, BorderLayout.CENTER);
//        add(pnAnswer, BorderLayout.SOUTH);
    }

    // Hàm xử lý khi chọn level
    private void handleLevelSelection(String level) {
        btnLevel.setText(level); // Đổi tên nút theo lựa chọn
        btnLevel.setPreferredSize(new Dimension(100, 25));
        btnLevel.setIcon(null);
    }

    // Tạo panel cho đáp án chữ
    private JPanel createTextAnswerPanel(int numAnswer) {
        JPanel pn = new JPanel();
        pn.setLayout(new BoxLayout(pn, BoxLayout.Y_AXIS));

        // Khởi tạo mảng chứa dữ liệu
        txtAnswers = new JTextArea[numAnswer];
        radioButtons = new JRadioButton[numAnswer];
        group = new ButtonGroup();

        for (int i = 0; i < numAnswer; i++) {
            JPanel singleAnswerPanel = new JPanel(new BorderLayout(10, 10));

            radioButtons[i] = new JRadioButton();
            group.add(radioButtons[i]);

            txtAnswers[i] = new JTextArea(2, 25);
            txtAnswers[i].setBorder(BorderFactory.createTitledBorder("Đáp án " + (i + 1)));
            txtAnswers[i].setLineWrap(true);
            txtAnswers[i].setWrapStyleWord(true);
            JScrollPane scrollPane = new JScrollPane(txtAnswers[i]);

            JPanel panel = new JPanel(new BorderLayout());
            panel.add(scrollPane, BorderLayout.CENTER);

            singleAnswerPanel.add(radioButtons[i], BorderLayout.WEST);
            singleAnswerPanel.add(panel, BorderLayout.CENTER);

            pn.add(singleAnswerPanel);
            pn.add(Box.createVerticalStrut(10));
        }

        radioButtons[0].setSelected(true);
        return pn;
    }

    // Tạo panel cho đáp án hình
    private JPanel createImageAnswerPanel(int numAnswer) {
        JPanel pn = new JPanel();
        pn.setLayout(new GridLayout(0, 2, 5, 5));

        radioButtons = new JRadioButton[numAnswer];
        group = new ButtonGroup();

        lblAnswerImages = new JLabel[numAnswer];
        btnImageAnswers = new JButton[numAnswer];

        for (int i = 0; i < numAnswer; i++) {
            JPanel singleAnswerPanel = new JPanel(new BorderLayout(10, 10));

            radioButtons[i] = new JRadioButton();
            group.add(radioButtons[i]);

            singleAnswerPanel.setLayout(new BoxLayout(singleAnswerPanel, BoxLayout.X_AXIS));
            singleAnswerPanel.setAlignmentX(LEFT_ALIGNMENT);
            singleAnswerPanel.setMinimumSize(new Dimension(80, 80));
            singleAnswerPanel.setPreferredSize(new Dimension(200, 150));
            singleAnswerPanel.setMaximumSize(new Dimension(300, 250));

            lblAnswerImages[i] = new JLabel();
            lblAnswerImages[i].setPreferredSize(new Dimension(100, 100));
            lblAnswerImages[i].setBorder(BorderFactory.createLineBorder(Color.BLACK));
            lblAnswerImages[i].setHorizontalAlignment(JLabel.CENTER);

            btnImageAnswers[i] = createImageButton();
            int index = i; // Tạo biến cố định để tránh lỗi lambda
            btnImageAnswers[i].addActionListener(e -> chooseImage(lblAnswerImages[index]));

            JPanel panel = new JPanel(new BorderLayout());
            panel.add(lblAnswerImages[i], BorderLayout.CENTER);
            panel.add(btnImageAnswers[i], BorderLayout.EAST);

            singleAnswerPanel.add(radioButtons[i]);
            singleAnswerPanel.add(panel);

            pn.add(singleAnswerPanel);
        }

        radioButtons[0].setSelected(true);
        return pn;
    }

    private JButton createImageButton() {
        JButton btn = new JButton();
        btn.setBackground(Color.WHITE);
        btn.setOpaque(true);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(45, 25));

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
            Image img = icon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH);
            label.setIcon(new ImageIcon(img)); // Cập nhật ảnh vào JLabel
            if (label == lblQuestionImage) {
                imQuestion = (String) selectedFile.getName();

                pnQuestion.add(lblQuestionImage, BorderLayout.WEST);
                pnQuestion.revalidate();
                pnQuestion.repaint();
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

    // Lấy nội dung 5 đáp án
    public ArrayList<String> getAnswers() {
        ArrayList<String> answers = new ArrayList<>();

        // Kiểm tra null trước khi truy cập mảng
        if (txtAnswers != null && txtAnswers.length > 0) {
            for (int i = 0; i < numAnswer && i < txtAnswers.length; i++) {
                String answer = txtAnswers[i].getText().trim();
                if (!answer.isEmpty()) { // Kiểm tra chuỗi rỗng
                    answers.add(answer);
                }
            }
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

    public ArrayList<String> getImAnswers() {
        ArrayList<String> list = new ArrayList<>();

        // Kiểm tra null trước khi truy cập mảng
        if (imAnswers != null && imAnswers.length > 0) {
            for (int i = 0; i < numAnswer; i++) {            
                if (imAnswers[i] != null && !imAnswers[i].trim().isEmpty()) { // Kiểm tra null và chuỗi rỗng
                    list.add(imAnswers[i]);
                }
            }
        }
        return list;
    }

    public void setQuestionID(int id) {
        lblID.setText("Câu " + id + ".");
    }

    public Question getQuestion() {
        return question;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }

    public boolean checkQuestion() {
        String qContent = txtQuestion.getText();
        String qLevel = btnLevel.getText();
        String format = cbxAnswerFormat.getSelectedItem().toString();

        if (qContent.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Nội dung câu hỏi không được để trống!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if (qLevel.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Hãy chọn độ khó câu hỏi!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        int index = getCorrectAnswerIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(null,
                    "Bạn phải chọn ít nhất một đáp án đúng!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        ArrayList<String> answers = getAnswers();
        ArrayList<String> answersImage = getImAnswers();

        if (answers == null || answersImage == null) {
            JOptionPane.showMessageDialog(null,
                    "Lỗi lấy danh sách câu trả lời!", "Cảnh báo", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        ArrayList<Answer> answersList = new ArrayList<>();

        if (format.equals("Đáp án chữ")) {
            if (answers.size() < 2) {
                JOptionPane.showMessageDialog(null,
                        "Phải có ít nhất 2 câu trả lời", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return false;
            }

            for (int j = 0; j < answers.size(); j++) {
                boolean isCorrect = (index == j);
                Answer a = new Answer(answers.get(j), "", isCorrect ? 1 : 0, 1);
                answersList.add(a);
            }
        } else {
            if (answersImage.size() < 2) {
                JOptionPane.showMessageDialog(null,
                        "Phải có ít nhất 2 hình", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return false;
            }
        
            for (int j = 0; j < answersImage.size(); j++) {
                boolean isCorrect = (index == j);
                Answer a = new Answer("", answersImage.get(j), isCorrect ? 1 : 0, 1);
                answersList.add(a);
            }
        }

        Question q = new Question(qContent, imQuestion, 0, qLevel, 1);
        q.setAwList(answersList);
        System.out.println(q.getAwList().size());
        question = q;

        return true;
    }

    public void setDataQuestion(Question question) {
        setQuestionID(question.getqID());
        btnLevel.setText(question.getqLevel());
        btnLevel.setPreferredSize(new Dimension(100, 25));
        btnLevel.setIcon(null);

        //ảnh câu hỏi nếu có
        if (question.getqPictures() != null && !question.getqPictures().trim().isEmpty() && !question.getqPictures().equalsIgnoreCase("null")) {
            URL imageUrl = getClass().getResource("/images/" + question.getqPictures());
            if (imageUrl != null) {
                ImageIcon icon = new ImageIcon(imageUrl);
                Image iconImage = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
                lblQuestionImage.setIcon(new ImageIcon(iconImage));

                pnQuestion.add(lblQuestionImage, BorderLayout.WEST);
                pnQuestion.revalidate();
                pnQuestion.repaint();
            } else {
                System.out.println("Không tìm thấy ảnh: " + question.getqPictures());
                pnQuestion.remove(lblQuestionImage);
                pnQuestion.revalidate();
                pnQuestion.repaint();
            }
        }

        //Nội dung câu hỏi
        txtQuestion.setText(question.getqContent());

        if (isText) {
            for (int i = 0; i < question.getAwList().size(); i++) {
                txtAnswers[i].setText(question.getAwList().get(i).getAwContent());

                if (question.getAwList().get(i).getIsRight() == 1) {
                    radioButtons[i].setSelected(true);
                }
            }
        } else {
            for (int i = 0; i < question.getAwList().size(); i++) {
                String imAnswer = question.getAwList().get(i).getAwPictures();
                if (imAnswer != null && !imAnswer.trim().isEmpty() && !imAnswer.equalsIgnoreCase("null")) {
                    URL answerImageUrl = getClass().getResource("/images/" + imAnswer);
                    if (answerImageUrl != null) {
                        ImageIcon iconAnswer = new ImageIcon(answerImageUrl);
                        Image iconImageAnswer = iconAnswer.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
                        lblAnswerImages[i].setIcon(new ImageIcon(iconImageAnswer));
                    } else {
                        System.out.println("Không tìm thấy ảnh đáp án: " + imAnswer);
                    }
                }

            }
        }

        setGUIQuestion();
    }

    public void setGUIQuestion() {
        txtQuestion.setEditable(false);
        btnImageQuestion.setEnabled(false);
        btnLevel.setEnabled(false);
        popupLevel.setVisible(false);

        easyItem.setVisible(false);
        mediumItem.setVisible(false);
        difItem.setVisible(false);

        btnDelete.setVisible(false);
        cbxAnswerFormat.setEnabled(false);

        for (JRadioButton radioButton : radioButtons) {
            radioButton.setEnabled(false);
        }

        if (isText) {
            for (JTextArea txtAnswer : txtAnswers) {
                txtAnswer.setEditable(false);
            }
        } else {
            for (JButton btnImageAnswer : btnImageAnswers) {
                btnImageAnswer.setEnabled(false);
            }
        }

    }

    public static void main(String[] args) {
        JFrame f = new JFrame();
        f.setSize(700, 700);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        // Tạo danh sách đáp án
        ArrayList<Answer> awList = new ArrayList<>();
        awList.add(new Answer("fffff", "", 0, 1));  // ID sẽ tự tạo
        awList.add(new Answer("s", "", 0, 1));
        awList.add(new Answer("d", "", 0, 1));
        awList.add(new Answer("c", "", 1, 1));

        // Tạo câu hỏi (qID tự động sinh)
        Question ques = new Question(1, "What do you do?11111", "", 1, "Khó", 1, awList);

        QuestionPanel pn = new QuestionPanel();
        if (!ques.getAwList().isEmpty()) {
            System.out.println(ques.getAwList().get(0).getAwPictures());
        }

        f.add(pn);
        f.setVisible(true);
    }
}
