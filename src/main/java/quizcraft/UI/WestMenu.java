/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class WestMenu extends JPanel {

    private int width;
    private int height;
    private String[] listChucNang;
    private Font F_title = new Font("Inter", Font.PLAIN, 15);
    private JPanel JP_rectangle;
    private int rectangleY = 5; // Vị trí ban đầu của JP_rectangle
    private JLabel[] JL_chucnangs; // Mảng lưu các JLabel chức năng
    private Color colorDefault = values.color_thistle; // Màu mặc định
    private Color colorSelected = values.color_violet; // Màu khi được chọn
    private boolean isAnimate = false;

    public WestMenu(int w, int h) {
        width = w;
        height = h;

        if (HomeScreen.inforAccount.getIsAdmin() == 1) {
            listChucNang = new String[]{"Đề thi", "Chủ đề", "Câu hỏi", "Người dùng", "Thống kê"};
        } else {
            listChucNang = new String[]{"Đề thi", "Lịch sử"};
        }
        JL_chucnangs = new JLabel[listChucNang.length]; // Khởi tạo mảng JLabel
        init();
    }

    private void init() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.WHITE);
        setOpaque(true);

        JLabel logo = new JLabel(values.resizeImage(getClass().getResource("/images/logo_official.png"), 120, 50));
        logo.setBorder(new EmptyBorder(25, 0, 25, 0));
        add(BorderLayout.NORTH, logo);

        JLayeredPane Layer_chucnang = new JLayeredPane();

        JPanel JP_center = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        JP_center.setBackground(Color.WHITE);
        JP_center.setOpaque(true);

        for (int i = 0; i < listChucNang.length; i++) {

            JL_chucnangs[i] = new JLabel(listChucNang[i]);
            JL_chucnangs[i].setPreferredSize(new Dimension(width - 30, 50));

            String name_icon = "";
            switch (listChucNang[i]) {
                case "Đề thi":
                    name_icon += "exam.png";
                    break;
                case "Chủ đề":
                    name_icon += "topic.png";
                    break;
                case "Câu hỏi":
                    name_icon += "question.png";
                    break;
                case "Lịch sử":
                    name_icon += "result.png";
                    break;
                case "Người dùng":
                    name_icon += "user.png";
                    break;
                case "Thống kê":
                    name_icon += "analytics.png";
                    break;
            }
            ImageIcon icon = values.resizeImage(getClass().getResource("/images/" + name_icon), 25, 25);
            JL_chucnangs[i].setIcon(icon);
            JL_chucnangs[i].setFont(F_title);
            JL_chucnangs[i].setForeground(colorDefault);
            JL_chucnangs[i].setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            if (i == 0) {
                JL_chucnangs[i].setFont(new Font("Inter", Font.BOLD, 16));
                JL_chucnangs[i].setForeground(colorSelected);
            }

            // Thêm sự kiện click cho từng chức năng
            final int index = i;
            JL_chucnangs[i].addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (!isAnimate) {
                        isAnimate = !isAnimate;
                        animateRectangle(index * 50 + 5);
                        highlightSelected(index);
                        handleItemSelected(listChucNang[index]);
                    }
                }
            });

            JP_center.add(JL_chucnangs[i]);
        }

        JP_center.setBounds(0, 0, width, listChucNang.length * 50 + 50);
        Layer_chucnang.add(JP_center, JLayeredPane.DEFAULT_LAYER);

        // Thanh highlight di chuyển
        JP_rectangle = new JPanel();
        JP_rectangle.setBackground(values.color_violet);
        JP_rectangle.setOpaque(true);
        JP_rectangle.setBounds(width - 5, rectangleY, 5, 40);
        Layer_chucnang.add(JP_rectangle, JLayeredPane.PALETTE_LAYER);

        add(BorderLayout.CENTER, Layer_chucnang);
    }

    // Hiệu ứng animation di chuyển JP_rectangle
    private void animateRectangle(int targetY) {
        Timer timer = new Timer(5, null);
        timer.addActionListener(e -> {
            if (rectangleY < targetY) {
                rectangleY += 5; // Dịch chuyển xuống
                if (rectangleY > targetY) {
                    rectangleY = targetY;
                }
            } else if (rectangleY > targetY) {
                rectangleY -= 5; // Dịch chuyển lên
                if (rectangleY < targetY) {
                    rectangleY = targetY;
                }
            } else {

                timer.stop(); // Dừng khi đạt vị trí mong muốn
                isAnimate = !isAnimate;
            }
            JP_rectangle.setBounds(width - 5, rectangleY, 5, 40);
            repaint();
        });
        timer.start();
    }

    // Đổi màu khi chức năng được chọn
    private void highlightSelected(int selectedIndex) {
        for (int i = 0; i < JL_chucnangs.length; i++) {
            if (i == selectedIndex) {
                JL_chucnangs[i].setFont(new Font("Inter", Font.BOLD, 16));
                JL_chucnangs[i].setForeground(colorSelected);
            } else {
                JL_chucnangs[i].setFont(F_title);
                JL_chucnangs[i].setForeground(colorDefault);
            }
        }
    }

    private void handleItemSelected(String selected) {
        int w = CenterHome.center.getWidth();
        int h = CenterHome.center.getHeight();
        switch (selected) {
            case "Người dùng":
                CenterHome.setCenterContent(new UsersGUI(w, h));
                break;
            case "Đề thi":
                if (HomeScreen.inforAccount.getIsAdmin() == 1) {
                    CenterHome.setCenterContent(new ExamGUI(w, h));
                } else if (HomeScreen.inforAccount.getIsAdmin() == 0) {
                    CenterHome.setCenterContent(new ExamListGUI(HomeScreen.inforAccount.getId(),w,h));
                    System.out.println(HomeScreen.inforAccount.getId());
                }

                break;
            case "Câu hỏi":
                CenterHome.setCenterContent(new JPanel());
                break;
            case "Lịch sử":
                CenterHome.setCenterContent(new ResultGUI(w, h));
                break;
            case "Thống kê":
                CenterHome.setCenterContent(new JPanel());
                break;
            case "Chủ đề":
                CenterHome.setCenterContent(new TopicGUI(w, h));
                break;
        }
    }
}
