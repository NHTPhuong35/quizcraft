/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import java.awt.Cursor;
import java.awt.Dimension;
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
            public CircleButton(int w, String path_icon) {
                setContentAreaFilled(false);
                setFocusPainted(false);
                setBorderPainted(false);

                // Cập nhật kích thước nút để chiều rộng và chiều cao bằng nhau (nút tròn)
                setPreferredSize(new Dimension(w, w));  // Điều chỉnh kích thước phù hợp
                ImageIcon icon = values.resizeImage(getClass().getResource(path_icon), w / 2, w / 2);
                setIcon(icon);
                setBackground(values.color_chinese_violet);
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

                // Vẽ icon ở giữa hình tròn
                if (getIcon() != null) {
                    int iconWidth = getIcon().getIconWidth();
                    int iconHeight = getIcon().getIconHeight();
                    getIcon().paintIcon(this, g2d, (width - iconWidth) / 2, (height - iconHeight) / 2);
                }

                g2d.dispose();
            }
        
}
