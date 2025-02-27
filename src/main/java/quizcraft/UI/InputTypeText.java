/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLayeredPane;
import javax.swing.JTextField;

/**
 *
 * @author hp
 */
public class InputTypeText extends CustomInput {

        private JTextField textField;

        public InputTypeText(String placeholderText, int w, int h, Color background, Color text_holder,  Color text) {
            super(placeholderText, w, h,background, text_holder, text);
            textField = new JTextField();
            textField.setBounds(10, 10, w - 20, h / 2);
            textField.setBorder(null);
            textField.setBackground(background);
            textField.setForeground(text);
            textField.setFont(new Font("Inter", Font.PLAIN, 14));

            textField.addFocusListener(new java.awt.event.FocusAdapter() {
                @Override
                public void focusGained(java.awt.event.FocusEvent e) {
                    placeholder.setVisible(false);
                    setBorder(BorderFactory.createLineBorder(Color.BLACK, 1)); // Thêm viền khi được focus
                }

                @Override
                public void focusLost(java.awt.event.FocusEvent e) {
                    if (textField.getText().trim().isEmpty()) {
                        placeholder.setVisible(true); // Hiển thị lại placeholder nếu trống
                    }
                    setBorder(null); // Xóa viền khi mất focus (bất kể nội dung)
                }
            });
            add(textField, JLayeredPane.DEFAULT_LAYER);
        }

        public String getText() {
            return textField.getText().trim();
        }
        
        public void setText(String s){
            textField.setText(s);
        }
    }
