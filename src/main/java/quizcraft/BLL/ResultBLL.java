/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import quizcraft.DAL.ResultDAL;

public class ResultBLL {

    public void createResult(Result result) {
        ResultDAL dal = new ResultDAL();
        dal.createResult(result);
    }

    public int getID() {
        ResultDAL dal = new ResultDAL();
        return dal.getID();
    }

    public int getCountResultExam(int userID, String exCode) {
        ResultDAL dal = new ResultDAL();
        int count = dal.getCountResultExam(userID, exCode);
        return count;
    }
}
