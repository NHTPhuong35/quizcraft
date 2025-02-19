/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

import java.sql.Date;

public class TestDAL extends ConnectDatabase{
    
    public TestDAL() {
        try{
            connect();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    public void createTest(Test test){
        try{
            connect();
            String sql = "INSERT INTO test(testID, testCode, testTilte, testTime, tpID, num_easy, num_medium, num_diff, testLimit, testDate, testStatus) VALUES('"
                    + test.getTestID() + "', '"
                    + test.getTestCode() + "', '"
                    + test.getTestTitle() + "', '"
                    + test.getTestTime() + "', '"
                    + test.getTpID() + "', '"
                    + test.getNum_easy() + "', '"
                    + test.getNum_medium() + "', '"
                    + test.getNum_diff() + "', '"
                    + test.getTestLimit() + "', '"
                    + test.getTestDate() + "', '"
                    + test.getTestStatus() + "')";
            executeUpdate(sql);
            disconnect();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    
    public static void main(String []args) {
        TestDAL dal = new TestDAL();
        Test t = new Test(1, "T001", "Bài kiểm tra Toán", 60, 1, 5, 5, 5, 3, Date.valueOf("2025-02-17"), 1);
        dal.createTest(t);
    }
}
