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
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import quizcraft.BLL.UserBLL;
import quizcraft.BLL.User;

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
    private JButton JB_update_Infor;
    private JButton JB_update_Pass;
    InputTypeText name;
    InputTypeText email;
    InputTypePassword old_pass;
    InputTypePassword new_pass;
    InputTypePassword re_new_pass;
    JLabel JL_name_Account;
    JLabel JL_hello_Account;

    public CenterHome(int w, int h) {
        width = w;
        height = h;
        setLayout(new BorderLayout(0, 0));
        setBackground(values.color_light_snow);
        setOpaque(true);
        setBorder(new EmptyBorder(0, 0, 10, 10));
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
        JL_name_Account = new JLabel(HomeScreen.inforAccount.getName());
        JL_name_Account.setFont(new Font("Inter", Font.BOLD, 16));
        int width_JP_infor = (int) JL_name_Account.getPreferredSize().getWidth() + 100;
        JL_name_Account.setForeground(values.color_violet);
        JL_name_Account.setPreferredSize(new Dimension(2 * width_JP_infor / 3, 30));
        JLabel JL_role = new JLabel((HomeScreen.inforAccount.getIsAdmin() == 1) ? "Quản trị" : "Thí sinh");
        JL_role.setForeground(values.color_thistle);
        JL_role.setFont(new Font("Inter", Font.BOLD, 14));
        JPanel centerInfor = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        centerInfor.setPreferredSize(new Dimension(2 * width_JP_infor / 3, 50));
        centerInfor.add(JL_name_Account);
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

        JL_hello_Account = new JLabel("     Xin Chào! " + HomeScreen.inforAccount.getFullName());
        JL_hello_Account.setFont(new Font("Inter", Font.BOLD, 19));
        JL_hello_Account.setPreferredSize(new Dimension((int) JL_hello_Account.getPreferredSize().getWidth(), 60));
        north.add(BorderLayout.CENTER, JL_hello_Account);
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
                showUpdateInforAccount(f);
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

    private JFrame showUpdateInforAccount(JFrame showInfor) {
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
        name = new InputTypeText(HomeScreen.inforAccount.getFullName(), width / 2 - 20, 50, Color.WHITE, values.color_dark_gray, Color.BLACK);
        email = new InputTypeText(HomeScreen.inforAccount.getEmail(), width / 2 - 20, 50, Color.WHITE, values.color_dark_gray, Color.BLACK);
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
        JB_update_Infor = new JButton("Lưu thay đổi");
        JB_update_Infor.setIcon(iconUpdate);
        JB_update_Infor.setPreferredSize(new Dimension(2 * width / 5, 40));
        JB_update_Infor.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String t_email = email.getText();
                String fullname = name.getText();
                if (t_email.isEmpty() && fullname.isEmpty()) {
                    CustomerAlert c = new CustomerAlert("Nhập thông tin cần đổi!", 3);
                } else {
                    UserBLL userBLL = new UserBLL();
                    if(!t_email.isEmpty() && !userBLL.checkEmail(t_email)){
                        CustomerAlert c = new CustomerAlert("Email không hợp lệ", 2);
                    }else if(!fullname.isEmpty() && !userBLL.checkFullName(fullname)){
                        CustomerAlert c = new CustomerAlert("Vui lòng nhập họ và tên!", 2);
                    }else if(userBLL.search(t_email) != null){
                        CustomerAlert c = new CustomerAlert("Email đã tồn tại!", 2);
                    }else{
                        if (!t_email.isEmpty()) {
                        HomeScreen.inforAccount.setEmail(t_email);
                    }
                    if (!fullname.isEmpty()) {
                        HomeScreen.inforAccount.setFullName(fullname);
                    }
                    
                    userBLL.update(HomeScreen.inforAccount);
                    CustomerAlert c = new CustomerAlert("Lưu thành công!", 1);
                    f.dispose();
                    showInfor.dispose();
                    JL_hello_Account.setText("     Xin Chào! "+fullname);
                    JL_name_Account.setText(HomeScreen.inforAccount.getName());
                    }
                    
                }

            }
        });
        JP_wrapBtn.add(JB_update_Infor);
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
        old_pass = new InputTypePassword("Nhập mật khẩu hiện tại", width / 2 - 20, 50, Color.WHITE, values.color_dark_gray, Color.BLACK);
        new_pass = new InputTypePassword("Nhập mật khẩu mới", width / 2 - 20, 50, Color.WHITE, values.color_dark_gray, Color.BLACK);
        re_new_pass = new InputTypePassword("Nhập lại mật khẩu mới", width / 2 - 20, 50, Color.WHITE, values.color_dark_gray, Color.BLACK);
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
        JB_update_Pass = new JButton("Lưu thay đổi");
        JB_update_Pass.setIcon(iconUpdate);
        JB_update_Pass.setPreferredSize(new Dimension(2 * width / 5, 40));
        JB_update_Pass.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String t_old_pass = old_pass.getPassword();
                String t_new_pass = new_pass.getPassword();
                String t__re_new_pass = re_new_pass.getPassword();
                UserBLL uBLL = new UserBLL();
                if (t_old_pass.isEmpty() || t_new_pass.isEmpty() || t__re_new_pass.isEmpty()) {
                    CustomerAlert c = new CustomerAlert("Vui lòng nhập đầy đủ các trường!", 3);
                }else if(!uBLL.checkPassword(t_new_pass) || !uBLL.checkPassword(t_old_pass) || !uBLL.checkPassword(t__re_new_pass)){
                     CustomerAlert c = new CustomerAlert("Mật khẩu từ 5 đến 10 ký tự, chứa ít nhất 1 chữ số và 1 ký tự đặc biệt!", 2);
                } else {

                    if (!uBLL.hashSHA256(t_old_pass).equals(HomeScreen.inforAccount.getPassword())) {
                        CustomerAlert c = new CustomerAlert("Mật khẩu hiện tại không chính xác!", 2);
                    } else if (!uBLL.hashSHA256(t_new_pass).equals(uBLL.hashSHA256(t__re_new_pass))) {
                        CustomerAlert c = new CustomerAlert("Mật khẩu nhập lại không chính xác!", 2);
                    } else {
                        HomeScreen.inforAccount.setPassword(uBLL.hashSHA256(t_new_pass));
                        UserBLL userBLL = new UserBLL();
                        userBLL.update(HomeScreen.inforAccount);
                        CustomerAlert c = new CustomerAlert("Lưu thành công!", 1);
                        f.dispose();
                    }

                }

            }
        });
        JP_wrapBtn.add(JB_update_Pass);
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
        } else {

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
