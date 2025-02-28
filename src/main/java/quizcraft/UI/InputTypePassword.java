/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPasswordField;

/**
 *
 * @author hp
 */
public class InputTypePassword extends CustomInput {

        private JPasswordField passwordField;

        public InputTypePassword(String placeholderText, int w, int h, Color background, Color text_holder,  Color text) {
            super(placeholderText, w, h, background, text_holder, text);
            passwordField = new JPasswordField();
            passwordField.setBounds(10, 10, w - 45, h / 2);
            passwordField.setBorder(null);
            passwordField.setBackground(background);
            passwordField.setForeground(text);
            passwordField.setFont(new Font("Inter", Font.PLAIN, 14));
            passwordField.setEchoChar('*'); // Hiển thị dấu * khi nhập

            // Tạo JLabel cho biểu tượng con mắt (eye icon)
            JLabel eyeIcon = new JLabel(values.resizeImage(getClass().getResource("/images/eyes_hide.png"), 25, 25), JLabel.CENTER);
            eyeIcon.setBounds(w - 30, h / 4, h / 2, h / 2); // Vị trí biểu tượng con mắt
            eyeIcon.setVisible(false); // Mặc định không hiển thị

            // Khi có focus vào trường nhập liệu
            passwordField.addFocusListener(new java.awt.event.FocusAdapter() {
                @Override
                public void focusGained(java.awt.event.FocusEvent e) {
                    placeholder.setVisible(false);
                    setBorder(BorderFactory.createLineBorder(Color.BLACK, 1)); // Thêm viền khi được focus
                    eyeIcon.setVisible(true); // Hiển thị biểu tượng con mắt khi có focus
                }

                @Override
                public void focusLost(java.awt.event.FocusEvent e) {
                    if (passwordField.getPassword().length == 0) {
                        placeholder.setVisible(true); // Hiển thị lại placeholder nếu không có nội dung
                    }
                    setBorder(null); // Xóa viền khi mất focus
                    eyeIcon.setVisible(false); // Ẩn biểu tượng con mắt khi mất focus
                }
            });

            // Tạo hành động khi click vào biểu tượng con mắt (eye icon)
            eyeIcon.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    // Nếu đang ẩn mật khẩu thì hiển thị rõ, nếu không thì ẩn lại
                    if (passwordField.getEchoChar() == '*') {
                        passwordField.setEchoChar((char) 0); // Hiển thị văn bản
                        eyeIcon.setIcon(values.resizeImage(getClass().getResource("/images/eyes_show.png"), 25, 25));
                    } else {
                        passwordField.setEchoChar('*'); // Ẩn mật khẩu
                        eyeIcon.setIcon(values.resizeImage(getClass().getResource("/images/eyes_hide.png"), 25, 25));
                    }
                }
            });

            // Thêm các thành phần vào JLayeredPane
            add(passwordField, JLayeredPane.DEFAULT_LAYER);
            add(eyeIcon, JLayeredPane.PALETTE_LAYER);
        }

        public String getPassword() {
            char[] password = passwordField.getPassword(); // Lấy mật khẩu dưới dạng char[]
            String passwordString = new String(password); // Chuyển char[] thành String (nếu cần)

            // Xóa mảng password để tăng bảo mật
            java.util.Arrays.fill(password, '\0');
            return passwordString.trim();
        }
        
        public void setPassword(String p){
            passwordField.setText(p);
        }
    }
