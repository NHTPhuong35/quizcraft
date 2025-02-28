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
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Point;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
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
import javax.swing.JFileChooser;
import javax.swing.JList;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import quizcraft.BLL.UserBLL;
import quizcraft.BLL.User;

/**
 *
 * @author hp
 */
public class UsersGUI extends JPanel implements MouseListener {

    private int width;
    private int height;
    public DefaultTableModel tableModel;
    public JTable table;
    private Font F_headerTable = new Font("Inter", Font.BOLD, 16);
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
        JPanel east = new JPanel(new GridBagLayout());
        //Input + btn search
        input = new InputTypeText("Họ Tên, mã tài khoản", width / 3 + 30, 35, values.color_snow, values.color_thistle, Color.BLACK);
        btn_Search = new CircleButton(37, "/images/search.png", "", values.color_chinese_violet);
        center.add(input);
        center.add(new JLabel("  "));
        center.add(btn_Search);
        center.setBackground(values.color_light_snow);
        center.setOpaque(true);

        //btn import
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; // Cột 0
        gbc.gridy = 0; // Hàng 0
        gbc.weightx = 1.0; // Trọng số ngang
        gbc.weighty = 1.0; // Trọng số dọc
        gbc.anchor = GridBagConstraints.CENTER; // Căn giữa
        gbc.fill = GridBagConstraints.NONE; // Không kéo giãn button

        btn_Import = new JButton("Import");
        btn_Import.setIcon(values.resizeImage(getClass().getResource("/images/import.png"), 20, 20));
        btn_Import.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn_Import.addMouseListener(this);
        east.add(btn_Import, gbc);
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
        table.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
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

    private void showDialogImport() {
        // Panel chứa nội dung
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(230, 230, 230)); // Màu xám nhạt
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // Nội dung văn bản
        JLabel label1 = new JLabel("Chọn file excel theo định dạng sau: <name>.xlsx");
        JLabel label2 = new JLabel("Chọn file excel theo định dạng dữ liệu như sau:");

        label1.setFont(new Font("Arial", Font.PLAIN, 14));
        label2.setFont(new Font("Arial", Font.PLAIN, 14));

        // Load hình ảnh
        ImageIcon imageIcon = new ImageIcon(getClass().getResource("/images/requireImport.png")); // Đường dẫn ảnh
        JLabel imageLabel = new JLabel(imageIcon);

        // Nội dung văn bản
        JLabel label3 = new JLabel("FULLNAME không được để trống, yêu cầu gồm họ và tên");
        JLabel label4 = new JLabel("EMAIL không được để trống, yêu cầu đúng định dạng email, email không trùng");
        JLabel label5 = new JLabel("PASSWORD không được để trống, yêu cầu 5 đến 10 ký tự, chứa ít nhất 1 chữ số và 1 ký tự đặc biệt");

        label1.setFont(new Font("Arial", Font.PLAIN, 14));
        label2.setFont(new Font("Arial", Font.PLAIN, 14));

        // Căn chỉnh văn bản và hình ảnh
        label1.setAlignmentX(Component.LEFT_ALIGNMENT);
        label2.setAlignmentX(Component.LEFT_ALIGNMENT);
        imageLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        label3.setAlignmentX(Component.LEFT_ALIGNMENT);
        label4.setAlignmentX(Component.LEFT_ALIGNMENT);
        label5.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Thêm vào panel
        panel.add(label1);
        panel.add(Box.createVerticalStrut(8)); // Khoảng cách nhỏ
        panel.add(label2);
        panel.add(Box.createVerticalStrut(10)); // Khoảng cách giữa text và ảnh
        panel.add(imageLabel);
        panel.add(Box.createVerticalStrut(10)); // Khoảng cách giữa text và ảnh
        panel.add(label3);
        panel.add(Box.createVerticalStrut(8)); // Khoảng cách nhỏ
        panel.add(label4);
        panel.add(Box.createVerticalStrut(8)); // Khoảng cách nhỏ
        panel.add(label5);

        // Hiển thị hộp thoại YES/NO
        int result = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Lưu ý",
                JOptionPane.YES_OPTION,
                JOptionPane.INFORMATION_MESSAGE
        );

        // Xử lý kết quả
        if (result == JOptionPane.YES_OPTION) {
            JFileChooser fileChooser = new JFileChooser();
            int r = fileChooser.showOpenDialog(null);

            if (r == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                String nameFileSelected = selectedFile.getName();
                if (!nameFileSelected.endsWith(".xlsx")) {
                    CustomerAlert c = new CustomerAlert("Vui lòng chọn tệp có định dạng .xlsx", 2);
                    return;
                }
                if (!selectedFile.exists()) {
                    CustomerAlert c = new CustomerAlert("không tìm thấy tập tin đã chọn", 2);
                    return;
                }
                ArrayList<User> list = importExcel(selectedFile);
                ArrayList<String> passwordRegex = new ArrayList<>();
                ArrayList<String> fullnameRegex = new ArrayList<>();
                ArrayList<String> emailRegex = new ArrayList<>();
                Iterator<User> iterator = list.iterator();
                UserBLL uBLL = new UserBLL();

                while (iterator.hasNext()) {
                    User u = iterator.next();
                    if (u.getFullName().isBlank() || u.getEmail().isBlank() || u.getPassword().isBlank()) {
                        iterator.remove();
                        continue;
                    }
                    if (!uBLL.checkFullName(u.getFullName())) {
                        fullnameRegex.add(u.getFullName());
                        iterator.remove();
                        continue;
                    }
                    if (!uBLL.checkEmail(u.getEmail())) {
                        emailRegex.add(u.getEmail());
                        iterator.remove();
                        continue;
                    }
                    if (!uBLL.checkPassword(u.getPassword())) {
                        passwordRegex.add(u.getPassword());
                        iterator.remove();
                        continue;
                    }
                    if (uBLL.search(u.getEmail()) != null) {
                        emailRegex.add(u.getEmail());
                        iterator.remove();
                        continue;
                    }
                }
                for (User u : list) {
                    uBLL.add(u);
                }
                addDataInTable(uBLL.getList());
                CustomerAlert c = new CustomerAlert("Import thành công", 1);
                if (!emailRegex.isEmpty() || !fullnameRegex.isEmpty() || !passwordRegex.isEmpty()) {
                    showInValidUserDialog(emailRegex, fullnameRegex, passwordRegex);
                }

            }
        }
    }

    public ArrayList<User> importExcel(File f) {
        ArrayList<User> userList = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(f); Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0); // Lấy sheet đầu tiên
            int rowCount = sheet.getPhysicalNumberOfRows();

            for (int i = 1; i < rowCount; i++) { // Bỏ qua dòng tiêu đề
                Row row = sheet.getRow(i);
                if (row == null) {
                    continue;
                }

                String fullName = getCellValue(row.getCell(0)).trim();
                String email = getCellValue(row.getCell(1)).trim();
                String[] arr_fullname = fullName.split(" ");
                String name = arr_fullname[arr_fullname.length - 1];
                String password = getCellValue(row.getCell(2)).trim();

                boolean flag = true;
                for (User u : userList) {
                    if (u.getEmail().equals(email)) {
                        flag = false;
                    }
                }
                if (flag) {
                    userList.add(new User(1, name, fullName, email, password, 0));
                }

            }

        } catch (IOException e) {
        }
        return userList;
    }

    private String getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }
        return switch (cell.getCellType()) {
            case STRING ->
                cell.getStringCellValue();
            case NUMERIC ->
                String.valueOf((int) cell.getNumericCellValue());
            case BOOLEAN ->
                String.valueOf(cell.getBooleanCellValue());
            default ->
                "";
        };
    }

    public static void showInValidUserDialog(ArrayList<String> email, ArrayList<String> fullname, ArrayList<String> password) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(230, 230, 230)); // Màu xám nhạt
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // Nội dung văn bản
        JLabel label1 = new JLabel("Dưới đây là fullname, email, password không hợp lệ!");
        label1.setFont(new Font("Arial", Font.PLAIN, 14));

        //fullname
        JList<String> fullnameList = new JList<>(fullname.toArray(new String[0]));
        JScrollPane scrollPane1 = new JScrollPane(fullnameList);
        fullnameList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        // Căn chỉnh văn bản và hình ảnh
        label1.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Thêm vào panel
        panel.add(label1);
        panel.add(Box.createVerticalStrut(10)); // Khoảng cách nhỏ
        panel.add(scrollPane1);

        //email
        JList<String> emailList = new JList<>(email.toArray(new String[0]));
        JScrollPane scrollPane2 = new JScrollPane(emailList);
        emailList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        // Căn chỉnh văn bản và hình ảnh
        label1.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Thêm vào panel
        panel.add(Box.createVerticalStrut(10)); // Khoảng cách nhỏ
        panel.add(scrollPane2);

        //password
        JList<String> passwordList = new JList<>(password.toArray(new String[0]));
        JScrollPane scrollPane3 = new JScrollPane(passwordList);
        emailList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        // Căn chỉnh văn bản và hình ảnh
        label1.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Thêm vào panel
        panel.add(Box.createVerticalStrut(10)); // Khoảng cách nhỏ
        panel.add(scrollPane3);

        // Hiển thị hộp thoại YES/NO
        int result = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Lưu ý",
                JOptionPane.YES_OPTION,
                JOptionPane.INFORMATION_MESSAGE
        );

        // Xử lý kết quả
        if (result == JOptionPane.YES_OPTION) {

        }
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
                    CustomerAlert c = new CustomerAlert("Thành công! \nĐã reset password về: reset1!", 1);
                    UserBLL uBLL = new UserBLL();
                    User u = uBLL.search((String) model.getValueAt(index, 3));
                    u.setPassword(uBLL.hashSHA256("reset1!"));
                    uBLL.update(u);
                }
            }

        } else if (source == btn_Search) {
            String text = input.getText().trim();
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
        } else if (source == btn_Import) {
            showDialogImport();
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
