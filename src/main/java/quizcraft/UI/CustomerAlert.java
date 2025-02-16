/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dialog;
import java.awt.Dimension;
import java.awt.Font;
import java.util.concurrent.atomic.AtomicInteger;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;

/**
 *
 * @author hp
 */
public class CustomerAlert {
    public CustomerAlert(String message, int type){
        Color background = new Color(2);
        Color textColor = new Color(2);
        switch (type) {
            case 1: //green
                background = Color.decode("#c1f3a8");
                textColor = Color.decode("#479e1a");
                break;
            case 2://red
                background = Color.decode("#f6bfbe");
                textColor = Color.decode("#e22825");
                break;
            case 3://yellow
                background = Color.decode("#f1f092");
                textColor = Color.decode("#b5a41e");
                break;
            case 4://blue
                background = Color.decode("#beebf6");
                textColor = Color.decode("#1a839e");
                break;
        }

        // Tạo JDialog
        JDialog alert = new JDialog();
        alert.setSize(500, 70);
        alert.setUndecorated(true);
        alert.setAlwaysOnTop(true);
        alert.setModalityType(Dialog.ModalityType.MODELESS);
        alert.setLocationRelativeTo(null);
        
        JPanel content = new JPanel();
        content.setLayout(new BorderLayout(5, 0));
        content.setBackground(background);
        content.setPreferredSize(new Dimension(400, 60));

        JLabel mess = new JLabel("<html><p style='word-wrap: break-word; padding: 5px;'>" + message + "</p></html>", JLabel.LEFT);
        mess.setForeground(textColor);
        mess.setBorder(new EmptyBorder(0, 10, 0, 0));
        mess.setFont(new Font("Inter", Font.PLAIN, 16));

        JButton btnClose = new JButton("X");
        btnClose.setFont(new Font("Inter", Font.BOLD, 16));
        btnClose.setBackground(background);
        btnClose.setBorder(new EmptyBorder(0, 10, 0, 10));

        btnClose.addActionListener(e -> alert.dispose());

        content.add(mess, BorderLayout.CENTER);
        content.add(btnClose, BorderLayout.EAST);

        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(false);
        progressBar.setValue(100);
        progressBar.setForeground(textColor);
        progressBar.setPreferredSize(new Dimension(400, 10));
        progressBar.setBorder(null);

        int timeRead = message.length() / 3 + 10;
        Timer timer = new Timer(timeRead, e -> {
            int value = progressBar.getValue();
            if (value > 0) {
                progressBar.setValue(value - 1);
            } else {
                alert.dispose();
            }
        });
        timer.start();

        alert.add(content, BorderLayout.NORTH);
        alert.add(progressBar, BorderLayout.SOUTH);

        alert.setVisible(true);

        // Hiệu ứng trượt từ trên xuống
        final int targetY = 60;
        AtomicInteger startY = new AtomicInteger(-alert.getHeight());
        alert.setLocation(alert.getX(), startY.get());

        Timer slideTimer = new Timer(10, e -> {
            if (startY.get() < targetY) {
                startY.set(startY.get() + 10);
                alert.setLocation(alert.getX(), startY.get());
            } else {
                ((Timer) e.getSource()).stop();
            }
        });
        slideTimer.start();
    }
}
