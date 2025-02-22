/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.SwingConstants;

/**
 *
 * @author hp
 */
public class CircleButton extends JButton {
    //path_icon: "/images/right-arrow.png"

    public CircleButton(int w, String path_icon, String text, Color background) {
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);

        // Cập nhật kích thước nút để chiều rộng và chiều cao bằng nhau (nút tròn)
        setPreferredSize(new Dimension(w, w));  // Điều chỉnh kích thước phù hợp
        if (!path_icon.equals("")) {
            ImageIcon icon = values.resizeImage(getClass().getResource(path_icon), w / 2, w / 2);
            setIcon(icon);
        }
        setText(text);
        setBackground(background);
        setHorizontalAlignment(SwingConstants.CENTER);
        setVerticalAlignment(SwingConstants.CENTER);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        // Vẽ hình tròn
        g2d.setColor(getBackground());
        g2d.fill(new Ellipse2D.Double(0, 0, width - 1, height - 1));

        int padding = 10; // Khoảng cách giữa icon và văn bản
        int totalWidth = 0; // Tổng chiều rộng của icon + văn bản

        // Kích thước icon
        int iconWidth = 0, iconHeight = 0;
        if (getIcon() != null) {
            iconWidth = getIcon().getIconWidth();
            iconHeight = getIcon().getIconHeight();
        }

        // Kích thước văn bản
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(getText());
        int textHeight = fm.getAscent(); // Độ cao chữ từ baseline lên trên

        // Tính tổng chiều rộng của icon + text (có padding nếu có cả hai)
        if (getIcon() != null && !getText().isEmpty()) {
            totalWidth = iconWidth + padding + textWidth;
        } else if (getIcon() != null) {
            totalWidth = iconWidth;
        } else if (!getText().isEmpty()) {
            totalWidth = textWidth;
        }

        // Tính vị trí bắt đầu của icon và văn bản để căn giữa theo chiều dọc
        int startX = (width - totalWidth) / 2;
        int centerY = height / 2;

        // Vẽ icon nếu có
        if (getIcon() != null) {
            int iconY = centerY - (iconHeight / 2);
            getIcon().paintIcon(this, g2d, startX, iconY);
            startX += iconWidth + padding; // Dời vị trí bắt đầu của văn bản
        }

        // Vẽ văn bản nếu có
        if (!getText().isEmpty()) {
            int textY = centerY + (textHeight / 2) - 2; // Căn chỉnh chữ theo chiều dọc
            g2d.setColor(getForeground());
            g2d.setFont(getFont());
            g2d.drawString(getText(), startX, textY);
        }

        g2d.dispose();
    }

}
