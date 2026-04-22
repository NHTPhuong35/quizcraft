/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.util.ArrayList;
import java.util.Iterator;
import quizcraft.DAL.ResultDAL;

public class ResultBLL {
    ArrayList<Result> list;
    
    public ResultBLL(){
        list = new ArrayList<>();
        init();
    }
    
    private void init(){
        ResultDAL rDAL = new ResultDAL();
        list = rDAL.readListResult();
    }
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
    
    public ArrayList<Result> getList(){
        return list;
    } 
    
    public String getListTestCodeByUserID(ArrayList<Result> listResult, int userId){
        String listTestCodeByUserID = "";
        Iterator<Result> iterator = listResult.iterator();

        while (iterator.hasNext()) {
            Result u = iterator.next();
            if (u.getUserID() != userId) {
                iterator.remove();
            } else {
                listTestCodeByUserID += (u.getTestCode() + " ");
            }

        }
        return listTestCodeByUserID;
    }
}
