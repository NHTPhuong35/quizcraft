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
import java.awt.Toolkit;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import quizcraft.BLL.User;
import static quizcraft.UI.CenterHome.center;
import static quizcraft.UI.CenterHome.setCenterContent;

/**
 *
 * @author hp
 */
public class HomeScreen extends JFrame implements MouseListener {

    public static User inforAccount;
    private int width;
    private int height;
    private JButton btn_exit;
    private JButton btn_minimum;
    private WestMenu westMenu;
    private CenterHome centerHome;
    private JButton btn_logOut;

    public HomeScreen(User u) {
        inforAccount = new User(u);
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        width = toolkit.getScreenSize().width;
        height = toolkit.getScreenSize().height - 50;

        //Nen xam trong suot
        //Thanh btn exit, minimum
        //Left menu
        westMenu = new WestMenu(width / 6, height);

        //Content
        centerHome = new CenterHome(width - (width / 6), height);

        init();
    }

    private void init() {
        setLayout(new BorderLayout(10, 0));

        add(BorderLayout.NORTH, northMenu());
        add(BorderLayout.WEST, westMenu);
        add(BorderLayout.CENTER, centerHome);

        JPanel p = new JPanel();
        p.setPreferredSize(new Dimension(10, 60));
        p.setBackground(Color.WHITE);
        btn_logOut = new JButton("Đăng xuất");
        btn_logOut.setIcon(values.resizeImage(getClass().getResource("/images/log-out.gif"), 25, 25));
        btn_logOut.setPreferredSize(new Dimension(width / 6 - 20, 40));
        btn_logOut.setBackground(values.color_dark_gray);
        btn_logOut.setFont(new Font("Inter", Font.PLAIN, 18));
        btn_logOut.setBorder(new EmptyBorder(5, 5, 5, 5));
        btn_logOut.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn_logOut.addMouseListener(this);
        p.add(btn_logOut);
        westMenu.add(BorderLayout.SOUTH, p);

        getContentPane().setBackground(values.color_light_snow);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(width, height);
        setUndecorated(true);
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);
        if (HomeScreen.inforAccount.getIsAdmin() == 1) {
            CenterHome.setCenterContent(new ExamGUI(center.getWidth(), center.getHeight()));
        } else if (HomeScreen.inforAccount.getIsAdmin() == 0) {
            CenterHome.setCenterContent(new ExamListGUI(HomeScreen.inforAccount.getId(), center.getWidth(), center.getHeight()));

        }

    }

    private JPanel northMenu() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        p.setBackground(values.color_light_snow);
        p.setOpaque(true);
        btn_exit = new JButton("X");
        btn_exit.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn_minimum = new JButton("_");
        btn_minimum.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        p.add(btn_minimum);
        p.add(btn_exit);
        btn_exit.addMouseListener(this);
        btn_minimum.addMouseListener(this);
        return p;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        Object source = e.getSource();
        if (source == btn_exit) {
            System.exit(0);
        } else if (source == btn_minimum) {
            setExtendedState(JFrame.ICONIFIED);
        } else if (source == btn_logOut) {
            dispose();
            SwingUtilities.invokeLater(SignIn::new);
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
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }
}
