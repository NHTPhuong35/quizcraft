/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import quizcraft.DAL.TestDAL;

public class TestBLL {
    private ArrayList<Test> list;
    public TestBLL(){
        TestDAL tDAL = new TestDAL();
        list = tDAL.readListTest();
    }
    public void creatTest(Test test, String tpIDS) {
        TestDAL dal = new TestDAL();
        String[] tpIDArray = tpIDS.split(",");
        try {
            Test newTest = new Test(
                    test.getTestID(),
                    test.getTestID() + "_" + tpIDS,
                    test.getTestTitle(),
                    test.getTestTime(),
                    Integer.parseInt(tpIDArray[0]),
                    test.getNum_easy(),
                    test.getNum_medium(),
                    test.getNum_diff(),
                    test.getTestLimit(),
                    test.getTestDate(),
                    test.getTestStatus()
            );
            dal.createTest(newTest);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getCreateID() {
        TestDAL dal = new TestDAL();
        int id = dal.getID();

        return (id == 0) ? 1 : id;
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
    
    public ArrayList<Test> getList(){
        return list;
    }
    
    //Danh sách cái cấu trúc bài thi có result
    public ArrayList<Test> getTestsWithResults() {
        TestDAL dal = new TestDAL();
        return dal.getTestsWithResults();
    }
}
