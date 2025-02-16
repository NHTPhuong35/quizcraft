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
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.border.EmptyBorder;
import quizcraft.DAL.User;

/**
 *
 * @author hp
 */
public class CenterHome extends JPanel implements MouseListener {

    
    public JPanel north;
    public static JPanel center;
    private JButton JB_more;
    private int width;
    private int height;

    public CenterHome(int w, int h) {
        width = w;
        height = h;
        setLayout(new BorderLayout(0, 0));
        setBackground(values.color_light_snow);
        setOpaque(true);
        setBorder(new EmptyBorder(0,0,0,10));
        init();
    }

    public void init() {
        createNorth();
        add(BorderLayout.NORTH, north);
        center = new JPanel();
        add(BorderLayout.CENTER, center);
    }

    private void createNorth() {
        north = new JPanel(new BorderLayout(0, 0));
        north.setBackground(values.color_light_snow);
        north.setOpaque(true);

        JPanel JP_infor = new JPanel(new BorderLayout(0, 0));
        JLabel JL_name = new JLabel(HomeScreen.inforAccount.getName());
        JL_name.setFont(new Font("Inter", Font.BOLD, 16));
        int width_JP_infor = (int) JL_name.getPreferredSize().getWidth() + 80;
        JL_name.setForeground(values.color_violet);
        JL_name.setPreferredSize(new Dimension(2 * width_JP_infor / 3, 30));
        JLabel JL_role = new JLabel((HomeScreen.inforAccount.getIsAdmin() == 1) ? "Quản trị" : "Thí sinh");
        JL_role.setForeground(values.color_thistle);
        JL_role.setFont(new Font("Inter", Font.BOLD, 14));
        JPanel centerInfor = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        centerInfor.setPreferredSize(new Dimension(2 * width_JP_infor / 3, 50));
        centerInfor.add(JL_name);
        centerInfor.add(JL_role);
        centerInfor.setBackground(values.color_light_snow);
        centerInfor.setOpaque(true);
        centerInfor.setBorder(new EmptyBorder(5, 10, 0, 0));
        JP_infor.add(BorderLayout.CENTER, centerInfor);

        JB_more = new JButton("");
        JB_more.setBackground(values.color_light_snow);
        JB_more.setOpaque(true);
        JB_more.setIcon(values.resizeImage(getClass().getResource("/images/dropdown.png"), 20, 20));
        JB_more.setForeground(values.color_thistle);
        JB_more.setBorder(new EmptyBorder(5, 10, 5, 10));
        JB_more.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        JB_more.addMouseListener(this);
        JP_infor.add(BorderLayout.EAST, JB_more);
        JP_infor.setPreferredSize(new Dimension(width_JP_infor, 50));

        JLabel hello = new JLabel("     Xin Chào! " + HomeScreen.inforAccount.getFullName());
        hello.setFont(new Font("Inter", Font.BOLD, 19));
        hello.setPreferredSize(new Dimension((int) hello.getPreferredSize().getWidth(), 60));
        north.add(BorderLayout.WEST, hello);
        north.add(BorderLayout.EAST, JP_infor);
    }

    private JFrame showInforAccount() {
        int width = 450;
        JFrame f = new JFrame();
        f.setLayout(new BorderLayout());
        JPanel northBar = new JPanel(new BorderLayout());
        northBar.setBackground(Color.WHITE);
        northBar.setOpaque(true);
        northBar.setBorder(new EmptyBorder(10, 20, 10, 10));
        Font F_title = new Font("Inter", Font.BOLD, 17);
        JLabel north_title = new JLabel("Thông tin tài khoản");
        north_title.setFont(F_title);
        north_title.setPreferredSize(new Dimension(2 * width / 3, 30));
        JButton north_exit = new JButton("X");
        north_exit.setFont(F_title);
        north_exit.setBackground(Color.WHITE);
        north_exit.setBorder(null);
        north_exit.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        north_exit.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                f.dispose();
            }
        });

        northBar.add(BorderLayout.CENTER, north_title);
        northBar.add(BorderLayout.EAST, north_exit);
        f.add(BorderLayout.NORTH, northBar);

        //Content
        String[] titleInfor = {"Tên người dùng", "Vai trò", "Email"};
        int rows = titleInfor.length;
        JPanel centerContent = new JPanel(new GridLayout(rows, 2));
        centerContent.setBorder(new EmptyBorder(10, 20, 10, 10));
        centerContent.setBackground(values.color_dark_gray);
        centerContent.setOpaque(true);
        Font F_value = new Font("Inter", Font.BOLD, 15);
        for (int i = 0; i < titleInfor.length; i++) {
            centerContent.add(new JLabel(titleInfor[i]));
            JLabel value = new JLabel("");
            switch (i) {
                case 0:
                    value.setText(HomeScreen.inforAccount.getFullName());
                    break;
                case 1:
                    value.setText((HomeScreen.inforAccount.getIsAdmin() == 1) ? "Quản trị" : "Thí sinh");
                    break;
                case 2:
                    value.setText(HomeScreen.inforAccount.getEmail());
                    break;
            }

            value.setFont(F_value);
            centerContent.add(value);
        }
        f.add(BorderLayout.CENTER, centerContent);

        //Btn update
        JPanel JP_wrapBtn = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JP_wrapBtn.setBackground(values.color_dark_gray);
        JP_wrapBtn.setOpaque(true);
        ImageIcon iconUpdate = values.resizeImage(getClass().getResource("/images/pencil.png"), 25, 25);
        JButton JB_update = new JButton("Cập nhật");
        JB_update.setIcon(iconUpdate);
        JB_update.setPreferredSize(new Dimension(2 * width / 5, 40));
        JP_wrapBtn.add(JB_update);
        JP_wrapBtn.setBorder(new EmptyBorder(10, 0, 10, 0));
        JB_update.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                showUpdateInforAccount();
            }
        });
        f.add(BorderLayout.SOUTH, JP_wrapBtn);

//        f.getContentPane().setBackground();
        f.setSize(width, 80 * rows);
        f.setUndecorated(true);
        f.setResizable(false);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
        return f;
    }

    private JFrame showUpdateInforAccount() {
        int width = 500;
        JFrame f = new JFrame();
        f.setLayout(new BorderLayout());
        JPanel northBar = new JPanel(new BorderLayout());
        northBar.setBackground(Color.WHITE);
        northBar.setOpaque(true);
        northBar.setBorder(new EmptyBorder(10, 20, 10, 10));
        Font F_title = new Font("Inter", Font.BOLD, 17);
        JLabel north_title = new JLabel("Cập nhật tài khoản");
        north_title.setFont(F_title);
        north_title.setPreferredSize(new Dimension(2 * width / 3, 30));
        JButton north_exit = new JButton("X");
        north_exit.setFont(F_title);
        north_exit.setBackground(Color.WHITE);
        north_exit.setBorder(null);
        north_exit.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        north_exit.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                f.dispose();
            }
        });

        northBar.add(BorderLayout.CENTER, north_title);
        northBar.add(BorderLayout.EAST, north_exit);
        f.add(BorderLayout.NORTH, northBar);

        //Content
        String[] titleInfor = {"Tên người dùng", "Email"};
        int rows = titleInfor.length;
        JPanel centerContent = new JPanel(new GridLayout(rows, 2, 0, 10));
        centerContent.setBorder(new EmptyBorder(10, 20, 10, 10));
        centerContent.setBackground(values.color_dark_gray);
        centerContent.setOpaque(true);
        InputTypeText name = new InputTypeText(HomeScreen.inforAccount.getFullName(), width / 2 - 20, 50, Color.WHITE, values.color_dark_gray, Color.BLACK);
        InputTypeText email = new InputTypeText(HomeScreen.inforAccount.getEmail(), width / 2 - 20, 50, Color.WHITE, values.color_dark_gray, Color.BLACK);
        for (int i = 0; i < titleInfor.length; i++) {
            centerContent.add(new JLabel(titleInfor[i]));
            switch (i) {
                case 0:
                    centerContent.add(name);
                    break;
                case 1:
                    centerContent.add(email);
                    break;
            }

        }
        f.add(BorderLayout.CENTER, centerContent);

        //Btn update
        JPanel JP_wrapBtn = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JP_wrapBtn.setBackground(values.color_dark_gray);
        JP_wrapBtn.setOpaque(true);
        ImageIcon iconUpdate = values.resizeImage(getClass().getResource("/images/save.png"), 25, 25);
        JButton JB_update = new JButton("Lưu thay đổi");
        JB_update.setIcon(iconUpdate);
        JB_update.setPreferredSize(new Dimension(2 * width / 5, 40));
        JP_wrapBtn.add(JB_update);
        JP_wrapBtn.setBorder(new EmptyBorder(10, 0, 10, 0));
        f.add(BorderLayout.SOUTH, JP_wrapBtn);

//        f.getContentPane().setBackground();
        f.setSize(width, 80 * (rows + 1));
        f.setUndecorated(true);
        f.setResizable(false);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
        return f;
    }

    private JFrame showChangePassword() {
        int width = 500;
        JFrame f = new JFrame();
        f.setLayout(new BorderLayout());
        JPanel northBar = new JPanel(new BorderLayout());
        northBar.setBackground(Color.WHITE);
        northBar.setOpaque(true);
        northBar.setBorder(new EmptyBorder(10, 20, 10, 10));
        Font F_title = new Font("Inter", Font.BOLD, 17);
        JLabel north_title = new JLabel("Đổi mật khẩu");
        north_title.setFont(F_title);
        north_title.setPreferredSize(new Dimension(2 * width / 3, 30));
        JButton north_exit = new JButton("X");
        north_exit.setFont(F_title);
        north_exit.setBackground(Color.WHITE);
        north_exit.setBorder(null);
        north_exit.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        north_exit.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                f.dispose();
            }
        });

        northBar.add(BorderLayout.CENTER, north_title);
        northBar.add(BorderLayout.EAST, north_exit);
        f.add(BorderLayout.NORTH, northBar);

        //Content
        String[] titleInfor = {"Mật khẩu", "", ""};
        int rows = titleInfor.length;
        JPanel centerContent = new JPanel(new GridLayout(rows, 2, 0, 10));
        centerContent.setBorder(new EmptyBorder(10, 20, 10, 10));
        centerContent.setBackground(values.color_dark_gray);
        centerContent.setOpaque(true);
        InputTypePassword old_pass = new InputTypePassword("Nhập mật khẩu cũ", width / 2 - 20, 50, Color.WHITE, values.color_dark_gray, Color.BLACK);
        InputTypePassword new_pass = new InputTypePassword("Nhập mật khẩu mới", width / 2 - 20, 50, Color.WHITE, values.color_dark_gray, Color.BLACK);
        InputTypePassword re_new_pass = new InputTypePassword("Nhập lại mật khẩu mới", width / 2 - 20, 50, Color.WHITE, values.color_dark_gray, Color.BLACK);
        for (int i = 0; i < titleInfor.length; i++) {
            centerContent.add(new JLabel(titleInfor[i]));
            switch (i) {
                case 0:
                    centerContent.add(old_pass);
                    break;
                case 1:
                    centerContent.add(new_pass);
                    break;
                case 2:
                    centerContent.add(re_new_pass);
                    break;
            }

        }
        f.add(BorderLayout.CENTER, centerContent);

        //Btn update
        JPanel JP_wrapBtn = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JP_wrapBtn.setBackground(values.color_dark_gray);
        JP_wrapBtn.setOpaque(true);
        ImageIcon iconUpdate = values.resizeImage(getClass().getResource("/images/save.png"), 25, 25);
        JButton JB_update = new JButton("Lưu thay đổi");
        JB_update.setIcon(iconUpdate);
        JB_update.setPreferredSize(new Dimension(2 * width / 5, 40));
        JP_wrapBtn.add(JB_update);
        JP_wrapBtn.setBorder(new EmptyBorder(10, 0, 10, 0));
        f.add(BorderLayout.SOUTH, JP_wrapBtn);

//        f.getContentPane().setBackground();
        f.setSize(width, 80 * rows + 50);
        f.setUndecorated(true);
        f.setResizable(false);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
        return f;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        Object source = e.getSource();
        if (source == JB_more) {
//          
            String[] title = {"Thông tin cá nhân", "Đổi mật khẩu"};
            JPopupMenu popupMenu = new JPopupMenu();
            JMenuItem[] listItem = new JMenuItem[2];
            Font F_tittle = new Font("Inter", Font.PLAIN, 15);
            for (int i = 0; i < 2; i++) {
                listItem[i] = new JMenuItem(title[i]);
                listItem[i].setFont(F_tittle);
                listItem[i].setForeground(values.color_violet);
                listItem[i].setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                switch (i) {
                    case 0:
                        listItem[i].addActionListener(x -> showInforAccount());

                        break;
                    case 1:
                        listItem[i].addActionListener(x -> showChangePassword());
                        break;
                }
                popupMenu.add(listItem[i]);
            }
            popupMenu.show(JB_more, 0, JB_more.getHeight());
        }
    }

    public static void setCenterContent(JPanel p) {
        center.removeAll();
        center.add(p);
        center.validate();
        center.repaint();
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
