package quizcraft.UI;

import com.formdev.flatlaf.FlatLightLaf;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.io.File;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {
        try {
            // Thiết lập FlatLightLaf
            UIManager.setLookAndFeel(new FlatLightLaf());

            // Tải và đăng ký font "Inter"
            File fontFile = new File("src/main/resources/Inter-Regular.ttf");
            Font interFont = Font.createFont(Font.TRUETYPE_FONT, fontFile).deriveFont(14f);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(interFont);

            // Áp dụng font mặc định cho các thành phần Swing
            UIManager.put("Label.font", interFont);
            UIManager.put("Button.font", interFont);
            UIManager.put("TextField.font", interFont);
            UIManager.put("TextArea.font", interFont);
            UIManager.put("ComboBox.font", interFont);
            UIManager.put("Table.font", interFont);
            UIManager.put("Menu.font", interFont);
            UIManager.put("MenuItem.font", interFont);

            // Khởi chạy giao diện SignIn
            SwingUtilities.invokeLater(SignIn::new);
        } catch (Exception ex) {
            System.err.println("Failed to initialize LaF");
            ex.printStackTrace();
        }
    }
}
