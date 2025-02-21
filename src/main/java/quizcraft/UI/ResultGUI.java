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
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableModel;
import quizcraft.BLL.UserBLL;
import quizcraft.BLL.Result;
import quizcraft.DAL.ResultDAL;
import quizcraft.BLL.Test;
import quizcraft.DAL.TestDAL;
import quizcraft.BLL.User;

/**
 *
 * @author hp
 */
public class ResultGUI extends JPanel implements MouseListener {

    private int width;
    private int height;
    public DefaultTableModel tableModel;
    public JTable table;
    private Font F_headerTable = new Font("Inter", Font.BOLD, 16);
    private Font F_dataTable = new Font("Inter", Font.PLAIN, 15);
    private ArrayList<Result> listResult;
    private ArrayList<Test> listTest;
    private SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");

    public ResultGUI(int w, int h) {
        width = w;
        height = h;
        init();
    }

    private void init() {
        setLayout(new BorderLayout(0, 0));
        setPreferredSize(new Dimension(width, height));
        setBackground(values.color_light_snow);
        setOpaque(true);

        //Table
        String[] columnNames = {"ID", "Tên đề thi", "Thời gian", "Ngày thi", "Số câu", "Nộp bài", "Kết quả"};
        tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(columnNames);

        // Tạo đối tượng JTable và gán mô hình dữ liệu
        table = new JTable(tableModel) {

            @Override
            public boolean isCellEditable(int row, int column) {

                return false;
            }

        };
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

//        UserBLL userBLL = new UserBLL();
//        ArrayList<User> list = userBLL.getList();
        init_listResult_listTest(HomeScreen.inforAccount.getId());
        addDataInTable(listTest, listResult);
        // css cho Header cua Table
        cssHeaderTable(table.getTableHeader());
        //css cho rows cua table
        cssDataTable();

        // Tạo đối tượng JScrollPane và gán JTable vào để cuộn nếu cần
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(width, height - 100));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        // Tạo JFrame và thêm JScrollPane vào giao diện
        add(BorderLayout.CENTER, scrollPane);
        table.addMouseListener(this);
    }

    public void addDataInTable(ArrayList<Test> listTest, ArrayList<Result> listResult) {
        Vector data;
        tableModel.setRowCount(0);
        for (Result r : this.listResult) {
            data = new Vector();
            for (Test t : listTest) {
                if (r.getTestCode().equals(t.getTestCode())) {
                    int total = t.getNum_easy() + t.getNum_medium() + t.getNum_diff();
                    data.add(r.getRs_num());
                    data.add(t.getTestTitle());
                    data.add(t.getTestTime());
                    data.add(t.getTestDate());
                    data.add(total);
                    data.add(sdf.format(r.getRs_date()));
                    data.add(r.getRs_mark() + "/" + total);
                    tableModel.addRow(data);
                    break;
                }
            }
        }
        table.setModel(tableModel);
        tableModel.fireTableDataChanged();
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

        table.getColumnModel().getColumn(0).setPreferredWidth(50);
        table.getColumnModel().getColumn(2).setPreferredWidth(100);
        table.getColumnModel().getColumn(3).setPreferredWidth(100);
        table.getColumnModel().getColumn(4).setPreferredWidth(100);
        table.getColumnModel().getColumn(5).setPreferredWidth(100);
        table.getColumnModel().getColumn(1).setPreferredWidth(width - (50 + 400));
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER); // Căn giữa dữ liệu trong các ô
        table.setDefaultRenderer(Object.class, centerRenderer);
    }

    private void init_listResult_listTest(int userId) {
        ResultDAL rDAL = new ResultDAL();
        listResult = rDAL.readListResult();
        String listTestCodeByUserID = "";
        Iterator<Result> iterator = listResult.iterator();

        while (iterator.hasNext()) {
            Result u = iterator.next();
            if (u.getUserID() != userId) {
                iterator.remove();
            } else {
                listTestCodeByUserID += (u.getTestCode() + " ");
            }

        }

        TestDAL tDAL = new TestDAL();
        listTest = tDAL.readListTest();
        Iterator<Test> iterator1 = listTest.iterator();

        while (iterator1.hasNext()) {
            Test u = iterator1.next();
            if (listTestCodeByUserID.contains(u.getTestCode())) {
                listTestCodeByUserID = listTestCodeByUserID.replaceAll(u.getTestCode() + " ", "")
                        .replace("  ", " ")
                        .trim();
            } else {
                iterator1.remove();
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        Object source = e.getSource();
        if (source == table) {
            int index = table.getSelectedRow();
            if (index != -1) { // Kiểm tra trước khi lấy dữ liệu
                TableModel model = table.getModel();
                int testID = (int) model.getValueAt(index, 0);
                JOptionPane.showMessageDialog(null, "Bạn còn 1 lượt thi lại, hoàn thành để xem đáp án đề này", "Xem đáp án - TestID: " + testID, JOptionPane.INFORMATION_MESSAGE);

            }
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    public static void main(String[] args) {
        ResultDAL rDAL = new ResultDAL();
        ArrayList<Result> listResult = rDAL.readListResult();
        String listTestCodeByUserID = "";
        Iterator<Result> iterator = listResult.iterator();

        while (iterator.hasNext()) {
            Result u = iterator.next();
//            if (u.getUserID() != HomeScreen.inforAccount.getId()) {
            if (u.getUserID() != 3) {
                iterator.remove();
            } else {
                listTestCodeByUserID += (u.getTestCode() + " ");
                System.out.println(u.getRs_num());
            }

        }

        TestDAL tDAL = new TestDAL();
        ArrayList<Test> listTest = tDAL.readListTest();
        Iterator<Test> iterator1 = listTest.iterator();

        while (iterator1.hasNext()) {
            Test u = iterator1.next();
            if (listTestCodeByUserID.contains(u.getTestCode())) {
                listTestCodeByUserID = listTestCodeByUserID.replace(u.getTestCode() + " ", "")
                        .replace("  ", " ")
                        .trim();
            } else {
                iterator1.remove();
            }
        }

        for (Test t : listTest) {
            System.out.println("TestID " + t.getTestID());
        }
    }

}
