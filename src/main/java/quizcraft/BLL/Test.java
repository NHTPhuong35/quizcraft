/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.sql.Date;

public class Test {

    private int testID;
    private String testCode;
    private String testTitle;
    private int testTime;
    private int testLimit;
    private Date testDate;
    private int testStatus;

    public Test() {

    }
    
    public Test(String testCode, String testTitle) {
        this.testCode = testCode;
        this.testTitle = testTitle;
    }

    public Test(int testID, String testCode, String testTitle, int testTime, int testLimit, Date testDate, int testStatus) {
        this.testID = testID;
        this.testCode = testCode;
        this.testTitle = testTitle;
        this.testTime = testTime;
        this.testLimit = testLimit;
        this.testDate = testDate;
        this.testStatus = testStatus;
    }

    public int getTestID() {
        return testID;
    }

    public int getTestTime() {
        return testTime;
    }


    public String getTestTitle() {
        return testTitle;
    }


    public int getTestLimit() {
        return testLimit;
    }

    public int getTestStatus() {
        return testStatus;
    }

    public String getTestCode() {
        return testCode;
    }

    public Date getTestDate() {
        return testDate;
    }

    public void setTestID(int testID) {
        this.testID = testID;
    }

    public void setTestTime(int testTime) {
        this.testTime = testTime;
    }

    public void setTestTitle(String testTitle) {
        this.testTitle = testTitle;
    }


    public void setTestLimit(int testLimit) {
        this.testLimit = testLimit;
    }

    public void setTestStatus(int testStatus) {
        this.testStatus = testStatus;
    }

    public void setTestCode(String testCode) {
        this.testCode = testCode;
    }

    public void setTestDate(Date testDate) {
        this.testDate = testDate;
    }

    @Override
    public String toString() {
        return testCode + " - " + testTitle;
    }
}
