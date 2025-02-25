/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import com.toedter.calendar.JDateChooser;
import java.awt.BorderLayout;
import java.awt.Color;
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
import java.util.Date;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import quizcraft.BLL.Exam;
import quizcraft.BLL.ExamBLL;
import quizcraft.BLL.Question;
import quizcraft.BLL.QuestionBLL;
import quizcraft.BLL.Test;
import quizcraft.BLL.TestBLL;


public class CreateExam extends JPanel {

    private JPanel pnContainer, pnLeft, pnRight, pnSeparator;
    private JTextField tfTieuDe, tfChuDe, tfSLCauHoi, tfSLDeThi, tfLuotThi, tfDe, tfTB, tfKho;
    private JComboBox<String> cbTGian, cbTrThai;
    private JDateChooser dcNgayThi;
    private JButton btnTao, btnIn;
    private DefaultTableModel dtm;
    private JTable table;
    private MultiSelectTopic multiSelectTopic;
    private int width;
    private int height;

    public CreateExam(int w, int h) {
        width = w;
        height = h;
        pnContainer = new JPanel(new BorderLayout());
        pnContainer.setBackground(Color.decode("#F7F0F2"));
        pnContainer.setBorder(new EmptyBorder(20, 20, 20, 20));

        pnLeft = new JPanel();
        pnLeft.setLayout(new BoxLayout(pnLeft, BoxLayout.Y_AXIS));
        pnLeft.setBackground(Color.WHITE);
        pnLeft.setBorder(new EmptyBorder(10, 10, 10, 0));

        pnSeparator = new JPanel();
        pnSeparator.setBackground(Color.decode("#F7F0F2"));
        pnSeparator.setPreferredSize(new Dimension(5, 0));

        pnRight = new JPanel(new BorderLayout());
        pnRight.setBackground(Color.WHITE);
        pnRight.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel pnCenter = new JPanel(new BorderLayout());
        pnCenter.add(pnLeft, BorderLayout.CENTER);
        pnCenter.add(pnSeparator, BorderLayout.EAST);
        pnCenter.setPreferredSize(new Dimension(500, 0));

        pnContainer.add(pnCenter, BorderLayout.WEST);
        pnContainer.add(pnRight, BorderLayout.CENTER);

        components();

        setLayout(new BorderLayout(0,0));
        setPreferredSize(new Dimension(width, height));
        add(pnContainer, BorderLayout.CENTER);
    }

    private void components() {
        JLabel lblTieuDe = createJlabel("Tên đề thi");
        tfTieuDe = createJTextField(200, 30);
        JPanel pnTieuDe = createJpanel(lblTieuDe, tfTieuDe);

        JLabel lblChuDe = createJlabel("Chủ đề");
        multiSelectTopic = new MultiSelectTopic();
        tfChuDe = multiSelectTopic.getTextField();
        JPanel pnChuDe = createJpanel(lblChuDe, tfChuDe);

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
        dcNgayThi.setDate(Calendar.getInstance().getTime());
        JPanel pnNgayThi = createJpanel(lblNgayThi, dcNgayThi);

        JLabel lblLuotThi = createJlabel("Số lượt thi");
        tfLuotThi = createJTextField(200, 30);
        JPanel pnLuotThi = createJpanel(lblLuotThi, tfLuotThi);

        JLabel lblTrThai = createJlabel("Trạng thái");
        String[] statusOptions = {"Hiển thị", "Ẩn"};
        cbTrThai = new JComboBox<>(statusOptions);
        cbTrThai.setPreferredSize(new Dimension(200, 30));
        JPanel pnTrThai = createJpanel(lblTrThai, cbTrThai);

        btnTao = createBtn("Tạo đề thi");
        btnIn = createBtn("In đề thi");
        JPanel pnBtn = new JPanel();
        pnBtn.setLayout(new BoxLayout(pnBtn, BoxLayout.X_AXIS));
        pnBtn.add(btnTao);
        pnBtn.add(Box.createRigidArea(new Dimension(10, 0)));
        pnBtn.add(btnIn);

        pnLeft.add(pnTieuDe);
        pnLeft.add(pnNgayThi);
        pnLeft.add(pnChuDe);
        pnLeft.add(pnTGian);
        pnLeft.add(pnSLDeThi);
        pnLeft.add(pnSLCauHoi);
        pnLeft.add(pnLevel);
        pnLeft.add(pnLuotThi);
        pnLeft.add(pnTrThai);
        pnLeft.add(pnBtn);

//        ----------------------------------------------------------
        JPanel pnTable = new JPanel(new BorderLayout());
        pnTable.setBackground(Color.WHITE);
        Object[] colSP = {"Mã đề thi", "Tên đề thi", "Ngày thi", "Thời gian", "Số lượt thi", "Trạng thái", "Thao tác", "Câu hỏi", "Mã"};
        dtm = new DefaultTableModel(colSP, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(dtm);
        JScrollPane tableSPScr = new JScrollPane(table);
        int lastColumnIndex = table.getColumnCount() - 1;
        table.removeColumn(table.getColumnModel().getColumn(lastColumnIndex));
        table.removeColumn(table.getColumnModel().getColumn(table.getColumnCount() - 1)); // Cập nhật chỉ số

        styleTable(table);
        reload();
        handleRowDoubleClick(table);

        pnRight.add(tableSPScr);
        btnTao.addActionListener(this::handleButtonClick);
        btnIn.addActionListener(this::handleButtonClick);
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

    private JButton createBtn(String txt) {
        JButton btn = new JButton(txt);

        // Màu nền và chữ
        btn.setBackground(new Color(138, 43, 226)); // Màu tím (BlueViolet)
        btn.setForeground(Color.WHITE); // Chữ màu trắng
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14)); // Font chữ đẹp

        // Bo tròn viền và xóa đường viền mặc định
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20)); // Padding

        // Hiệu ứng hover
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(123, 31, 162)); // Màu tím đậm hơn khi hover
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(138, 43, 226)); // Quay về màu tím ban đầu
            }
        });

        return btn;
    }

    private void styleTable(JTable table) {
        JTableHeader header = table.getTableHeader();
        header.setBackground(Color.decode("#D9A7C7")); // Màu tím nhạt cho header
        header.setForeground(Color.decode("#4A235A")); // Màu chữ tím đậm
        header.setFont(new Font("Segoe UI", Font.BOLD, 17));
        header.setPreferredSize(new Dimension(header.getWidth(), 40));

        table.setRowHeight(35);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        table.setForeground(Color.decode("#333333")); // Màu chữ xám đậm

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        table.setDefaultRenderer(Object.class, centerRenderer);
    }

    private void handleButtonClick(ActionEvent e) {
        // Lấy dữ liệu từ các trường nhập liệu
        String testTitle = tfTieuDe.getText().trim();
        String strDe = tfDe.getText().trim();
        String strTB = tfTB.getText().trim();
        String strKho = tfKho.getText().trim();
        String strSLDeThi = tfSLDeThi.getText().trim();
        String strLimit = tfLuotThi.getText().trim();
        String selectedTime = (String) cbTGian.getSelectedItem();
        String timeValue = selectedTime.replace(" phút", "");
        String strSLCauHoi = tfSLCauHoi.getText().trim();
        String selectedStatus = (String) cbTrThai.getSelectedItem();
        Date selectedDate = dcNgayThi.getDate();

        // Kiểm tra dữ liệu trống
        if (testTitle.isEmpty() || strDe.isEmpty() || strTB.isEmpty() || strKho.isEmpty() || strSLCauHoi.isEmpty()
                || strSLDeThi.isEmpty() || strLimit.isEmpty() || selectedDate == null) {
            JOptionPane.showMessageDialog(null, "Vui lòng nhập đầy đủ thông tin!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return; // Dừng hàm nếu có dữ liệu trống
        }

        if (!testTitle.matches("^[\\p{L}\\s]+$")) {
            JOptionPane.showMessageDialog(null, "Tiêu đề chỉ được chứa chữ cái và khoảng trắng, không có ký tự đặc biệt!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int testTime = Integer.parseInt(timeValue);
            int num_easy = Integer.parseInt(strDe);
            int num_medium = Integer.parseInt(strTB);
            int num_diff = Integer.parseInt(strKho);
            int SLDe = Integer.parseInt(strSLDeThi);
            int testLimit = Integer.parseInt(strLimit);
            int testStatus = selectedStatus.equals("Hiển thị") ? 1 : 0;
            int quantityQuestion = Integer.parseInt(strSLCauHoi);
            String tpIDs = multiSelectTopic.getSelectedTpIDs();

            // Kiểm tra giá trị không âm và trong giới hạn
            if (num_easy < 0 || num_medium < 0 || num_diff < 0) {
                JOptionPane.showMessageDialog(null, "Số câu dễ, trung bình, khó phải ít nhất là 1!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (quantityQuestion < 1 || quantityQuestion > 40) {
                JOptionPane.showMessageDialog(null, "Số lượng đề thi phải từ 1 đến 40!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (testLimit < 1 || testLimit > 5) {
                JOptionPane.showMessageDialog(null, "Số lượt thi phải từ 1 đến 5!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (quantityQuestion != (num_easy + num_medium + num_diff)) {
                JOptionPane.showMessageDialog(null, "Số lượng đề thi phải bằng tổng số câu dễ, trung bình và khó!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (e.getSource() == btnTao) {
                // Tiếp tục xử lý nếu dữ liệu hợp lệ
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                String date = sdf.format(selectedDate);
                ExamBLL examBLL = new ExamBLL();
                QuestionBLL questionBLL = new QuestionBLL();
                TestBLL testBLL = new TestBLL();
                int testID = testBLL.getCreateID();
                Test t = new Test(testID, testTitle, testTime, num_easy, num_medium, num_diff, testLimit, java.sql.Date.valueOf(date), testStatus);
                testBLL.creatTest(t, tpIDs);
                ArrayList<Question> dsQuestion = questionBLL.getListQuestion(tpIDs);
                String testCode = testID + "_" + tpIDs;
                for (int i = 0; i < SLDe; i++) {
                    char idE = (char) ('A' + i);
                    String examCode = testCode + idE;
                    ArrayList<Question> tmpQuestionList = new ArrayList<>(dsQuestion);
                    String questionIDs = questionBLL.randomQuestions(num_easy, num_medium, num_diff, tmpQuestionList);
                    Exam exam = new Exam(testCode, String.valueOf(idE), examCode, questionIDs);
                    examBLL.createExam(exam);
                }
                resetFields();
                reload();
            } else if (e.getSource() == btnIn) {
                // Tiếp tục xử lý nếu dữ liệu hợp lệ
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                String date = sdf.format(selectedDate);
                ExamBLL examBLL = new ExamBLL();
                QuestionBLL questionBLL = new QuestionBLL();
                TestBLL testBLL = new TestBLL();
                int testID = testBLL.getCreateID();

                Test t = new Test(testID, testTitle, testTime, num_easy, num_medium, num_diff, testLimit, java.sql.Date.valueOf(date), 2);
                testBLL.creatTest(t, tpIDs);
                ArrayList<Question> dsQuestion = questionBLL.getListQuestion(tpIDs);
                String testCode = testID + "_" + tpIDs;
                for (int i = 0; i < SLDe; i++) {
                    char idE = (char) ('A' + i);
                    String examCode = testCode + idE;
                    ArrayList<Question> tmpQuestionList = new ArrayList<>(dsQuestion);
                    String questionIDs = questionBLL.randomQuestions(num_easy, num_medium, num_diff, tmpQuestionList);
                    Exam exam = new Exam(testCode, String.valueOf(idE), examCode, questionIDs);
                    examBLL.createExam(exam);
                    ShowExamGUI showExamGUI = new ShowExamGUI(t.getTestTitle() + " " + exam.getExOrder(), t.getTestTime(), exam.getEx_quesIDs(), t.getTestStatus());
                }
                resetFields();
                reload();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Vui lòng nhập số hợp lệ cho các trường số!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleRowDoubleClick(JTable table) {
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && table.getSelectedRow() != -1) {
                    int row = table.getSelectedRow();
                    String order = (String) table.getModel().getValueAt(row, 0);
                    String title = (String) table.getModel().getValueAt(row, 1);
                    String ex_quesIDs = (String) table.getModel().getValueAt(row, 7);
                    String strStatus = (String) table.getModel().getValueAt(row, 5);
                    int status = strStatus.equals("Hiển thị") ? 1 : (strStatus.equals("Ẩn") ? 0 : 2);
                    String strTime = (String) table.getModel().getValueAt(row, 3);
                    strTime = strTime.substring(0, strTime.length() - 5);
                    int time = Integer.parseInt(strTime);
                    ShowExamGUI f = new ShowExamGUI(title + " " + order, time, ex_quesIDs, status);
                }

                int row = table.rowAtPoint(e.getPoint());
                int column = table.columnAtPoint(e.getPoint());
                int editColumnIndex = 6;

                if (row != -1 && column == editColumnIndex) {
                    String btnEdit = (String) table.getModel().getValueAt(row, 6);
                    if (!btnEdit.equals("")) {
                        int lastColumnIndex = table.getModel().getColumnCount() - 1;
                        Object value = table.getModel().getValueAt(row, lastColumnIndex);
                        String strId = value.toString();
                        int id = Integer.parseInt(strId);

                        String testTitle = (String) table.getModel().getValueAt(row, 1);
                        String status = (String) table.getModel().getValueAt(row, 5);
                        EditStatusGUI edit = new EditStatusGUI(id, testTitle, status, CreateExam.this);
                    }
                }
            }
        });
    }

    public void reload() {
        ExamBLL examBLL = new ExamBLL();
        ArrayList<Exam> ds = examBLL.listAll();
        dtm.setRowCount(0);
        for (Exam e : ds) {
            String status = e.getTest().getTestStatus() == 1 ? "Hiển thị" : (e.getTest().getTestStatus() == 2 ? "In" : "Ẩn");
            String edit = e.getTest().getTestStatus() == 1 ? "SỬA" : (e.getTest().getTestStatus() == 0 ? "SỬA" : "");
            dtm.addRow(new Object[]{e.getExOrder(),
                e.getTest().getTestTitle(),
                e.getTest().getTestDate(),
                e.getTest().getTestTime() + " phút",
                e.getTest().getTestLimit(),
                status,
                edit,
                e.getEx_quesIDs(),
                e.getTest().getTestID()
            });
        }
        dtm.fireTableDataChanged();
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
        tfTieuDe.requestFocusInWindow();
    }
}

