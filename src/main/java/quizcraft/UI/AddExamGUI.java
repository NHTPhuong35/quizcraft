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
import java.awt.FlowLayout;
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
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
import quizcraft.BLL.Exam;
import quizcraft.BLL.ExamBLL;
import quizcraft.BLL.QuestionBLL;
import quizcraft.BLL.Test;
import quizcraft.BLL.TestBLL;
import quizcraft.BLL.Test_structure;
import quizcraft.BLL.Test_structureBLL;
import quizcraft.BLL.Topic;
import quizcraft.BLL.TopicBLL;

public class AddExamGUI extends JFrame {

    private JPanel pnHeader, pnMain;
    private JButton btnClose;

    private JTextField tfTieuDe, tfChuDe, tfSLCauHoi, tfSLDeThi, tfLuotThi;
    private JComboBox<String> cbTGian, cbTrThai;
    private JDateChooser dcNgayThi;
    private JPopupMenu popupMenu;
    private JPanel panelList;
    private Map<Integer, JCheckBox> checkBoxMap;
    private Map<Integer, JPanel> inputPanelMap;
    private Map<Integer, List<Topic>> topicHierarchy;
    private Map<Integer, JTextField[]> quantityFields;
    private List<String> selectedTopics;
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
        JLabel lblTieuDe = createJlabel("Tên bài thi");
        tfTieuDe = createJTextField(200, 30);
        JPanel pnTieuDe = createJpanel(lblTieuDe, tfTieuDe);

        JLabel lblChuDe = createJlabel("Chủ đề");
        tfChuDe = new JTextField(30);
        tfChuDe.setEditable(true);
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
        inputPanelMap = new HashMap<>();
        quantityFields = new HashMap<>();
        topicHierarchy = new TopicBLL().getTopicHierarchy();
        selectedTopics = new ArrayList<>();

        List<Topic> rootTopics = topicHierarchy.getOrDefault(0, new ArrayList<>());
        rootTopics.sort(Comparator.comparing(Topic::getTpTitle));

        for (Topic topic : rootTopics) {
            addTopicToPanel(topic, 0);
        }

        JScrollPane scrollPane = new JScrollPane(panelList);
        scrollPane.setPreferredSize(new Dimension(450, 300)); // Đặt kích thước vùng hiển thị
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        popupMenu.add(scrollPane);
        popupMenu.addPopupMenuListener(new PopupMenuListener() {
            @Override
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
            }

            @Override
            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
                SwingUtilities.invokeLater(() -> validateSelection(null));
            }

            @Override
            public void popupMenuCanceled(PopupMenuEvent e) {
            }
        });

        tfChuDe.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (isTotalQuestionsValid()) {
                    popupMenu.show(tfChuDe, 0, tfChuDe.getHeight());
                } else {
                    JOptionPane.showMessageDialog(null, "Vui lòng nhập số lượng câu hỏi hợp lệ trước!", "Thông báo", JOptionPane.WARNING_MESSAGE);
                }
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

        pnMain.add(pnTieuDe);
        pnMain.add(pnSLCauHoi);
        pnMain.add(pnChuDe);
        pnMain.add(pnNgayThi);
        pnMain.add(pnTGian);
        pnMain.add(pnSLDeThi);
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

    private void handleClose() {
        dispose();
    }

    private void addTopicToPanel(Topic topic, int level) {
        List<Topic> children = topicHierarchy.getOrDefault(topic.getTpID(), new ArrayList<>());
        children.sort(Comparator.comparing(Topic::getTpTitle));

        JPanel itemPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        itemPanel.setPreferredSize(new Dimension(600, 30)); // Tăng chiều rộng

        if (children.isEmpty()) { // Nếu không có con, hiển thị checkbox
            JCheckBox checkBox = new JCheckBox(topic.getTpTitle());
            checkBox.setBorder(new EmptyBorder(0, level * 20, 0, 0)); // Lùi đầu dòng theo cấp độ
            checkBoxMap.put(topic.getTpID(), checkBox);

            JLabel lblEasy = new JLabel("Dễ:");
            JLabel lblMedium = new JLabel("TB:");
            JLabel lblHard = new JLabel("Khó:");
            JTextField easyField = new JTextField(3);
            JTextField mediumField = new JTextField(3);
            JTextField hardField = new JTextField(3);

            // Ẩn ban đầu
            lblEasy.setVisible(false);
            lblMedium.setVisible(false);
            lblHard.setVisible(false);
            easyField.setVisible(false);
            mediumField.setVisible(false);
            hardField.setVisible(false);

            itemPanel.add(checkBox);
            itemPanel.add(lblEasy);
            itemPanel.add(easyField);
            itemPanel.add(lblMedium);
            itemPanel.add(mediumField);
            itemPanel.add(lblHard);
            itemPanel.add(hardField);

            inputPanelMap.put(topic.getTpID(), itemPanel);
            quantityFields.put(topic.getTpID(), new JTextField[]{easyField, mediumField, hardField});
            panelList.add(itemPanel);

            checkBox.addActionListener((ActionEvent e) -> {
                boolean selected = checkBox.isSelected();
                lblEasy.setVisible(selected);
                lblMedium.setVisible(selected);
                lblHard.setVisible(selected);
                easyField.setVisible(selected);
                mediumField.setVisible(selected);
                hardField.setVisible(selected);

                // Nếu bỏ chọn -> Xóa dữ liệu
                if (!selected) {
                    easyField.setText("");
                    mediumField.setText("");
                    hardField.setText("");
                }
                updateSelectedText();
                panelList.revalidate();
                panelList.repaint();
            });

            DocumentListener documentListener = new DocumentListener() {
                @Override
                public void insertUpdate(DocumentEvent e) {
                    updateSelectedText();
                }

                @Override
                public void removeUpdate(DocumentEvent e) {
                    updateSelectedText();
                }

                @Override
                public void changedUpdate(DocumentEvent e) {
                    updateSelectedText();
                }
            };

            easyField.getDocument().addDocumentListener(documentListener);
            mediumField.getDocument().addDocumentListener(documentListener);
            hardField.getDocument().addDocumentListener(documentListener);

        } else { // Nếu có con, chỉ hiển thị tên topic cha
            JLabel label = new JLabel(topic.getTpTitle());
            label.setBorder(new EmptyBorder(0, level * 20, 0, 0)); // Lùi đầu dòng
            itemPanel.add(label);
            panelList.add(itemPanel);
        }

        for (Topic child : children) {
            addTopicToPanel(child, level + 1);
        }
    }

    private void updateSelectedText() {
        selectedTopics.clear();
        List<String> displayItems = new ArrayList<>();

        for (Map.Entry<Integer, JCheckBox> entry : checkBoxMap.entrySet()) {
            int topicID = entry.getKey();
            JCheckBox checkBox = entry.getValue();

            if (checkBox.isSelected()) {
                displayItems.add(checkBox.getText());
                JTextField[] fields = quantityFields.get(topicID);
                String easy = fields[0].getText().isEmpty() ? "0" : fields[0].getText();
                String medium = fields[1].getText().isEmpty() ? "0" : fields[1].getText();
                String hard = fields[2].getText().isEmpty() ? "0" : fields[2].getText();

                String selectedInfo = topicID + "," + easy + "," + medium + "," + hard;
                selectedTopics.add(selectedInfo);
            }

        }

        tfChuDe.setText(String.join(", ", displayItems));
    }

    private boolean isTotalQuestionsValid() {
        try {
            int totalQuestions = Integer.parseInt(tfSLCauHoi.getText().trim());
            return totalQuestions > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void validateSelection(ActionEvent e) {
        int totalQuestions;
        try {
            totalQuestions = Integer.parseInt(tfSLCauHoi.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số nguyên hợp lệ cho tổng số câu hỏi!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int sum = selectedTopics.stream().mapToInt(topic -> {
            String[] parts = topic.split(",");
            return Integer.parseInt(parts[1]) + Integer.parseInt(parts[2]) + Integer.parseInt(parts[3]);
        }).sum();

        if (sum != totalQuestions) {
            JOptionPane.showMessageDialog(this, "Tổng số câu hỏi đã nhập không đúng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

    }

    private void resetFields() {
        tfTieuDe.setText("");
        tfChuDe.setText("");
        tfSLCauHoi.setText("");
        tfSLDeThi.setText("");
        tfLuotThi.setText("");
        cbTGian.setSelectedIndex(0);
        cbTrThai.setSelectedIndex(0);
        dcNgayThi.setDate(Calendar.getInstance().getTime());
        for (JCheckBox checkBox : checkBoxMap.values()) {
            checkBox.setSelected(false);
        }
        tfTieuDe.requestFocusInWindow();
    }

    private Test getTest() {
        String testTitle = tfTieuDe.getText().trim();
        String strSLDeThi = tfSLDeThi.getText().trim();
        String strLimit = tfLuotThi.getText().trim();
        String selectedTime = (String) cbTGian.getSelectedItem();
        String strSLCauHoi = tfSLCauHoi.getText().trim();
        String selectedStatus = (String) cbTrThai.getSelectedItem();
        Date selectedDate = dcNgayThi.getDate();

        // Kiểm tra dữ liệu rỗng
        if (testTitle.isEmpty() || strSLDeThi.isEmpty() || strLimit.isEmpty() || selectedTime == null
                || strSLCauHoi.isEmpty() || selectedStatus == null || selectedDate == null) {
            JOptionPane.showMessageDialog(null, "Vui lòng nhập đầy đủ thông tin!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return null;
        }
        String timeValue = selectedTime.replace(" phút", "");
        try {
            int testTime = Integer.parseInt(timeValue);
            int testLimit = Integer.parseInt(strLimit);
            int quantityQuestion = Integer.parseInt(strSLCauHoi);
            int testStatus = selectedStatus.equals("Hiển thị") ? 1 : 0;

            if (quantityQuestion < 1 || quantityQuestion > 40) {
                JOptionPane.showMessageDialog(null, "Số lượng câu hỏi phải từ 1 đến 40!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return null;
            }
            if (testLimit < 1 || testLimit > 5) {
                JOptionPane.showMessageDialog(null, "Số lượt thi phải từ 1 đến 5!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return null;
            }
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String date = sdf.format(selectedDate);

            TestBLL testBLL = new TestBLL();
            int idTest = testBLL.getCreateID();
            String testCodeT = testBLL.createNewTestCode();
            return new Test(idTest, testCodeT, testTitle, testTime, testLimit, java.sql.Date.valueOf(date), testStatus);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Vui lòng nhập số hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    private void processTest(Test t, boolean isPrint) {
        if (t == null) {
            return;
        }
        System.out.println("Test: " + t.getTestTitle() + " " + t.getTestDate());
        QuestionBLL questionBLL = new QuestionBLL();
        TestBLL testBLL = new TestBLL();
        Test_structureBLL test_structureBLL = new Test_structureBLL();
        ExamBLL examBLL = new ExamBLL();

        testBLL.createTest(t);
        
        ArrayList<Test_structure> listTestStructure = new ArrayList<>();
        for (String s : selectedTopics) {
            String[] parts = s.split(",");

            if (parts.length >= 4) {
                int tpID = Integer.parseInt(parts[0]);
                int num_easy = Integer.parseInt(parts[1]);
                int num_medium = Integer.parseInt(parts[2]);
                int num_diff = Integer.parseInt(parts[3]);
                Test_structure str = new Test_structure(t.getTestCode(), tpID, num_easy, num_medium, num_diff);
                test_structureBLL.createTestStructure(str);
                listTestStructure.add(str);
                System.out.println("Test_struc" + str.getTpID());
            }
        }
        for (int i = 0; i < Integer.parseInt(tfSLDeThi.getText()); i++) {
            char idE = (char) ('A' + i);
            String exCode = t.getTestCode() + idE;
            String ex_quesIDs = questionBLL.randomQuestions(listTestStructure);
            Exam e = new Exam(t.getTestCode(), idE + "", exCode, ex_quesIDs);
            examBLL.createExam(e);
            System.out.println(e.getExOrder() + " " + e.getEx_quesIDs());
            if (isPrint) {
                new ShowExamGUI(t.getTestTitle() + " " + e.getExOrder(), t.getTestTime(), e.getEx_quesIDs(), t.getTestStatus());
            }
        }
        resetFields();
    }

    private void handleAdd() {
       Test test = getTest();
        if (test != null) {
            processTest(test, false);
            createExam.reload();
        }
    }
    
    private void handlePrint() {
        Test test = getTest();
        if (test != null) {
            test.setTestStatus(2);
            processTest(test, true);
            createExam.reload();
        }
    }
}
