/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import quizcraft.BLL.Test_structure;

public class Test_structureDAL extends ConnectDatabase{

    public Test_structureDAL(){
        try{
            connect();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    public ArrayList<Test_structure> readListTest_structure() {
        String query = "SELECT * FROM test_structure";
        ResultSet rs = executeQuery(query);
        ArrayList<Test_structure> list = new ArrayList<>();

        if (rs != null) {
            try {
                while (rs.next()) {
                    Test_structure s = new Test_structure(
                            rs.getString("testCode"),
                            rs.getInt("tpID"),
                            rs.getInt("num_easy"),
                            rs.getInt("num_medium"),
                            Integer.parseInt(rs.getString("num_diff"))
                    );
                    list.add(s);
                }
            } catch (SQLException ex) {
                Logger.getLogger(UserDAL.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return list;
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
