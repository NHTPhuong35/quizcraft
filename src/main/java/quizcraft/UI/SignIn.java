/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package quizcraft.UI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.geom.Ellipse2D;
import java.util.ArrayList;
import javax.swing.border.EmptyBorder;
import quizcraft.BLL.UserBLL;
import quizcraft.BLL.User;

public class SignIn extends JFrame {

    private int width;
    private int height;

    public SignIn() {
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        width = toolkit.getScreenSize().width - 150;
        height = toolkit.getScreenSize().height - 100;
        init();
    }

    private void init() {
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setBounds(0, 0, width, height);

        // Layer image
        JLabel background = new JLabel(values.resizeImage(getClass().getResource("/images/background_sign_up.jpg"), width + 100, height + 50));
        background.setBounds(0, 0, width, height);

        // Layer SignUpPanel
        int w_signInPanel = width / 4 + 50;
        int h_signInPanel = height / 2 + 160;
        JPanel signInPanel = new SignInPanel(w_signInPanel, h_signInPanel);
        signInPanel.setBounds(70, (height - h_signInPanel) / 2, w_signInPanel, h_signInPanel);

        //Logo app
        JLabel logo = new JLabel(values.resizeImage(getClass().getResource("/images/logo_official.png"), 150, 60));
        logo.setBounds(15, 15, 150, 60);

        //btn exit
        JLabel btn_exit = new JLabel("X");
        btn_exit.setFont(new Font("Inter", Font.BOLD, 24));
        btn_exit.setBounds(width - 30, 15, 25, 25);
        btn_exit.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn_exit.setForeground(values.color_chinese_violet);
        btn_exit.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose(); // Đóng cửa sổ khi nhấn "X"
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                btn_exit.setForeground(values.color_thistle);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn_exit.setForeground(values.color_chinese_violet);
            }
        });

        layeredPane.add(background, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(logo, JLayeredPane.PALETTE_LAYER);
        layeredPane.add(btn_exit, JLayeredPane.PALETTE_LAYER);
        layeredPane.add(signInPanel, JLayeredPane.PALETTE_LAYER);
        add(layeredPane);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(width, height);
        setUndecorated(true);
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SignIn::new);
    }

    private class SignInPanel extends JPanel implements MouseListener {

        private int width;
        private int height;
        private JButton btn_google;
        private CircleButton btn_sign_in;
        private JLabel btn_sign_up;
        private JPanel P_password;
        private JLabel label;
        private boolean isSignIn = true;
        private InputTypeText usernamePane;
        private InputTypePassword passwordPane;
        private InputTypePassword retype_passwordPane;

        public SignInPanel(int w, int h) {
            width = w;
            height = h;
            init();
        }

        private void init() {
            setPreferredSize(new Dimension(width, height));
            setBackground(values.color_light_snow);
            setFocusable(true);
            setLayout(new FlowLayout(FlowLayout.CENTER, 0, 20));

            // Tiêu đề
            label = new JLabel("Đăng nhập", SwingConstants.CENTER);
            label.setFont(new Font("Inter", Font.BOLD, 27));
            label.setForeground(values.color_violet);
            label.setBorder(new EmptyBorder(25, 0, 15, 0));

            // JLayeredPane cho "Tên đăng nhập"
            usernamePane = new InputTypeText("Email", width - 40, 42, values.color_snow, values.color_thistle, values.color_violet);

            // JPanel cho "Mật khẩu": gom nhap mat khau hoac co the them nhap lai mat khau
            P_password = new JPanel(new FlowLayout());
            P_password.setBackground(values.color_light_snow);
            P_password.setOpaque(true);
            passwordPane = new InputTypePassword("Mật khẩu", width - 40, 42, values.color_snow, values.color_thistle, values.color_violet);
            P_password.add(passwordPane);

            // - or -
            JLabel or = new JLabel("- or -", SwingConstants.CENTER);
            or.setFont(new Font("Inter", Font.BOLD, 14));
            or.setForeground(values.color_chinese_violet);
            or.setPreferredSize(new Dimension(width, (int) or.getPreferredSize().getHeight()));

            //Nut Google
            btn_google = new JButton();
            ImageIcon icon_google = values.resizeImage(getClass().getResource("/images/icon-google.png"), 30, 30);
            btn_google.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            btn_google.setBackground(values.color_snow);
            btn_google.setPreferredSize(new Dimension(width - 40, 42));
            btn_google.setIcon(icon_google);
            btn_google.setFocusPainted(false);
            btn_google.setBorder(null);
            btn_google.addMouseListener(this);

            //Khoang cach giua nut google va nut Dang nhap
            JLabel distance = new JLabel("");
            distance.setPreferredSize(new Dimension(width, 10));
            // Nút "Đăng nhập"
            btn_sign_in = new CircleButton(55, "/images/right-arrow.png", "", values.color_chinese_violet);
            btn_sign_in.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            btn_sign_in.setBackground(values.color_chinese_violet);  // Màu nền của nút
            btn_sign_in.setForeground(Color.WHITE);  // Màu chữ của icon
            btn_sign_in.addMouseListener(this);

            //Btn ban chua co tai khoan
            btn_sign_up = new JLabel("<html><p style='margin: 5px 0;'><u>Bạn chưa có tài khoản?</u></p></html>", JLabel.CENTER);
            btn_sign_up.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            btn_sign_up.setForeground(values.color_chinese_violet);
            btn_sign_up.setFont(new Font("Inter", Font.PLAIN, 14));
            btn_sign_up.setPreferredSize(new Dimension(width, (int) btn_sign_up.getPreferredSize().getHeight()));
            btn_sign_up.addMouseListener(this);

            // Thêm thành phần vào JPanel
            add(label);
            add(usernamePane);
            add(P_password);
            add(or);
            add(btn_google);
            add(distance);
            add(btn_sign_in);
            add(btn_sign_up);
        }

        private void regexSignIn(String email, String pass) {
            if (email.isEmpty()) {
                CustomerAlert c = new CustomerAlert("Email không để trống", 2);
            } else if (pass.isEmpty()) {
                CustomerAlert c = new CustomerAlert("Mật khẩu không để trống", 2);
            } else {
                UserBLL userBLL = new UserBLL();

                if (!userBLL.checkEmail(email)) {
                    CustomerAlert c = new CustomerAlert("Email không hợp lệ!", 2);
                } else if (!userBLL.checkPassword(pass)) {
                    CustomerAlert c = new CustomerAlert("Mật khẩu từ 5 đến 10 ký tự, chứa ít nhất 1 chữ số và 1 ký tự đặc biệt!", 2);
                } else {
                    User u = userBLL.search(email);
                    if (u == null) {
                        CustomerAlert c = new CustomerAlert("Người dùng không tồn tại", 2);
                    } else {
//                        System.out.println("Hash nhập vào: " + userBLL.hashSHA256(pass));
//                        System.out.println("Hash trong DB: " + u.getPassword());
//
                        if (pass.equals(u.getPassword())) {
                            CustomerAlert c = new CustomerAlert("Đăng nhập thành công", 1);
                            dispose();
                            SwingUtilities.invokeLater(() -> new HomeScreen(u));
                        } else {
                            CustomerAlert c = new CustomerAlert("Mật khẩu không chính xác", 2);
                        }
                    }
                }

            }

        }

        private void regexSignUp(String email, String pass, String re_pass) {
            if (email.isEmpty()) {
                CustomerAlert c = new CustomerAlert("Email không để trống", 2);
            } else if (pass.isEmpty()) {
                CustomerAlert c = new CustomerAlert("Mật khẩu không để trống", 2);
            } else if (re_pass.isEmpty()) {
                CustomerAlert c = new CustomerAlert("Vui lòng nhập lại mật khẩu!", 2);
            } else if (!pass.equals(re_pass)) {
                CustomerAlert c = new CustomerAlert("Mật khẩu nhập lại không khớp!", 2);
            } else {
                UserBLL userBLL = new UserBLL();

                if (!userBLL.checkEmail(email)) {
                    CustomerAlert c = new CustomerAlert("Email không hợp lệ!", 2);
                } else if (!userBLL.checkPassword(pass)) {
                    CustomerAlert c = new CustomerAlert("Mật khẩu từ 5 đến 10 ký tự, chứa ít nhất 1 chữ số và 1 ký tự đặc biệt!", 2);
                } else {
                    User u = userBLL.search(email);
                    if (u == null) { //Chưa tồn tại email
                        CustomerAlert c = new CustomerAlert("Đăng kí thành công", 1);
                        usernamePane.setText(email);
                        passwordPane.setPassword(pass);
                        retype_passwordPane.setPassword("");
                        SignIn();
                        u = new User(1, "Ẩn danh", "Ẩn danh", email, userBLL.hashSHA256(pass), 0);
                        userBLL.add(u);
                    } else {
                        CustomerAlert c = new CustomerAlert("Email đã tồn tại! Vui lòng sử dụng email khác", 2);
                    }
                }

            }

        }

        private void SignIn() {
            P_password.removeAll();
            P_password.setPreferredSize(new Dimension(width, 50));
            P_password.add(passwordPane);
            label.setText("Đăng nhập");
            btn_sign_up.setText("<html><p style='margin: 5px 0;'><u>Bạn chưa có tài khoản?</u></p></html>");
            Rectangle bounds = getBounds();
            int x = bounds.x;         // Tọa độ X
            int y = bounds.y;         // Tọa độ Y
            int width = bounds.width; // Chiều rộng
            int height = bounds.height; // Chiều cao
            setBounds(x, y + 15, width, height - 60);
            isSignIn = !isSignIn;
            revalidate();
            repaint();
        }

        @Override
        public void mouseClicked(MouseEvent e) {
            Object source = e.getSource();
            if (source == btn_google) {
                btn_google.setBackground(values.color_thistle);
            } else if (source == btn_sign_in) {
                btn_sign_in.setBackground(values.color_thistle);
                String email = usernamePane.getText();
                String password = passwordPane.getPassword();
                System.out.println("e: " + email + ", p: " + password);
                if (isSignIn) {
                    regexSignIn(email, password);
                } else {
                    String re_password = retype_passwordPane.getPassword();
                    regexSignUp(email, password, re_password);
                }

            } else if (source == btn_sign_up) {

                if (isSignIn) {
                    passwordPane.setPlaceHolder("Mật khẩu");
                    retype_passwordPane = new InputTypePassword("Nhập lại mật khẩu", width - 40, 42, values.color_snow, values.color_thistle, values.color_violet);
                    P_password.add(retype_passwordPane);
                    P_password.setPreferredSize(new Dimension(width, 42 * 2 + 10));
                    label.setText("Đăng kí");
                    btn_sign_up.setText("<html><p style='margin: 5px 0;'><u>Đã có tài khoản?</u></p></html>");
                    Rectangle bounds = getBounds();
                    int x = bounds.x;         // Tọa độ X
                    int y = bounds.y;         // Tọa độ Y
                    int width = bounds.width; // Chiều rộng
                    int height = bounds.height; // Chiều cao
                    setBounds(x, y - 15, width, height + 60);
                    isSignIn = !isSignIn;
                    revalidate();
                    repaint();
                } else {
                    passwordPane.setPlaceHolder("Mật khẩu");
                    SignIn();
                }

            }
        }

        @Override
        public void mousePressed(MouseEvent e) {
        }

        @Override
        public void mouseReleased(MouseEvent e) {
        }

        @Override
        public void mouseEntered(MouseEvent e) {
            Object source = e.getSource();
            if (source == btn_google) {
                btn_google.setBackground(values.color_thistle);
            } else if (source == btn_sign_in) {
                btn_sign_in.setBackground(values.color_thistle);
            } else if (source == btn_sign_up) {
                System.out.println("Facebook button clicked!");
            }
        }

        @Override
        public void mouseExited(MouseEvent e) {
            Object source = e.getSource();
            if (source == btn_google) {
                btn_google.setBackground(values.color_snow);
            } else if (source == btn_sign_in) {
                btn_sign_in.setBackground(values.color_chinese_violet);
            } else if (source == btn_sign_up) {
                System.out.println("Facebook button clicked!");
            }
        }

    }

}
