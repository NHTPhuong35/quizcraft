/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import quizcraft.BLL.Exam;
import quizcraft.BLL.ExamBLL;
import quizcraft.BLL.ResultBLL;
import quizcraft.BLL.TestBLL;

public class ExamListGUI extends JPanel {

    private JPanel gridPanel;
    private ExamBLL examBLL;
    private int UserID;
    private int width;
    private int height;
    private JTextField txtSearch;

    public ExamListGUI(int UserID, int w, int h) {
        this.UserID = UserID;
        width = w;
        height = h;
        TestBLL testBLL = new TestBLL();
        testBLL.updateExpiredTestsStatus();
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(width, height));

        gridPanel = new JPanel(new GridLayout(0, 3, 20, 20));
        gridPanel.setBackground(Color.WHITE);
        gridPanel.setBorder(BorderFactory.createEmptyBorder(25, 15, 15, 15));
        
         // Panel tìm kiếm
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(new EmptyBorder(10, 15, 10, 15));

        JLabel lblSearch = new JLabel("Tìm kiếm:");
        txtSearch = new JTextField(20);

        txtSearch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    searchExam(txtSearch.getText().trim());
                }
            }
        });

        searchPanel.add(lblSearch);
        searchPanel.add(txtSearch);
        add(searchPanel, BorderLayout.NORTH);

        examBLL = new ExamBLL();
        loadExamData();

        JPanel containerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        containerPanel.setBackground(Color.WHITE);
        containerPanel.add(gridPanel);

        JScrollPane scrollPane = new JScrollPane(containerPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setPreferredSize(new Dimension(800, 500));
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadExamData() {
        gridPanel.removeAll();
        ArrayList<Exam> list = examBLL.listUserExams();
        SimpleDateFormat outputFormat = new SimpleDateFormat("dd-MM-yyyy");
        ResultBLL resultBLL = new ResultBLL();

        for (Exam e : list) {
            int countE = resultBLL.getCountResultExam(UserID, e.getExCode());
            if (e.getTest().getTestLimit() > countE) {
                String formattedDate = "";
                Date date = e.getTest().getTestDate();
                formattedDate = outputFormat.format(date);

                gridPanel.add(createJPanel(
                        e.getExCode(),
                        e.getTest().getTestTitle() + "-" + e.getExOrder(),
                        e.getTest().getTestTime() + "",
                        e.getTest().getTestLimit(),
                        formattedDate,
                        e.getEx_quesIDs()
                ));
            }
        }
        if(gridPanel.getComponentCount() == 0)
            gridPanel.add(new JLabel("Không có đề thi ở thời điểm hiện tại", JLabel.CENTER));
        gridPanel.revalidate();
        gridPanel.repaint();
    }

    public void reloadUI() {
        loadExamData();
    }
    
    private void searchExam(String keyword) {
        gridPanel.removeAll();
        ArrayList<Exam> list = examBLL.listUserExams();
        SimpleDateFormat outputFormat = new SimpleDateFormat("dd-MM-yyyy");
        ResultBLL resultBLL = new ResultBLL();

        for (Exam e : list) {
            if (e.getTest().getTestTitle().toLowerCase().contains(keyword.toLowerCase())) {
                int countE = resultBLL.getCountResultExam(UserID, e.getExCode());
                if (e.getTest().getTestLimit() > countE) {
                    String formattedDate = outputFormat.format(e.getTest().getTestDate());
                    gridPanel.add(createJPanel(e.getExCode(), e.getTest().getTestTitle() + "-" + e.getExOrder(),
                            e.getTest().getTestTime() + "", e.getTest().getTestLimit(), formattedDate, e.getEx_quesIDs()));
                }
            }
        }
        if (gridPanel.getComponentCount() == 0)
            gridPanel.add(new JLabel("Không tìm thấy đề thi phù hợp", JLabel.CENTER));
        gridPanel.revalidate();
        gridPanel.repaint();
    }

    private JPanel createJPanel(String exCode, String title, String time, int limit, String date, String ex_quesIDs) {

        JPanel pn = new JPanel();
        pn.setPreferredSize(new Dimension(300, 150)); // Đảm bảo kích thước cố định
        pn.setMaximumSize(new Dimension(300, 150));
        pn.setLayout(new BoxLayout(pn, BoxLayout.Y_AXIS)); // Sắp xếp các thành phần theo chiều dọc
        pn.setBorder(new EmptyBorder(10, 10, 10, 10));
        pn.setBackground(Color.decode("#F6E0F2"));
        pn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        pn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(255, 105, 180), 2, true),
                new EmptyBorder(10, 10, 10, 10))
        );

        JLabel lblExCode = new JLabel(exCode);
        lblExCode.setVisible(false);

        JLabel lblTitle = new JLabel("<html><div style='width:280px;'>Đề thi: " + title + "</div></html>");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTitle.setForeground(Color.BLACK);
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        ResultBLL resultBLL = new ResultBLL();
        int countE = resultBLL.getCountResultExam(UserID, exCode);
        JLabel lblTime = createJLabel(time + " phút", Font.PLAIN, 14, Color.DARK_GRAY);
        JLabel lblLimit = createJLabel(countE + "/"+ limit + " lượt", Font.PLAIN, 14, Color.DARK_GRAY);
        JLabel lblDate = createJLabel(date, Font.PLAIN, 14, new Color(102, 51, 0));

        JLabel lblEx_quesIDs = new JLabel(ex_quesIDs);
        lblEx_quesIDs.setVisible(false);

        // Thêm các thành phần vào JPanel và căn lề trái
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblTime.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblLimit.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblDate.setAlignmentX(Component.LEFT_ALIGNMENT);

        pn.add(lblExCode);
        pn.add(lblTitle);
        pn.add(lblTime);
        pn.add(lblLimit);
        pn.add(lblDate);
        pn.add(lblEx_quesIDs);

        pn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pn.setBackground(new Color(255, 192, 203));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                pn.setBackground(Color.decode("#F6E0F2"));
            }

            public void mouseClicked(MouseEvent e) {
                DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                String currentDate = LocalDate.now().format(dtf);

                if (date.equals(currentDate)) {
                    QuizGUI t = new QuizGUI(UserID, exCode, title, time, limit, date, ex_quesIDs, ExamListGUI.this);
                } else {
                    JOptionPane.showMessageDialog(null, "Bài thi không mở hôm nay", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        return pn;
    }

    private JLabel createJLabel(String txt, int style, int size, Color color) {
        JLabel lbl = new JLabel(txt);
        lbl.setFont(new Font("Segoe UI", style, size));
        lbl.setForeground(color);
        lbl.setToolTipText(txt);
        return lbl;
    }

}
