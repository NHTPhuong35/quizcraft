/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

import java.sql.ResultSet;
import java.sql.SQLException;

public class AnswerDAL extends ConnectDatabase {

    public AnswerDAL() {
        try {
            connect();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean getIsAnswer(int qID, int awID) {
        boolean isCorrect = false;

        try {
            connect();
            String query = "SELECT isRight FROM answers WHERE qID = " + qID + " AND awID = " + awID + " AND awStatus = 1";
            ResultSet rs = executeQuery(query);
            if (rs.next()) {
                isCorrect = rs.getInt("isRight") == 1;
            }
            disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isCorrect;
    }

}
