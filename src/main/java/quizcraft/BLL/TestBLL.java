/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import quizcraft.DAL.TestDAL;

public class TestBLL {

    private ArrayList<Test> listTest;

    public TestBLL() {
        listTest = new ArrayList<>();
        init();
    }

    private void init() {
        TestDAL dal = new TestDAL();
        listTest = dal.readListTest();
    }

    public void createTest(Test t) {
        TestDAL dal = new TestDAL();
        dal.createTest(t);
    }

    public int getCreateID() {
        TestDAL dal = new TestDAL();
        int id = dal.getID();

        return (id == 0) ? 1 : id;
    }

    public String createNewTestCode() {
        TestDAL dal = new TestDAL();
        String maxTestCode = dal.getMaxTestCode();
        if (maxTestCode.isEmpty()) {
            return "test1";
        }
        int number = Integer.parseInt(maxTestCode.substring(4));
        return "test" + (number + 1);
    }

    public void updateStatus(int testID, int t) {
        TestDAL dal = new TestDAL();
        dal.updateStatus(testID, t);
    }

    public void updateExpiredTestsStatus() {
        TestDAL dal = new TestDAL();
        ArrayList<Test> list = dal.readListTest();
        LocalDate today = LocalDate.now();

        for (Test t : list) {
            Date testDateObj = t.getTestDate();

            LocalDate testDate = testDateObj.toLocalDate();

            if (testDate.isBefore(today) && t.getTestStatus() == 1) {
                dal.updateStatus(t.getTestID(), 0);
            }
        }
    }

    public ArrayList<Test> getList() {
        return listTest;
    }
    
    //Danh sách cái cấu trúc bài thi có result
    public ArrayList<Test> getTestsWithResults() {
        TestDAL dal = new TestDAL();
        return dal.getTestsWithResults();
    }

    public static void main(String[] agrs) {
        TestBLL bll = new TestBLL();
//        bll.c
    }
    
    public ArrayList<Test> getTestBylistTestCode(String listTestCodeByUserID){
        Iterator<Test> iterator1 = listTest.iterator();

        while (iterator1.hasNext()) {
            Test u = iterator1.next();
            if (listTestCodeByUserID.contains(u.getTestCode())) {
                listTestCodeByUserID = listTestCodeByUserID.replaceAll(u.getTestCode() + " ", "")
                        .replace("  ", " ")
                        .trim();
            } else {
                iterator1.remove();
            }
        }
        return listTest;
    }
}
