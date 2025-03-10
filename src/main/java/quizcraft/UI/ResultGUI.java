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
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableModel;
import quizcraft.BLL.UserBLL;
import quizcraft.BLL.Result;
import quizcraft.DAL.ResultDAL;
import quizcraft.BLL.Test;
import quizcraft.BLL.TestBLL;
import quizcraft.BLL.Test_structure;
import quizcraft.BLL.Test_structureBLL;
import quizcraft.DAL.TestDAL;
import quizcraft.BLL.User;

/**
 *
 * @author hp
 */
public class ResultGUI extends JPanel {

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
        setBorder(new EmptyBorder(30, 0, 0, 0));
        init_listResult_listTest(HomeScreen.inforAccount.getId());

        if (listResult.isEmpty()) {
            add(new JLabel("Thí sinh chưa từng thi! Không tồn tại lịch sử thi", JLabel.CENTER));
        } else {
            //Table
            String[] columnNames = {"ID", "Tên đề thi","Mã đề", "Thời gian", "Ngày thi", "Nộp bài", "Số câu", "Kết quả"};
            tableModel = new DefaultTableModel();
            tableModel.setColumnIdentifiers(columnNames);

            // Tạo đối tượng JTable và gán mô hình dữ liệu
            table = new JTable(tableModel) {

                @Override
                public boolean isCellEditable(int row, int column) {

                    return false;
                }

            };
            table.setEnabled(false);

//        UserBLL userBLL = new UserBLL();
//        ArrayList<User> list = userBLL.getList();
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
        }

    }

    public void addDataInTable(ArrayList<Test> listTest, ArrayList<Result> listResult) {
        Vector data;
        tableModel.setRowCount(0);
        Test_structureBLL tsBLL = new Test_structureBLL();
        for (Result r : this.listResult) {
            data = new Vector();
            for (Test t : listTest) {
                if (r.getTestCode().equals(t.getTestCode())) {
                    data.add(r.getRs_num());
                    data.add(t.getTestTitle());
                    data.add(r.getExOrder());
                    data.add(t.getTestTime());
                    data.add(t.getTestDate());
                    data.add(sdf.format(r.getRs_date()));
                    for (Test_structure ts : tsBLL.getList()) {
                        if (ts.getTestCode().equals(t.getTestCode())) {
                            int total = ts.getNum_easy() + ts.getNum_medium() + ts.getNum_diff();
                            data.add(total);
                            data.add(r.getRs_mark() + "/" + total);
                            break;
                        }
                    }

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

        TestBLL tBLL = new TestBLL();
        listTest = tBLL.getList();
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

}
