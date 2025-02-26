/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.sql.Date;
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

    public static void main(String[] agrs) {
        TestBLL bll = new TestBLL();
        int id = bll.getCreateID();
        Test t1 = new Test(id, "Bài kiểm tra Toán 2025", 10, 2, 1, 0, 3, Date.valueOf("2025-02-20"), 1);
        bll.creatTest(t1, "1,2");
    }
    
    public ArrayList<Test> getList(){
        return list;
    }
}
