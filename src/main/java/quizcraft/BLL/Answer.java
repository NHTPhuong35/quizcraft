/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.BLL;

/**
 *
 * @author ADMIN
 */
public class Answer {

    private int awID;
    private int qID;
    private String awContent, awPictures;
    private int isRight;
    private int awStatus;

    public Answer(int awID, int qID, String awContent, String awPictures, int isRight, int awStatus) {
        this.awID = awID;
        this.qID = qID;
        this.awContent = awContent;
        this.awPictures = awPictures;
        this.isRight = isRight;
        this.awStatus = awStatus;
    }

    public Answer() {
    }

    public Answer(int awID, int qID, String awContent, int isRight, int awStatus) {
        this.awID = awID;
        this.qID = qID;
        this.awContent = awContent;
        this.isRight = isRight;
        this.awStatus = awStatus;
    }

    public Answer(int awID, String awContent, String awPictures, int isRight) {
        this.awID = awID;
        this.awContent = awContent;
        this.awPictures = awPictures;
        this.isRight = isRight;
    }

    public int getAwID() {
        return awID;
    }

    public void setAwID(int awID) {
        this.awID = awID;
    }

    public int getqID() {
        return qID;
    }

    public void setqID(int qID) {
        this.qID = qID;
    }

    public String getAwContent() {
        return awContent;
    }

    public void setAwContent(String awContent) {
        this.awContent = awContent;
    }

    public String getAwPictures() {
        return awPictures;
    }

    public void setAwPictures(String awPictures) {
        this.awPictures = awPictures;
    }

    public int getIsRight() {
        return isRight;
    }

    public void setIsRight(int isRight) {
        this.isRight = isRight;
    }

    public int getAwStatus() {
        return awStatus;
    }

    public void setAwStatus(int awStatus) {
        this.awStatus = awStatus;
    }

    @Override
    public String toString() {
        return "Answer{" + "awID=" + awID + ", qID=" + qID + ", awContent=" + awContent + ", awPictures=" + awPictures + ", isRight=" + isRight + ", awStatus=" + awStatus + '}';
    }

}
