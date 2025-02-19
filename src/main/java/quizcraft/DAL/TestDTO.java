/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

/**
 *
 * @author hp
 */
public class TestDTO {
    private String testCode, testTitle, testDate;
    private int testID, testTime, tpID, num_easy, num_medium, num_diff, testLimit, testStatus;

    public TestDTO(int testID, String testCode, String testTitle, int testTime, int tpID, int num_easy, int num_medium, int num_diff, int testLimit, String testDate, int testStatus) {
        this.testID = testID;
        this.testCode = testCode;
        this.testTitle = testTitle;
        this.testTime = testTime;
        this.tpID = tpID;
        this.num_easy = num_easy;
        this.num_medium = num_medium;
        this.num_diff = num_diff;
        this.testLimit = testLimit;
        this.testDate = testDate;
        this.testStatus = testStatus;
    }

    // Getters
    public int getTestID() {
        return testID;
    }

    public String getTestCode() {
        return testCode;
    }

    public String getTestTitle() {
        return testTitle;
    }

    public int getTestTime() {
        return testTime;
    }

    public int getTpID() {
        return tpID;
    }

    public int getNumEasy() {
        return num_easy;
    }

    public int getNumMedium() {
        return num_medium;
    }

    public int getNumDiff() {
        return num_diff;
    }

    public int getTestLimit() {
        return testLimit;
    }

    public String getTestDate() {
        return testDate;
    }

    public int getTestStatus() {
        return testStatus;
    }

    // Setters
    public void setTestID(int testID) {
        this.testID = testID;
    }

    public void setTestCode(String testCode) {
        this.testCode = testCode;
    }

    public void setTestTitle(String testTitle) {
        this.testTitle = testTitle;
    }

    public void setTestTime(int testTime) {
        this.testTime = testTime;
    }

    public void setTpID(int tpID) {
        this.tpID = tpID;
    }

    public void setNumEasy(int num_easy) {
        this.num_easy = num_easy;
    }

    public void setNumMedium(int num_medium) {
        this.num_medium = num_medium;
    }

    public void setNumDiff(int num_diff) {
        this.num_diff = num_diff;
    }

    public void setTestLimit(int testLimit) {
        this.testLimit = testLimit;
    }

    public void setTestDate(String testDate) {
        this.testDate = testDate;
    }

    public void setTestStatus(int testStatus) {
        this.testStatus = testStatus;
    }
}
