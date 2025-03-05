/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

import java.sql.Date;

public class Test {

    private int testID, testTime, tpID, num_easy, num_medium, num_diff, testLimit, testStatus;
    private String testCode, testTitle;
    private Date testDate;

    public Test() {

    }
    
    public Test(String testCode, String testTitle) {
        this.testCode = testCode;
        this.testTitle = testTitle;
    }

    public Test(int testID, String testCode, String testTitle, int testTime, int tpID, int num_easy, int num_medium, int num_diff, int testLimit, Date testDate, int testStatus) {
        this.testID = testID;
        this.testCode = testCode;
        this.testTitle = testTitle;
        this.testTime = testTime;
        this.tpID = tpID;
        this.num_easy = num_easy;
        this.num_medium = num_medium;
        this.num_diff = num_diff;
        this.testLimit = testLimit;
        this.testStatus = testStatus;
        this.testDate = testDate;
    }

    public Test(int testID, String testTitle, int testTime, int num_easy, int num_medium, int num_diff, int testLimit, Date testDate, int testStatus) {
        this.testID = testID;
        this.testTitle = testTitle;
        this.testTime = testTime;
        this.num_easy = num_easy;
        this.num_medium = num_medium;
        this.num_diff = num_diff;
        this.testLimit = testLimit;
        this.testStatus = testStatus;
        this.testDate = testDate;
    }

    public int getTestID() {
        return testID;
    }

    public int getTestTime() {
        return testTime;
    }

    public int getTpID() {
        return tpID;
    }

    public String getTestTitle() {
        return testTitle;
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

    public void setTpID(int tpID) {
        this.tpID = tpID;
    }

    public void setTestTitle(String testTitle) {
        this.testTitle = testTitle;
    }

    public void setNum_easy(int num_easy) {
        this.num_easy = num_easy;
    }

    public void setNum_medium(int num_medium) {
        this.num_medium = num_medium;
    }

    public void setNum_diff(int num_diff) {
        this.num_diff = num_diff;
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
        // Combobox hiển thị: testCode - testTitle
        return testCode + " - " + testTitle;
    }
}
