/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

import java.util.ArrayList;
import quizcraft.BLL.Test_structure;

public class Test_structureDAL extends ConnectDatabase{

    public Test_structureDAL(){
        try{
            connect();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    
    public void createTestStructure(Test_structure t) {
        try{
            connect();
            String sql = "INSERT INTO test_structure(testCode, tpID, num_easy, num_medium, num_diff) VALUES ('"
                    + t.getTestCode() + "', '"
                    + t.getTpID() + "', '"
                    + t.getNum_easy() + "', '"
                    + t.getNum_medium() + "', '"
                    + t.getNum_diff() + "')";
            executeUpdate(sql);
            disconnect();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    public static void main(String[] agrs){
        Test_structureDAL dal = new Test_structureDAL();
        Test_structure t = new Test_structure("test1", 1, 4, 2, 2);
        dal.createTestStructure(t);
    }
    
}
