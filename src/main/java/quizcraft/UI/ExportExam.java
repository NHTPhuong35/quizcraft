/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Paths;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import org.apache.poi.util.Units;
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import quizcraft.BLL.Answer;
import quizcraft.BLL.Question;
import quizcraft.BLL.QuestionBLL;


public class ExportExam {

    public void ExportExamToDocx(String strTitle, String strTime, String ids) {
        String downloadDir = System.getProperty("user.home") + "/Downloads/";
        String filePath = Paths.get(downloadDir, strTitle + ".docx").toString();

        XWPFDocument document = new XWPFDocument();
        QuestionBLL bll = new QuestionBLL();
        ArrayList<Question> questionList = bll.getQuestionAnsById(ids);

        try (FileOutputStream out = new FileOutputStream(filePath)) {
            XWPFParagraph title = document.createParagraph();
            title.setAlignment(ParagraphAlignment.CENTER);
            XWPFRun runTitle = title.createRun();
            runTitle.setText(strTitle);
            runTitle.setFontSize(18);
            runTitle.setBold(true);

            XWPFParagraph time = document.createParagraph();
            XWPFRun runTime = time.createRun();
            runTime.setText("Thời gian: " + strTime + " phút");
            runTime.setFontSize(14);
            runTime.setItalic(true);

            for (int i = 0; i < questionList.size(); i++) {
                Question q = questionList.get(i);
                String qLevel = switch (q.getqLevel()) {
                    case "easy" ->
                        "Dễ";
                    case "medium" ->
                        "Trung bình";
                    default ->
                        "Khó";
                };

                XWPFParagraph questionParagraph = document.createParagraph();
                XWPFRun runQuestion = questionParagraph.createRun();
                runQuestion.setText("Câu " + (i + 1) + ": " + q.getqContent() + " (" + qLevel + ")");
                runQuestion.setFontSize(14);
                runQuestion.setBold(true);

                if (q.getqPictures() != null && !q.getqPictures().isEmpty()) {
                    addImageToDocument(document, q.getqPictures());
                }

                char option = 'A';
                for (Answer ans : q.getAwList()) {
                    XWPFParagraph answerParagraph = document.createParagraph();
                    XWPFRun runAnswer = answerParagraph.createRun();
                    runAnswer.setText(option + ". " + ans.getAwContent());
                    runAnswer.setFontSize(12);
                    option++;

                    if (ans.getAwPictures() != null && !ans.getAwPictures().isEmpty()) {
                        addImageToDocument(document, ans.getAwPictures());
                    }
                }
            }

            document.write(out);
            System.out.println("Đề thi đã được xuất ra: " + filePath);
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Lỗi khi xuất file: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addImageToDocument(XWPFDocument document, String imagePath) {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("images/hinh_hoc.jpg")) {
            if (is == null) {
                System.out.println("Lỗi: Không tìm thấy ảnh - " + imagePath);
                return;
            }

            XWPFParagraph imgParagraph = document.createParagraph();
            XWPFRun imgRun = imgParagraph.createRun();
            imgRun.addPicture(is, XWPFDocument.PICTURE_TYPE_JPEG, imagePath, Units.toEMU(300), Units.toEMU(200));
        } catch (Exception e) {
            System.out.println("Lỗi khi chèn ảnh: " + imagePath + " - " + e.getMessage());
        }
    }
}
