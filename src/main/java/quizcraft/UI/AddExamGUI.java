/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import com.toedter.calendar.JDateChooser;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import quizcraft.BLL.Exam;
import quizcraft.BLL.ExamBLL;
import quizcraft.BLL.Question;
import quizcraft.BLL.QuestionBLL;
import quizcraft.BLL.Test;
import quizcraft.BLL.TestBLL;
import quizcraft.BLL.Topic;
import quizcraft.BLL.TopicBLL;

public class AddExamGUI extends JFrame {

    private JPanel pnHeader, pnMain;
    private JButton btnClose;

    private JTextField tfTieuDe, tfChuDe, tfSLCauHoi, tfSLDeThi, tfLuotThi, tfDe, tfTB, tfKho;
    private JComboBox<String> cbTGian, cbTrThai;
    private JDateChooser dcNgayThi;
    private JPopupMenu popupMenu;
    private JPanel panelList;
    private Map<Integer, JCheckBox> checkBoxMap;
    private Map<Integer, List<Topic>> topicHierarchy;
    private JButton btnAdd, btnPrint;
    private ExamGUI createExam;

    public AddExamGUI(ExamGUI createExam) {
        this.createExam = createExam;
        setTitle("Bài Thi");
        setSize(450, 600);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setBackground(Color.WHITE);
        setUndecorated(true);

        pnHeader = new JPanel(new BorderLayout());
        pnHeader.setPreferredSize(new Dimension(0, 40));
        pnHeader.setBorder(new EmptyBorder(10, 10, 10, 10));
        pnHeader.setBackground(Color.decode("#70587C"));

        pnMain = new JPanel();
        pnMain.setLayout(new BoxLayout(pnMain, BoxLayout.Y_AXIS));
        pnMain.setBackground(Color.WHITE);
        pnMain.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

        add(pnHeader, BorderLayout.NORTH);
        add(pnMain, BorderLayout.CENTER);
        components();
        setVisible(true);
    }

    private void components() {
        JLabel lblHeader = new JLabel("Tạo đề thi");
        lblHeader.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblHeader.setForeground(Color.WHITE);
        btnClose = new JButton("X");
        btnClose.setBackground(Color.red);
        btnClose.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnClose.addActionListener(e -> handleClose());
        pnHeader.add(lblHeader, BorderLayout.WEST);
        pnHeader.add(btnClose, BorderLayout.EAST);

//        -----------------------------------------------------
        JLabel lblTieuDe = createJlabel("Tên đề thi");
        tfTieuDe = createJTextField(200, 30);
        JPanel pnTieuDe = createJpanel(lblTieuDe, tfTieuDe);

        JLabel lblChuDe = createJlabel("Chủ đề");
        tfChuDe = new JTextField(30);
        tfChuDe.setEditable(false);
        tfChuDe.setBackground(Color.WHITE);
        tfChuDe.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        tfChuDe.setPreferredSize(new Dimension(200, 30));
        tfChuDe.setMinimumSize(new Dimension(200, 30));
        tfChuDe.setMaximumSize(new Dimension(200, 30));
        JPanel pnChuDe = createJpanel(lblChuDe, tfChuDe);

        popupMenu = new JPopupMenu();
        panelList = new JPanel();
        panelList.setLayout(new BoxLayout(panelList, BoxLayout.Y_AXIS));
        checkBoxMap = new HashMap<>();
        topicHierarchy = new TopicBLL().getTopicHierarchy();
        // Lấy danh sách gốc (tpParent = 0)
        List<Topic> rootTopics = topicHierarchy.getOrDefault(0, new ArrayList<>());
        rootTopics.sort(Comparator.comparing(Topic::getTpTitle));

        for (Topic topic : rootTopics) {
            addTopicToPanel(topic, 0);
        }
        popupMenu.add(new JScrollPane(panelList));

        tfChuDe.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                popupMenu.show(tfChuDe, 0, tfChuDe.getHeight());
            }
        });

        JLabel lblTGian = createJlabel("Thời gian");
        String[] timeOptions = {"10 phút", "20 phút", "30 phút", "40 phút", "60 phút", "90 phút"};
        cbTGian = new JComboBox<>(timeOptions);
        cbTGian.setPreferredSize(new Dimension(200, 30));
        JPanel pnTGian = createJpanel(lblTGian, cbTGian);

        JLabel lblSLDeThi = createJlabel("Số lượng đề thi");
        tfSLDeThi = createJTextField(200, 30);
        JPanel pnSLDeThi = createJpanel(lblSLDeThi, tfSLDeThi);

        JLabel lblSLCauHoi = createJlabel("Số lượng câu hỏi");
        tfSLCauHoi = createJTextField(200, 30);
        JPanel pnSLCauHoi = createJpanel(lblSLCauHoi, tfSLCauHoi);

        JLabel lblDe = createJlabel("Dễ");
        tfDe = createJTextField(80, 30);
        JPanel pnDe = createJpanel(lblDe, tfDe);

        JLabel lblTB = createJlabel("Trung bình");
        tfTB = createJTextField(80, 30);
        JPanel pnTB = createJpanel(lblTB, tfTB);

        JLabel lblKho = createJlabel("Khó");
        tfKho = createJTextField(80, 30);
        tfKho.setEditable(false);
        JPanel pnKho = createJpanel(lblKho, tfKho);

        JPanel pnLevel = new JPanel();
        pnLevel.setBackground(Color.WHITE);
        pnLevel.setLayout(new BoxLayout(pnLevel, BoxLayout.X_AXIS));
        pnLevel.add(pnDe);
        pnLevel.add(pnTB);
        pnLevel.add(pnKho);

        JLabel lblNgayThi = createJlabel("Ngày thi");
        dcNgayThi = new JDateChooser();
        dcNgayThi.setDateFormatString("dd-MM-yyyy");
        dcNgayThi.setPreferredSize(new Dimension(200, 30));
        Calendar calendar = Calendar.getInstance();
        Date today = calendar.getTime();
        dcNgayThi.setDate(today);
        dcNgayThi.setMinSelectableDate(today);
        JPanel pnNgayThi = createJpanel(lblNgayThi, dcNgayThi);

        JLabel lblLuotThi = createJlabel("Số lượt thi");
        tfLuotThi = createJTextField(200, 30);
        JPanel pnLuotThi = createJpanel(lblLuotThi, tfLuotThi);

        JLabel lblTrThai = createJlabel("Trạng thái");
        String[] statusOptions = {"Hiển thị", "Ẩn"};
        cbTrThai = new JComboBox<>(statusOptions);
        cbTrThai.setPreferredSize(new Dimension(200, 30));
        JPanel pnTrThai = createJpanel(lblTrThai, cbTrThai);

        Color textColor = Color.decode("#ffffff");
        btnAdd = new JButton("Tạo");
        btnAdd.setPreferredSize(new Dimension(80, 30));
        btnAdd.setMinimumSize(new Dimension(80, 30));
        btnAdd.setMaximumSize(new Dimension(80, 30));
        btnAdd.setBackground(Color.decode("#66A182"));
        btnAdd.setForeground(textColor);
        btnAdd.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnAdd.setBorder(BorderFactory.createLineBorder(Color.decode("#ffffff"), 2));
        btnAdd.addActionListener(e -> handleAdd());

        btnPrint = new JButton("In");
        btnPrint.setMaximumSize(new Dimension(80, 30));
        btnPrint.setPreferredSize(new Dimension(80, 30));
        btnPrint.setMinimumSize(new Dimension(80, 30));
        btnPrint.setBackground(Color.decode("#917BA2"));
        btnPrint.setForeground(textColor);
        btnPrint.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnPrint.setBorder(BorderFactory.createLineBorder(Color.decode("#ffffff"), 2));
        btnPrint.addActionListener(e -> handlePrint());

        JPanel pnBtn = new JPanel();
        pnBtn.setBorder(new EmptyBorder(15, 0, 15, 0));
        pnBtn.setBackground(Color.WHITE);
        pnBtn.setLayout(new BoxLayout(pnBtn, BoxLayout.X_AXIS));
        pnBtn.add(btnAdd);
        pnBtn.add(Box.createRigidArea(new Dimension(10, 0)));
        pnBtn.add(btnPrint);

        DocumentListener listener = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                updateCheck();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateCheck();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updateCheck();
            }
        };

        tfSLCauHoi.getDocument().addDocumentListener(listener);
        tfDe.getDocument().addDocumentListener(listener);
        tfTB.getDocument().addDocumentListener(listener);

        pnMain.add(pnTieuDe);
        pnMain.add(pnChuDe);
        pnMain.add(pnNgayThi);
        pnMain.add(pnTGian);
        pnMain.add(pnSLDeThi);
        pnMain.add(pnSLCauHoi);
        pnMain.add(pnLevel);
        pnMain.add(pnLuotThi);
        pnMain.add(pnTrThai);
        pnMain.add(pnBtn);
    }

    private JLabel createJlabel(String txt) {
        JLabel lbl = new JLabel(txt);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lbl.setPreferredSize(new Dimension(120, 30));
        return lbl;
    }

    private JTextField createJTextField(int width, int height) {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        tf.setPreferredSize(new Dimension(width, height));
        tf.setMaximumSize(new Dimension(width, height));
        tf.setMinimumSize(new Dimension(width, height));
        return tf;
    }

    private JPanel createJpanel(JLabel lbl, JComponent comp) {
        JPanel pn = new JPanel(new GridBagLayout());
        pn.setBorder(new EmptyBorder(5, 10, 0, 10));
        pn.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 0, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        pn.add(lbl, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        pn.add(comp, gbc);

        return pn;
    }

    private void updateCheck() {
        try {
            int slCauHoi = Integer.parseInt(tfSLCauHoi.getText().trim());
            int de = Integer.parseInt(tfDe.getText().trim());
            int tb = Integer.parseInt(tfTB.getText().trim());

            if (de < 0 || tb < 0) {
                JOptionPane.showMessageDialog(null, "Không hợp lệ", "Lỗi", JOptionPane.ERROR_MESSAGE);
                tfDe.setText("");
                tfTB.setText("");
                return;
            }

            if (de > slCauHoi) {
                JOptionPane.showMessageDialog(null, "Số lượng câu dễ phải bé hơn hoặc bằng tổng số câu hỏi", "Lỗi", JOptionPane.ERROR_MESSAGE);
                tfDe.setText("");
                return;
            }

            if (de + tb > slCauHoi) {
                JOptionPane.showMessageDialog(null, "Phải bằng tổng số lượng câu hỏi", "Lỗi", JOptionPane.ERROR_MESSAGE);
                tfTB.setText("");
                return;
            }

            int kho = slCauHoi - (de + tb);
            tfKho.setText(kho < 0 ? "" : String.valueOf(kho));
        } catch (NumberFormatException e) {
            tfKho.setText("");
        }
    }

    private void handleClose() {
        dispose();
    }

    private void addTopicToPanel(Topic topic, int level) {
        JCheckBox checkBox = new JCheckBox(topic.getTpTitle());
        checkBox.setBorder(new EmptyBorder(0, level * 20, 0, 0)); // Lùi vào theo cấp
        checkBoxMap.put(topic.getTpID(), checkBox);
        panelList.add(checkBox);

        checkBox.addActionListener((ActionEvent e) -> {
            boolean isSelected = checkBox.isSelected();
            selectChildren(topic.getTpID(), isSelected);
            updateSelectedText();
        });

        List<Topic> children = topicHierarchy.getOrDefault(topic.getTpID(), new ArrayList<>());
        children.sort(Comparator.comparing(Topic::getTpTitle));
        for (Topic child : children) {
            addTopicToPanel(child, level + 1);
        }
    }

    private void selectChildren(int parentId, boolean isSelected) {
        List<Topic> children = topicHierarchy.getOrDefault(parentId, new ArrayList<>());
        for (Topic child : children) {
            JCheckBox childCheckBox = checkBoxMap.get(child.getTpID());
            if (childCheckBox != null) {
                childCheckBox.setSelected(isSelected);
                selectChildren(child.getTpID(), isSelected);
            }
        }
    }

    public String getSelectedTpIDs() {
        StringBuilder selectedTpIDs = new StringBuilder();
        for (Map.Entry<Integer, JCheckBox> entry : checkBoxMap.entrySet()) {
            if (entry.getValue().isSelected()) {
                if (selectedTpIDs.length() > 0) {
                    selectedTpIDs.append(","); // Thêm dấu "," giữa các phần tử
                }
                selectedTpIDs.append(entry.getKey()); // Thêm TpID
            }
        }
        return selectedTpIDs.toString(); // Trả về chuỗi TpID
    }

    private void updateSelectedText() {
        List<String> selectedItems = new ArrayList<>();
        for (Map.Entry<Integer, JCheckBox> entry : checkBoxMap.entrySet()) {
            if (entry.getValue().isSelected()) {
                selectedItems.add(entry.getValue().getText().strip());
            }
        }
        tfChuDe.setText(String.join(", ", selectedItems));
    }

    private Test getInputData() {
        String testTitle = tfTieuDe.getText().trim();
        String strDe = tfDe.getText().trim();
        String strTB = tfTB.getText().trim();
        String strKho = tfKho.getText().trim();
        String strSLDeThi = tfSLDeThi.getText().trim();
        String strLimit = tfLuotThi.getText().trim();
        String selectedTime = (String) cbTGian.getSelectedItem();
        String strSLCauHoi = tfSLCauHoi.getText().trim();
        String selectedStatus = (String) cbTrThai.getSelectedItem();
        Date selectedDate = dcNgayThi.getDate();

        // Kiểm tra dữ liệu rỗng
        if (testTitle.isEmpty() || strDe.isEmpty() || strTB.isEmpty() || strKho.isEmpty()
                || strSLDeThi.isEmpty() || strLimit.isEmpty() || selectedTime == null
                || strSLCauHoi.isEmpty() || selectedStatus == null || selectedDate == null) {
            JOptionPane.showMessageDialog(null, "Vui lòng nhập đầy đủ thông tin!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        String timeValue = selectedTime.replace(" phút", "");

        try {
            int testTime = Integer.parseInt(timeValue);
            int num_easy = Integer.parseInt(strDe);
            int num_medium = Integer.parseInt(strTB);
            int num_diff = Integer.parseInt(strKho);
            int testLimit = Integer.parseInt(strLimit);
            int quantityQuestion = Integer.parseInt(strSLCauHoi);
            int testStatus = selectedStatus.equals("Hiển thị") ? 1 : 0;

            // Kiểm tra điều kiện hợp lệ
            if (num_easy < 0 || num_medium < 0 || num_diff < 0) {
                JOptionPane.showMessageDialog(null, "Số câu dễ, trung bình, khó phải ít nhất là 1!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return null;
            }
            if (quantityQuestion < 1 || quantityQuestion > 40) {
                JOptionPane.showMessageDialog(null, "Số lượng câu hỏi phải từ 1 đến 40!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return null;
            }
            if (testLimit < 1 || testLimit > 5) {
                JOptionPane.showMessageDialog(null, "Số lượt thi phải từ 1 đến 5!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return null;
            }
            if (quantityQuestion != (num_easy + num_medium + num_diff)) {
                JOptionPane.showMessageDialog(null, "Số lượng câu hỏi phải bằng tổng số câu dễ, trung bình và khó!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return null;
            }

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String date = sdf.format(selectedDate);
            int testID = new TestBLL().getCreateID();

            return new Test(testID, testTitle, testTime, num_easy, num_medium, num_diff, testLimit, java.sql.Date.valueOf(date), testStatus);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Vui lòng nhập số hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    private void processTest(Test test, boolean isPrint) {
        if (test == null) {
            return;
        }
        String tpIDs = getSelectedTpIDs();
        ExamBLL examBLL = new ExamBLL();
        QuestionBLL questionBLL = new QuestionBLL();
        TestBLL testBLL = new TestBLL();
        testBLL.creatTest(test, tpIDs);

        ArrayList<Question> dsQuestion = questionBLL.getListQuestion(tpIDs);
        String testCode = test.getTestID() + "_" + tpIDs;

        for (int i = 0; i < Integer.parseInt(tfSLDeThi.getText().trim()); i++) {
            char idE = (char) ('A' + i);
            String examCode = testCode + idE;
            ArrayList<Question> tmpQuestionList = new ArrayList<>(dsQuestion);
            String questionIDs = questionBLL.randomQuestions(test.getNum_easy(), test.getNum_medium(), test.getNum_diff(), tmpQuestionList);
            Exam exam = new Exam(testCode, String.valueOf(idE), examCode, questionIDs);
            examBLL.createExam(exam);

            if (isPrint) {
                new ShowExamGUI(test.getTestTitle() + " " + exam.getExOrder(), test.getTestTime(), exam.getEx_quesIDs(), test.getTestStatus());
            }
        }
        resetFields();
    }

    private void handleAdd() {
        Test test = getInputData();
        if (test != null) {
            processTest(test, false);
            createExam.reload();
        }
    }

    private void handlePrint() {
        Test test = getInputData();
        if (test != null) {
            test.setTestStatus(2);
            processTest(test, true);
            createExam.reload();
        }
    }

    private void resetFields() {
        tfTieuDe.setText("");
        tfChuDe.setText("");
        tfSLCauHoi.setText("");
        tfSLDeThi.setText("");
        tfLuotThi.setText("");
        tfDe.setText("");
        tfTB.setText("");
        tfKho.setText("");
        cbTGian.setSelectedIndex(0);
        cbTrThai.setSelectedIndex(0);
        dcNgayThi.setDate(Calendar.getInstance().getTime());
        for (JCheckBox checkBox : checkBoxMap.values()) {
            checkBox.setSelected(false);
        }
        tfTieuDe.requestFocusInWindow();
    }
}
