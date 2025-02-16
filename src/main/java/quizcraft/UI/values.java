/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package quizcraft.UI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dialog;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JProgressBar;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;

/**
 *
 * @author hp
 */
public class values {

    public static Color color_light_snow = Color.decode("#F7F0F2");
    public static Color color_snow = Color.decode("#F1EBED");
    public static Color color_thistle = Color.decode("#C8B8DB");
    public static Color color_chinese_violet = Color.decode("#70587C");
    public static Color color_violet = Color.decode("#502F4C");
    public static Color color_dark_gray = Color.decode("#D9D9D9");

    public static ImageIcon resizeImage(URL pathImage, int w, int h) {
        try {
            // Đọc hình ảnh gốc từ tệp
            BufferedImage originalImage = ImageIO.read(pathImage);

            // Tạo hình ảnh mới với kích thước đã chỉ định
            Image resizedImage = originalImage.getScaledInstance(w, h, Image.SCALE_SMOOTH);

            // Chuyển đổi hình ảnh đã thay đổi kích thước thành BufferedImage
            BufferedImage outputImage = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = outputImage.createGraphics();
            g2d.drawImage(resizedImage, 0, 0, null);
            g2d.dispose();
            return new ImageIcon(outputImage);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public JDialog CustomerAlert(String message, int type) {
        Color background = new Color(2);
        Color textColor = new Color(2);
        
        switch (type) {
            case 1:
                background = Color.decode("#c1f3a8");
                textColor = Color.decode("#479e1a");
                break;
            case 2:
                background = Color.decode("#f6bfbe");
                textColor = Color.decode("#e22825");
                break;
            case 3:
                background = Color.decode("#f1f092");
                textColor = Color.decode("#b5a41e");
                break;
            case 4:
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

        return alert;
    }



    
}
