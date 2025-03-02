/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import quizcraft.BLL.Answer;
import quizcraft.BLL.AnswerBLL;
import quizcraft.BLL.Log;
import quizcraft.BLL.LogBLL;
import quizcraft.BLL.Question;
import quizcraft.BLL.QuestionBLL;
import quizcraft.BLL.Result;
import quizcraft.BLL.ResultBLL;

public class QuizGUI extends JFrame {

    private JPanel pnContainer, pnLeft, pnRight, pnBaiThi, pnTgian, pnTrNghiem, pnListBt;
    private JLabel lbTieuDe, lbNgThi, lbTgianThi;
    private ExamListGUI examListGUI;
    private int userID;
    private String exCode;
    private String qIDs;
    private String time;
    private int limit;
    private String title;
    private String strDate;
    private String[] arrQIDs;
    private JButton[] btnControls;
    private JButton btnNopBai;
    private int currentQuestionIndex = 0;
    private ArrayList<Question> listQuestion;
    private ButtonGroup answerGroup;
    private HashMap<Integer, Integer> selectedAnswersMap = new HashMap<>();
    private Timer countdownTimer;
    private int remainingSeconds;

    public QuizGUI(int userID, String exCode, String title, String time, int limit, String date, String ex_quesIDs, ExamListGUI examListGUI) {
        this.userID = userID;
        this.title = title;
        this.time = time;
        this.strDate = date;
        this.qIDs = ex_quesIDs;
        this.exCode = exCode;
        this.limit = limit;
        this.examListGUI = examListGUI;

        arrQIDs = qIDs.split(",");

        if (qIDs == null || qIDs.trim().isEmpty()) {
            System.out.println("Danh sách câu hỏi rỗng hoặc null!");
            return;
        }

        arrQIDs = qIDs.split(",");

        QuestionBLL questionBll = new QuestionBLL();
        listQuestion = questionBll.getQuestionAnsById(qIDs);

        setTitle("Bài Thi");
        setSize(1000, 800);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        pnContainer = new JPanel(new BorderLayout());
        pnContainer.setBackground(Color.decode("#F7F0F2"));
        pnContainer.setBorder(new EmptyBorder(20, 20, 20, 20));

        pnLeft = new JPanel(new BorderLayout());
        pnLeft.setBackground(Color.WHITE);

        pnRight = new JPanel(new BorderLayout());
        pnRight.setBackground(Color.decode("#F7F0F2"));
        pnRight.setPreferredSize(new Dimension(400, 0));

        components();

        pnContainer.add(pnLeft, BorderLayout.CENTER);
        pnContainer.add(pnRight, BorderLayout.EAST);
        pnRight.setBorder(new EmptyBorder(0, 10, 0, 0));

        add(pnContainer);

        setVisible(true);
    }

    private void components() {
        pnBaiThi = new JPanel(new BorderLayout());
        pnBaiThi.setBorder(new EmptyBorder(10, 10, 10, 10));
        pnBaiThi.setBackground(Color.WHITE);

        lbTieuDe = new JLabel("Tên đề thi: " + title);
        lbTieuDe.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lbTieuDe.setBorder(new EmptyBorder(5, 5, 20, 5));

        pnLeft.add(lbTieuDe, BorderLayout.NORTH);
        pnLeft.add(pnBaiThi, BorderLayout.CENTER);

// -----------------------------------------------
        pnTgian = new JPanel();
        pnTgian.setLayout(new BoxLayout(pnTgian, BoxLayout.Y_AXIS));
        pnTgian.setBackground(Color.WHITE);
        pnTgian.setPreferredSize(new Dimension(0, 150));

        pnTgian.add(Box.createVerticalGlue());

        lbNgThi = new JLabel(strDate);
        lbNgThi.setForeground(Color.decode("#dddddd"));
        lbNgThi.setAlignmentX(JLabel.CENTER_ALIGNMENT);

        lbTgianThi = new JLabel();
        lbTgianThi.setFont(new Font("Segoe UI", Font.BOLD, 50));
        lbTgianThi.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        startCountdown();
        pnTgian.add(lbNgThi);
        pnTgian.add(lbTgianThi);

        pnTgian.add(Box.createVerticalGlue());

        JPanel pnTgianWrapper = new JPanel(new BorderLayout());
        pnTgianWrapper.setBackground(Color.decode("#F7F0F2"));
        pnTgianWrapper.setBorder(new EmptyBorder(0, 0, 10, 0));
        pnTgianWrapper.add(pnTgian, BorderLayout.CENTER);

        pnTrNghiem = new JPanel(new BorderLayout());
        pnTrNghiem.setBackground(Color.WHITE);

        pnListBt = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        pnListBt.setBackground(Color.decode("#f4f4f4"));
        pnListBt.setPreferredSize(new Dimension(200, 0));
        pnListBt.setBackground(Color.decode("#ffffff"));
        btnControls = new JButton[arrQIDs.length];
        for (int i = 0; i < arrQIDs.length; i++) {
            btnControls[i] = btnControll(i);
            pnListBt.add(btnControls[i]);

        }

        ShowQuestion();

        JPanel pnSubmit = new JPanel();
        pnSubmit.setBackground(Color.decode("#ffffff"));

        btnNopBai = new JButton("Nộp bài") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

                FontMetrics fm = g2.getFontMetrics();
                int textX = (getWidth() - fm.stringWidth(getText())) / 2;
                int textY = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.setColor(getForeground());
                g2.drawString(getText(), textX, textY);

                g2.dispose();
            }

            @Override
            protected void paintBorder(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(getForeground());
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

                g2.dispose();
            }
        };

        btnNopBai.setPreferredSize(new Dimension(160, 40));
        btnNopBai.setBackground(Color.decode("#4E2E4A"));
        btnNopBai.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnNopBai.setForeground(Color.WHITE);
        btnNopBai.setFocusPainted(false);
        btnNopBai.setBorderPainted(false);
        btnNopBai.setContentAreaFilled(false);
        btnNopBai.setOpaque(false);
        btnNopBai.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnNopBai.addActionListener(e -> {
            handleSubmit();
        });

        pnSubmit.add(btnNopBai);

        pnTrNghiem.add(pnListBt, BorderLayout.CENTER);
        pnTrNghiem.add(pnSubmit, BorderLayout.SOUTH);
        pnRight.add(pnTgianWrapper, BorderLayout.NORTH);
        pnRight.add(pnTrNghiem, BorderLayout.CENTER);
    }

    private void ShowQuestion() {
        if (pnBaiThi == null) {
            pnBaiThi = new JPanel();
            pnBaiThi.setLayout(new BorderLayout());
            pnBaiThi.setBackground(Color.WHITE);
        } else {
            pnBaiThi.removeAll();
        }

        Question q = listQuestion.get(currentQuestionIndex);
        String qLevel = switch (q.getqLevel()) {
            case "easy" ->
                "Dễ";
            case "medium" ->
                "Trung bình";
            default ->
                "Khó";
        };

        JPanel questionPanel = new JPanel(new BorderLayout());
        questionPanel.setBackground(Color.WHITE);

        JLabel lbQuestion = new JLabel("Câu " + (currentQuestionIndex + 1) + ": "
                + q.getqContent() + " (" + qLevel + ")");
        lbQuestion.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        questionPanel.add(lbQuestion, BorderLayout.NORTH);

        boolean hasQuestionImage = q.getqPictures() != null && !q.getqPictures().isEmpty();
        if (hasQuestionImage) {
            String imagePath = "/images/" + q.getqPictures();
            URL imgUrl = getClass().getResource(imagePath);
            if (imgUrl != null) {
                ImageIcon icon = new ImageIcon(imgUrl);
                Image img = icon.getImage().getScaledInstance(500, 300, Image.SCALE_SMOOTH);
                JLabel lbImage = new JLabel(new ImageIcon(img));
                lbImage.setAlignmentX(Component.CENTER_ALIGNMENT);
                questionPanel.add(lbImage, BorderLayout.CENTER);
            } else {
                System.err.println("Không tìm thấy ảnh: " + imagePath);
            }
        }

        // Điều chỉnh khoảng cách giữa các câu trả lời
        JPanel answerPanel = new JPanel(new GridLayout(0, 2, 5, 5)); // 2 cột, khoảng cách 5px
        answerPanel.setBackground(Color.WHITE);
        answerGroup = new ButtonGroup();

        for (Answer ans : q.getAwList()) {
            JPanel ansPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 3, 3)); // Giảm khoảng cách
            ansPanel.setBackground(Color.WHITE);

            JRadioButton rb = new JRadioButton(ans.getAwContent());
            rb.setBackground(Color.WHITE);
            rb.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            answerGroup.add(rb);
            ansPanel.add(rb);

            if (selectedAnswersMap.containsKey(q.getqID()) && selectedAnswersMap.get(q.getqID()) == ans.getAwID()) {
                rb.setSelected(true);
            }

            rb.addActionListener(e -> {
                selectedAnswersMap.put(q.getqID(), ans.getAwID());
                btnControls[currentQuestionIndex].setBackground(Color.decode("#F6E0F2"));
                String awContent = ans.getAwContent();
                String awPictures = ans.getAwPictures();
                String logContent = q.getqID() + "_" + q.getqContent() + "-" + ans.getAwID() + "_"
                        + (awContent != null && !awContent.isEmpty() ? awContent : awPictures);

                LocalDateTime now = LocalDateTime.now();
                Timestamp timestamp = Timestamp.valueOf(now);

                LogBLL logBLL = new LogBLL();
                int logID = logBLL.getID();
                Log log = new Log(logID, logContent, userID, exCode, timestamp);
                logBLL.createLog(log);
            });

            if (ans.getAwPictures() != null && !ans.getAwPictures().isEmpty()) {
                String ansImagePath = "/images/" + ans.getAwPictures();
                URL ansImgUrl = getClass().getResource(ansImagePath);
                if (ansImgUrl != null) {
                    ImageIcon ansIcon = new ImageIcon(ansImgUrl);
                    Image ansImg = ansIcon.getImage().getScaledInstance(400, 280, Image.SCALE_SMOOTH);
                    JLabel lbAnsImage = new JLabel(new ImageIcon(ansImg));
                    ansPanel.add(lbAnsImage);
                } else {
                    System.err.println("Không tìm thấy ảnh đáp án: " + ansImagePath);
                }
            }

            answerPanel.add(ansPanel);
        }

        pnBaiThi.add(questionPanel, BorderLayout.NORTH);
        pnBaiThi.add(answerPanel, BorderLayout.CENTER);

        pnBaiThi.revalidate();
        pnBaiThi.repaint();

        if (!(pnLeft.getComponentCount() > 0 && pnLeft.getComponent(0) instanceof JScrollPane)) {
            JScrollPane scrollPane = new JScrollPane(pnBaiThi);
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
            scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

            pnLeft.removeAll();
            pnLeft.add(scrollPane);
            pnLeft.revalidate();
            pnLeft.repaint();
        }
    }

    private JButton btnControll(int index) {
        JButton btn = new JButton(String.valueOf(index + 1)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Vẽ nền tròn
                g2.setColor(getBackground());
                g2.fillOval(0, 0, getWidth(), getHeight());

                g2.dispose();
                super.paintComponent(g);
            }

            @Override
            protected void paintBorder(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Đặt nét liền
                g2.setStroke(new BasicStroke(1));
                g2.setColor(getForeground());
                g2.drawOval(1, 1, getWidth() - 3, getHeight() - 3);

                g2.dispose();
            }
        };

        btn.setPreferredSize(new Dimension(50, 50));
        btn.setBackground(Color.decode("#dddddd"));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> {
            currentQuestionIndex = index;
            ShowQuestion();

            LocalDateTime now = LocalDateTime.now();
            Timestamp timestamp = Timestamp.valueOf(now);
            LogBLL logBLL = new LogBLL();
            int logID = logBLL.getID();
            Log log = new Log(logID, "Đã click vào câu hỏi: " + (index+1), userID, exCode, timestamp);
            logBLL.createLog(log);
        });

        return btn;
    }

    private void handleSubmit() {
        StringBuilder result = new StringBuilder();
        for (Integer qID : selectedAnswersMap.keySet()) {
            int awID = selectedAnswersMap.get(qID);
            result.append(qID).append("_").append(awID).append(",");
        }

        LocalDateTime now = LocalDateTime.now();
        Timestamp timestamp = Timestamp.valueOf(now);

        AnswerBLL AnsBLL = new AnswerBLL();
        int AnsTrue = AnsBLL.getAnsQuantityTrue(result.toString().trim());

        ResultBLL resultBLL = new ResultBLL();
        int rs_num = resultBLL.getID();
        Result r = new Result(rs_num, userID, exCode, result.toString().trim(), AnsTrue, timestamp);
        resultBLL.createResult(r);

        LogBLL logBLL = new LogBLL();
        int logID = logBLL.getID();
        Log log = new Log(logID, "Nộp Bài", userID, exCode, timestamp);
        logBLL.createLog(log);

        examListGUI.reloadUI();
        dispose();
        CustomerAlert alert = new CustomerAlert("Nộp bài thành công", 1);
    }

    private void startCountdown() {
        remainingSeconds = Integer.parseInt(time.split(" ")[0]) * 60;

        countdownTimer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int minutes = remainingSeconds / 60;
                int seconds = remainingSeconds % 60;
                lbTgianThi.setText(String.format("%02d:%02d", minutes, seconds));

                if (remainingSeconds == 0) {
                    countdownTimer.stop();
                    lbTgianThi.setText("00:00");
                    handleSubmit();
                } else {
                    remainingSeconds--;
                }
            }
        });

        countdownTimer.start();
    }

}
