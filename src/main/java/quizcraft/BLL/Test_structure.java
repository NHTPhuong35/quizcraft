/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

public class Test_structure {
    private String testCode;
    private int tpID;
    private int num_easy;
    private int num_medium;
    private int num_diff;

    public Test_structure(String testCode, int tpID, int num_easy, int num_medium, int num_diff) {
        this.testCode = testCode;
        this.tpID = tpID;
        this.num_easy = num_easy;
        this.num_medium = num_medium;
        this.num_diff = num_diff;
    }

    public String getTestCode() {
        return testCode;
    }

    public int getTpID() {
        return tpID;
    }

    public int getNum_easy() {
        return num_easy;
    }

    public int getNum_medium() {
        return num_medium;
    }

    public int getNum_diff() {
        return num_diff;
    }
    
}
