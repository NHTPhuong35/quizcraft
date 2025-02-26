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
import javax.swing.JLabel;
import quizcraft.BLL.TestBLL;

public class EditStatusGUI extends JFrame {

    private int id;
    private String title;
    private String status;

    private JLabel lblTitle;
    private JComboBox<String> cbStatus;
    private JButton btnUpdate, btnCancel;
    private CreateExam createExam;

    public EditStatusGUI(int id, String title, String status, CreateExam createExam) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.createExam= createExam;

        setTitle("Chỉnh sửa trạng thái");
        setSize(350, 180);
        setResizable(false); 
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());
        getContentPane().setBackground(new Color(255, 235, 238)); // Màu hồng nhạt hơn

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        lblTitle = new JLabel("Đề thi: " + title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(lblTitle, gbc);

        cbStatus = new JComboBox<>(new String[]{"Hiển thị", "Ẩn"});
        cbStatus.setSelectedItem(status);
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        add(cbStatus, gbc);
        if (status.equals("Hiển thị")) {
            cbStatus.setSelectedItem("Hiển thị");
        } else {
            cbStatus.setSelectedItem("Ẩn");
        }

        btnUpdate = createStyledButton("Cập nhật", new Color(244, 143, 177), new Color(233, 30, 99));
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        add(btnUpdate, gbc);

        btnCancel = createStyledButton("Hủy", new Color(206, 147, 216), new Color(171, 71, 188));
        gbc.gridx = 1;
        add(btnCancel, gbc);

        btnUpdate.addActionListener(e -> {
            Object selectedObject = cbStatus.getSelectedItem();
            if (selectedObject instanceof String) {
                String selectedStatus = (String) selectedObject;
                int Status = selectedStatus.equals("Hiển thị") ? 1 : 0;
                TestBLL testBLL = new TestBLL();
                testBLL.updateStatus(id, Status);
                if(createExam != null){
                    createExam.reload();
                }
            }
            dispose(); 
        });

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
        button.setPreferredSize(new Dimension(100, 35)); 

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
