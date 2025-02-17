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
import java.util.ArrayList;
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
import quizcraft.DAL.User;

/**
 *
 * @author hp
 */
public class UsersGUI extends JPanel implements MouseListener {

    private int width;
    private int height;
    public DefaultTableModel tableModel;
    public JTable table;
    private Font F_headerTable = new Font("Inter", Font.BOLD, 17);
    private Font F_dataTable = new Font("Inter", Font.PLAIN, 15);
    private InputTypeText input;
    private CircleButton btn_Search;
    private JButton btn_Import;

    public UsersGUI(int w, int h) {
        width = w;
        height = h;
        init();
    }

    private void init() {
        setLayout(new BorderLayout(0, 15));
        setPreferredSize(new Dimension(width, height));
        setBackground(values.color_light_snow);
        setOpaque(true);

        //JPanel north
        JPanel wrapper = new JPanel(new BorderLayout(0, 0));
        JPanel center = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        JPanel east = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        //Input + btn search
        input = new InputTypeText("Tên người dùng, mã tài khoản", width / 3 + 30, 35, Color.WHITE, values.color_thistle, Color.BLACK);
        btn_Search = new CircleButton(37, "/images/search.png");
        center.add(input);
        center.add(new JLabel("  "));
        center.add(btn_Search);
        center.setBackground(values.color_light_snow);
        center.setOpaque(true);

        //btn import
        btn_Import = new JButton("Import");
        btn_Import.setIcon(values.resizeImage(getClass().getResource("/images/import.png"), 20, 20));
        btn_Import.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        east.add(btn_Import);
        east.setBackground(values.color_light_snow);
        east.setOpaque(true);

        wrapper.setBackground(values.color_light_snow);
        wrapper.setOpaque(true);
        wrapper.add(BorderLayout.CENTER, center);
        wrapper.add(BorderLayout.EAST, east);
        //Table
        String[] columnNames = {"ID", "Họ tên", "Tên", "Email", "Vai trò"};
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

        UserBLL userBLL = new UserBLL();
        ArrayList<User> list = userBLL.getList();
        addDataInTable(list);
        // css cho Header cua Table
        cssHeaderTable(table.getTableHeader());
        //css cho rows cua table
        cssDataTable();

        // Tạo đối tượng JScrollPane và gán JTable vào để cuộn nếu cần
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(width, height - 100));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        // Tạo JFrame và thêm JScrollPane vào giao diện
        add(BorderLayout.NORTH, wrapper);
        add(BorderLayout.CENTER, scrollPane);
        btn_Search.addMouseListener(this);
        table.addMouseListener(this);
    }

    public void addDataInTable(ArrayList<User> list) {
        Vector data;
        tableModel.setRowCount(0);
        for (User n : list) {
            data = new Vector();
            data.add(n.getId());
            data.add(n.getFullName());
            data.add(n.getName());
            data.add(n.getEmail());
            data.add((n.getIsAdmin() == 1) ? "Quản trị" : "Thí sinh");

            tableModel.addRow(data);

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
        table.getColumnModel().getColumn(1).setPreferredWidth(250);
        table.getColumnModel().getColumn(2).setPreferredWidth(100);
        table.getColumnModel().getColumn(4).setPreferredWidth(100);
        table.getColumnModel().getColumn(3).setPreferredWidth(width - (50 + 200 + 100 + 150));
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER); // Căn giữa dữ liệu trong các ô
        table.setDefaultRenderer(Object.class, centerRenderer);
    }

    public void addLineDataInTable(User n) {
        Vector data = new Vector();
        data.add(n.getId());
        data.add(n.getFullName());
        data.add(n.getName());
        data.add(n.getEmail());
        data.add((n.getIsAdmin() == 1) ? "Quản trị" : "Thí sinh");
        tableModel.addRow(data);
        tableModel.fireTableDataChanged();

    }

    @Override
    public void mouseClicked(MouseEvent e) {
        Object source = e.getSource();
        if (source == table) {
            int index = table.getSelectedRow();
            System.out.println(index);
            if (index != -1) { // Kiểm tra trước khi lấy dữ liệu
                TableModel model = table.getModel();
                int userID = (int) model.getValueAt(index, 0);
                int result = JOptionPane.showConfirmDialog(null, "Bạn muốn reset password tài khoản này?", "UserID: " + userID, JOptionPane.YES_NO_OPTION);
                if (result == JOptionPane.YES_OPTION) {
                    CustomerAlert c = new CustomerAlert("Thành công! \nĐã reset password về: 123", 1);
                    HomeScreen.inforAccount.setPassword("123");
                    UserBLL u = new UserBLL();
                    u.update(HomeScreen.inforAccount);
                }
            }

        } else if (source == btn_Search) {
            String text = input.getText();
            UserBLL userBLL = new UserBLL();
            ArrayList<User> list = userBLL.getList();
            if (!text.isEmpty()) {
                Iterator<User> iterator = list.iterator();

                while (iterator.hasNext()) {
                    User u = iterator.next();
                    if (!u.getFullName().toLowerCase().contains(text.toLowerCase()) && !String.valueOf(u.getId()).equals(text)) {
                        iterator.remove();  // Xóa phần tử nếu không chứa chuỗi tìm kiếm
                    }
                }
            }

            addDataInTable(list);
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
}
