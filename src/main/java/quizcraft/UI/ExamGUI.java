/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import quizcraft.BLL.Exam;
import quizcraft.BLL.ExamBLL;
import quizcraft.BLL.TestBLL;

public class ExamGUI extends JPanel {

    private int width;
    private int height;
    public DefaultTableModel dtm;
    public JTable table;
    private Font F_headerTable = new Font("Inter", Font.BOLD, 16);
    private Font F_dataTable = new Font("Inter", Font.PLAIN, 15);
    private JButton btn_add;
    private JPopupMenu popupMenu;
    private JMenuItem menuItemDetail, menuItemUpdateStatus, menuItemUpdatePrint;

    public ExamGUI(int w, int h) {
        width = w;
        height = h;
        TestBLL testBLL = new TestBLL();
        testBLL.updateExpiredTestsStatus();
        init();
    }

    private void init() {
        setLayout(new BorderLayout(0, 15));
        setPreferredSize(new Dimension(width, height));
        setBackground(values.color_light_snow);
        setOpaque(true);

        JPanel wrapper = new JPanel(new BorderLayout(0, 0));
        JPanel center = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        JPanel east = new JPanel(new GridBagLayout());
        center.setBackground(values.color_light_snow);
        center.setOpaque(true);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; // Cột 0
        gbc.gridy = 0; // Hàng 0
        gbc.weightx = 1.0; // Trọng số ngang
        gbc.weighty = 1.0; // Trọng số dọc
        gbc.anchor = GridBagConstraints.CENTER; // Căn giữa
        gbc.fill = GridBagConstraints.NONE; // Không kéo giãn button

        btn_add = new JButton("Tạo đề thi");
        btn_add.setIcon(values.resizeImage(getClass().getResource("/images/exam.png"), 20, 20));
        btn_add.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn_add.addActionListener(e -> handleCreate());
        east.add(btn_add, gbc);
        east.setBackground(values.color_light_snow);
        east.setOpaque(true);

        wrapper.setBackground(values.color_light_snow);
        wrapper.setOpaque(true);
        wrapper.add(BorderLayout.CENTER, center);
        wrapper.add(BorderLayout.EAST, east);

        // Tạo PopupMenu
        popupMenu = new JPopupMenu();
        menuItemDetail = new JMenuItem("Xem chi tiết đề thi");
        menuItemUpdateStatus = new JMenuItem("Cập nhật trạng thái");
        menuItemUpdatePrint = new JMenuItem("In đề thi");

        popupMenu.add(menuItemDetail);
        popupMenu.add(menuItemUpdateStatus);
        popupMenu.add(menuItemUpdatePrint);
        menuItemDetail.addActionListener(e -> showExamDetail());
        menuItemUpdateStatus.addActionListener(e -> updateExamStatus());
        menuItemUpdatePrint.addActionListener(e -> printExam());

        String[] columnNames = {"Mã đề thi", "Tên đề thi", "Ngày thi", "Thời gian", "Số lượt thi", "Trạng thái", "", ""};
        dtm = new DefaultTableModel();
        dtm.setColumnIdentifiers(columnNames);

        table = new JTable(dtm) {

            @Override
            public boolean isCellEditable(int row, int column) {

                return false;
            }

        };
        table.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        int lastColumnIndex = table.getColumnCount() - 1;
        table.removeColumn(table.getColumnModel().getColumn(lastColumnIndex));
        table.removeColumn(table.getColumnModel().getColumn(table.getColumnCount() - 1));
        setupTableMouseListener();

        ExamBLL examBLL = new ExamBLL();
        ArrayList<Exam> list = examBLL.getListExams();
        System.out.println("vao : " + list.size());

        addDataInTable(list);
        // css cho Header cua Table
        cssHeaderTable(table.getTableHeader());
        cssDataTable();

        // Tạo đối tượng JScrollPane và gán JTable vào để cuộn nếu cần
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(width, height - 100));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        // Tạo JFrame và thêm JScrollPane vào giao diện
        add(BorderLayout.NORTH, wrapper);
        add(BorderLayout.CENTER, scrollPane);
    }

    public void addDataInTable(ArrayList<Exam> list) {
        dtm.setRowCount(0);
        for (Exam e : list) {
            String status = e.getTest().getTestStatus() == 1 ? "Hiển thị" : (e.getTest().getTestStatus() == 2 ? "In" : "Ẩn");
            dtm.addRow(new Object[]{e.getExOrder(),
                e.getTest().getTestTitle(),
                e.getTest().getTestDate(),
                e.getTest().getTestTime() + " phút",
                e.getTest().getTestLimit(),
                status,
                e.getEx_quesIDs(),
                e.getTest().getTestID()
            });
        }
        dtm.fireTableDataChanged();
    }

    public void reload() {
        ExamBLL examBLL = new ExamBLL();
        ArrayList<Exam> ds = examBLL.getListExams();
        dtm.setRowCount(0);
        for (Exam e : ds) {
            String status = e.getTest().getTestStatus() == 1 ? "Hiển thị" : (e.getTest().getTestStatus() == 2 ? "In" : "Ẩn");
            dtm.addRow(new Object[]{e.getExOrder(),
                e.getTest().getTestTitle(),
                e.getTest().getTestDate(),
                e.getTest().getTestTime() + " phút",
                e.getTest().getTestLimit(),
                status,
                e.getEx_quesIDs(),
                e.getTest().getTestID()
            });
        }
        dtm.fireTableDataChanged();
    }

    private void cssHeaderTable(JTableHeader header) {
        header.setBackground(values.color_chinese_violet);
        header.setForeground(values.color_light_snow);
        header.setFont(F_headerTable);
        header.setPreferredSize(new Dimension(header.getWidth(), 40));
    }

    private void cssDataTable() {
        table.setBackground(values.color_light_snow);

        table.setRowHeight(35);//chieo cao cua hang
        table.setFont(F_dataTable);//font cho dât trong table
        table.setSelectionBackground(values.color_thistle);  // Màu nền khi chọn dòng
        table.setSelectionForeground(values.color_chinese_violet);  // Màu chữ khi chọn dòng

        table.getColumnModel().getColumn(0).setPreferredWidth(80);
        table.getColumnModel().getColumn(1).setPreferredWidth(width - (80 + 100 + 100 + 120 + 100));
        table.getColumnModel().getColumn(2).setPreferredWidth(100);
        table.getColumnModel().getColumn(3).setPreferredWidth(100);
        table.getColumnModel().getColumn(4).setPreferredWidth(120);
        table.getColumnModel().getColumn(5).setPreferredWidth(100);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER); // Căn giữa dữ liệu trong các ô
        table.setDefaultRenderer(Object.class, centerRenderer);
    }

    private void setupTableMouseListener() {
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                handleTableMouseEvent(e);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                handleTableMouseEvent(e);
            }
        });
    }

    private void handleTableMouseEvent(MouseEvent e) {
        //Nếu status là In thì không hiển thị menuItemUpdateStatus
        //Nếu status là Ẩn mà ngày strDate dạng yyyy-MM-dd bé hơn ngày hiện tại thì không hiển thị menuItemUpdateStatus và menuItemUpdatePrint
        if (e.isPopupTrigger()) {
            int row = table.rowAtPoint(e.getPoint());
            if (row >= 0) {
                table.setRowSelectionInterval(row, row);
                String status = table.getValueAt(row, 5).toString();
                String strDate = table.getValueAt(row, 2).toString();
                LocalDate today = LocalDate.now(); // Lấy ngày hiện tại

                LocalDate testDate = LocalDate.parse(strDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));

                if (status.equals("Ẩn") && testDate.isBefore(today)) {
                    menuItemUpdatePrint.setVisible(false);
                    menuItemUpdateStatus.setVisible(false);
                } else if (status.equals("In")) {
                    menuItemUpdatePrint.setVisible(true);
                    menuItemUpdateStatus.setVisible(false);
                } else {
                    menuItemUpdatePrint.setVisible(false);
                    menuItemUpdateStatus.setVisible(true);
                }

                popupMenu.show(table, e.getX(), e.getY());
            }
        }
    }

    private void showExamDetail() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            int row = table.getSelectedRow();
            String order = (String) table.getModel().getValueAt(row, 0);
            String title = (String) table.getModel().getValueAt(row, 1);
            String ex_quesIDs = (String) table.getModel().getValueAt(row, 6);
            String strStatus = (String) table.getModel().getValueAt(row, 5);
            int status = strStatus.equals("Hiển thị") ? 1 : (strStatus.equals("Ẩn") ? 0 : 2);
            String strTime = (String) table.getModel().getValueAt(row, 3);
            strTime = strTime.substring(0, strTime.length() - 5);
            int time = Integer.parseInt(strTime);
            ShowExamGUI f = new ShowExamGUI(title + " " + order, time, ex_quesIDs, status);
        }
    }

    private void updateExamStatus() {
        int row = table.getSelectedRow();
        if (row != -1) {
            int lastColumnIndex = table.getModel().getColumnCount() - 1;
            Object value = table.getModel().getValueAt(row, lastColumnIndex);
            String strId = value.toString();
            int id = Integer.parseInt(strId);
            String testTitle = (String) table.getModel().getValueAt(row, 1);
            String status = (String) table.getModel().getValueAt(row, 5);
            EditStatusGUI edit = new EditStatusGUI(id, testTitle, status, ExamGUI.this);
        }
    }

    private void printExam() {
        int row = table.getSelectedRow();
        if (row != -1) {
            String order = (String) table.getModel().getValueAt(row, 0);
            String title = (String) table.getModel().getValueAt(row, 1);
            String ex_quesIDs = (String) table.getModel().getValueAt(row, 6);
            String strTime = (String) table.getModel().getValueAt(row, 3);
            strTime = strTime.substring(0, strTime.length() - 5);

            ExportExam exportExam = new ExportExam();
            exportExam.ExportExamToDocx(title + " " + order, strTime, ex_quesIDs);
            JOptionPane.showMessageDialog(null, "In đề thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleCreate() {
        new AddExamGUI(ExamGUI.this);
    }

}
