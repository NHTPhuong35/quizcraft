/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JTextArea;
import quizcraft.BLL.TestBLL;

public class EditStatusGUI extends JFrame {

    private int id;
    private String title;
    private String status;

    private JTextArea txtTitle;
    private JComboBox<String> cbStatus;
    private JButton btnUpdate, btnCancel;
    private ExamGUI createExam;

    public EditStatusGUI(int id, String title, String status, ExamGUI createExam) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.createExam = createExam;

        initUI();
    }

    private void initUI() {
        setTitle("Chỉnh sửa trạng thái");
        setSize(350, 220);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());
        getContentPane().setBackground(new Color(255, 235, 238));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Tiêu đề có thể xuống dòng
        txtTitle = new JTextArea("Đề thi: " + title);
        txtTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        txtTitle.setLineWrap(true);
        txtTitle.setWrapStyleWord(true);
        txtTitle.setEditable(false);
        txtTitle.setOpaque(false);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1;
        add(txtTitle, gbc);

        // ComboBox chọn trạng thái
        cbStatus = new JComboBox<>(new String[]{"Hiển thị", "Ẩn"});
        cbStatus.setSelectedItem(status);
        gbc.gridy = 1;
        add(cbStatus, gbc);

        // Nút Cập nhật
        btnUpdate = createStyledButton("Cập nhật", new Color(244, 143, 177), new Color(233, 30, 99));
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        add(btnUpdate, gbc);

        // Nút Hủy
        btnCancel = createStyledButton("Hủy", new Color(206, 147, 216), new Color(171, 71, 188));
        gbc.gridx = 1;
        add(btnCancel, gbc);

        // Sự kiện nút Cập nhật
        btnUpdate.addActionListener(e -> {
            String selectedStatus = (String) cbStatus.getSelectedItem();
            int Status = selectedStatus.equals("Hiển thị") ? 1 : 0;
            TestBLL testBLL = new TestBLL();
            testBLL.updateStatus(id, Status);
            if (createExam != null) {
                createExam.reload();
            }
            dispose();
        });

        // Sự kiện nút Hủy
        btnCancel.addActionListener(e -> dispose());

        setVisible(true);
    }

    private JButton createStyledButton(String text, Color bgColor, Color hoverColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(90, 25));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });

        return button;
    }
}
