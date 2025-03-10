/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.util.ArrayList;
import quizcraft.DAL.Test_structureDAL;

public class Test_structureBLL {

    private ArrayList<Test_structure> list_TestStructure;

    public Test_structureBLL() {
        list_TestStructure = new ArrayList<>();
        init();
    }

    private void init() {
        Test_structureDAL tDAL = new Test_structureDAL();
        list_TestStructure = tDAL.readListTest_structure();
    }

    public void createTestStructure(Test_structure t) {
        Test_structureDAL dal = new Test_structureDAL();
        dal.createTestStructure(t);
    }

    public ArrayList<Test_structure> getList() {
        return list_TestStructure;
    }
}
