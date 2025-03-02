/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import quizcraft.DAL.AnswerDAL;


public class AnswerBLL {

    public int getAnsQuantityTrue(String q) {
        int totalCorrect = 0;
        AnswerDAL dal = new AnswerDAL();
        
        try {
            // Tách chuỗi theo dấu ','
            String[] pairs = q.split(",");

            for (String pair : pairs) {
                if (pair.isEmpty()) {
                    continue; // Bỏ qua chuỗi rỗng do dấu ',' ở cuối
                }
                // Tách mỗi cặp theo dấu '_'
                String[] parts = pair.split("_");
                if (parts.length != 2) {
                    throw new IllegalArgumentException("Chuỗi không hợp lệ! Định dạng đúng: 1_1,2_3,3_6,");
                }

                int qID = Integer.parseInt(parts[0]);
                int awID = Integer.parseInt(parts[1]);

                // Gọi phương thức getIsAnswer để kiểm tra
                if (dal.getIsAnswer(qID, awID)) {
                    totalCorrect++; // Tăng biến đếm nếu câu đúng
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return totalCorrect;
    }

}
