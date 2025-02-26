/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.DAL;

import java.util.ArrayList;

/**
 *
 * @author ADMIN
 */
public class Question {

    private int qID;
    private String qContent;
    private String qPictures;
    private int qTopicID;
    private String qLevel;
    private int qStatus;
    private ArrayList<Answer> awList;

    public Question(int qID, String qContent, String qPictures, int qTopicID, String qLevel, int qStatus, ArrayList<Answer> awList) {
        this.qID = qID;
        this.qContent = qContent;
        this.qPictures = qPictures;
        this.qTopicID = qTopicID;
        this.qLevel = qLevel;
        this.qStatus = qStatus;
        this.awList = awList;
    }

    public Question(String qContent, String qPictures, int qTopicID, String qLevel, int qStatus) {
        this.qContent = qContent;
        this.qPictures = qPictures;
        this.qTopicID = qTopicID;
        this.qLevel = qLevel;
        this.qStatus = qStatus;
    }

    public Question(String qContent, String qPictures, int qTopicID, String qLevel, int qStatus, ArrayList<Answer> awList) {
        this.qContent = qContent;
        this.qPictures = qPictures;
        this.qTopicID = qTopicID;
        this.qLevel = qLevel;
        this.qStatus = qStatus;
        this.awList = awList;
    }

    public ArrayList<Answer> getAwList() {
        return awList;
    }

    public void setAwList(ArrayList<Answer> awList) {
        this.awList = awList;
    }

    public Question() {
    }

    public int getqID() {
        return qID;
    }

    public void setqID(int qID) {
        this.qID = qID;
    }

    public String getqContent() {
        return qContent;
    }

    public void setqContent(String qContent) {
        this.qContent = qContent;
    }

    public String getqPictures() {
        return qPictures;
    }

    public void setqPictures(String qPictures) {
        this.qPictures = qPictures;
    }

    public int getqTopicID() {
        return qTopicID;
    }

    public void setqTopicID(int qTopicID) {
        this.qTopicID = qTopicID;
    }

    public String getqLevel() {
        return qLevel;
    }

    public void setqLevel(String qLevel) {
        this.qLevel = qLevel;
    }

    public int getqStatus() {
        return qStatus;
    }

    public void setqStatus(int qStatus) {
        this.qStatus = qStatus;
    }

    @Override
    public String toString() {
        String ma[] = {"A", "B", "C", "D"};
        StringBuilder result = new StringBuilder();

        result.append("Câu " + qID + ": (" + qLevel + ") (" + qTopicID + ") (" + qPictures + ")\n")
                .append(qContent + "\n");

        int index = 0;
        for (int i = 0; i < awList.size(); i++) {
            result.append(ma[i] + "(id:" + awList.get(i).getAwID() +"). "
                    + awList.get(i).getAwContent() + " ("
                    + awList.get(i).getAwPictures() + ")\n");
            if (awList.get(i).getIsRight() == 1) {
                index = i;
            }
        }
        result.append("Đáp án đúng: " + ma[index] + "\n\n");
        return result.toString();
    }    
}
