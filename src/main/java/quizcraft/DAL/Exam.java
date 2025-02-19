/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

public class Exam {
    private String testCode, exOrder, exCode, ex_quesIDs;

    public Exam(String testCode, String exOrder, String exCode, String ex_quesIDs) {
        this.testCode = testCode;
        this.exOrder = exOrder;
        this.exCode = exCode;
        this.ex_quesIDs = ex_quesIDs;
    }

    public String getTestCode() {
        return testCode;
    }

    public String getExOrder() {
        return exOrder;
    }

    public String getExCode() {
        return exCode;
    }

    public String getEx_quesIDs() {
        return ex_quesIDs;
    }

    public void setTestCode(String testCode) {
        this.testCode = testCode;
    }

    public void setExOrder(String exOrder) {
        this.exOrder = exOrder;
    }

    public void setExCode(String exCode) {
        this.exCode = exCode;
    }

    public void setEx_quesIDs(String ex_quesIDs) {
        this.ex_quesIDs = ex_quesIDs;
    }
    
    
}
