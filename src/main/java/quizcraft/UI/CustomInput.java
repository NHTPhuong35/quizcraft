/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;

/**
 *
 * @author hp
 */
public class CustomInput extends JLayeredPane {
        public JLabel placeholder;

        public CustomInput(String placeholderText, int w, int h, Color background, Color text_holder, Color text) {
            setPreferredSize(new Dimension(w, h));
            setBackground(background); // Màu nền
            setOpaque(true);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

            placeholder = new JLabel(placeholderText);
            placeholder.setBounds(10, 10, w - 20, h / 2);
            placeholder.setForeground(text_holder);
            placeholder.setFont(new Font("Inter", Font.BOLD, 14));

            add(placeholder, JLayeredPane.PALETTE_LAYER);
        }
        
        public void setPlaceHolder(String s){
            placeholder.setText(s);
        }
    }
